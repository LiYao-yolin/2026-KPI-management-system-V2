package jp.co.toshiba.ditc.themekpi.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jp.co.toshiba.ditc.themekpi.dto.KpiListItemDto;
import jp.co.toshiba.ditc.themekpi.dto.ThemeKpiDetailsDto;
import jp.co.toshiba.ditc.themekpi.dto.ThemeListItemDto;
import jp.co.toshiba.ditc.themekpi.dto.ThemeSearchDto;
import jp.co.toshiba.ditc.themekpi.entity.DitcMember;
import jp.co.toshiba.ditc.themekpi.entity.KpiDefinition;
import jp.co.toshiba.ditc.themekpi.entity.LeadingKpi;
import jp.co.toshiba.ditc.themekpi.entity.LifeCycle;
import jp.co.toshiba.ditc.themekpi.entity.MajorThemeCategory;
import jp.co.toshiba.ditc.themekpi.entity.MiddleKpi;
import jp.co.toshiba.ditc.themekpi.entity.OutcomeKpi;
import jp.co.toshiba.ditc.themekpi.entity.Policy;
import jp.co.toshiba.ditc.themekpi.entity.Segment;
import jp.co.toshiba.ditc.themekpi.entity.TechDomain;
import jp.co.toshiba.ditc.themekpi.entity.Theme;
import jp.co.toshiba.ditc.themekpi.entity.ThemeDivision;
import jp.co.toshiba.ditc.themekpi.exception.ThemeNotFoundException;
import jp.co.toshiba.ditc.themekpi.repository.DitcMemberRepository;
import jp.co.toshiba.ditc.themekpi.repository.KpiDefinitionRepository;
import jp.co.toshiba.ditc.themekpi.repository.LeadingKpiRepository;
import jp.co.toshiba.ditc.themekpi.repository.LifeCycleRepository;
import jp.co.toshiba.ditc.themekpi.repository.MajorThemeCategoryRepository;
import jp.co.toshiba.ditc.themekpi.repository.MiddleKpiRepository;
import jp.co.toshiba.ditc.themekpi.repository.OutcomeKpiRepository;
import jp.co.toshiba.ditc.themekpi.repository.PolicyRepository;
import jp.co.toshiba.ditc.themekpi.repository.SegmentRepository;
import jp.co.toshiba.ditc.themekpi.repository.TechDomainRepository;
import jp.co.toshiba.ditc.themekpi.repository.ThemeDivisionRepository;
import jp.co.toshiba.ditc.themekpi.repository.ThemeRepository;
import jp.co.toshiba.ditc.themekpi.util.AchivementRatioFunction;
import jp.co.toshiba.ditc.themekpi.util.CheckActualValueInput;

/**
 * テーマKPIに関するビジネスロジックを提供するサービスクラス。
 *
 * <p>このサービスクラスは以下の機能を実装する。</p>
 * <ul>
 *  <li>テーマ一覧の取得</li>
 *  <li>テーマKPI詳細の取得</li>
 *  <li>指標情報一覧の取得</li>
 *  <li>分類項目とフィルタリング項目の取得</li>
 * </ul>
 */
@Transactional
@Retryable(
    value = {
        org.springframework.dao.RecoverableDataAccessException.class,
        java.net.SocketTimeoutException.class,
        java.io.IOException.class,
    }, 
    maxAttempts = 3,
    backoff = @Backoff(delay = 1000, random = true, maxDelay = 1500)
)
@Service
public class ThemeKpiService {
    private final AchivementRatioFunction achivementRatioFunction = new AchivementRatioFunction();
    @Autowired private ThemeRepository themeRepository;
    @Autowired private DitcMemberRepository ditcMemberRepository;
    @Autowired private KpiDefinitionRepository kpiDefinitionRepository;
    @Autowired private LeadingKpiRepository leadingKpiRepository;
    @Autowired private LifeCycleRepository lifeCycleRepository;
    @Autowired private MajorThemeCategoryRepository majorThemeCategoryRepository;
    @Autowired private MiddleKpiRepository middleKpiRepository;
    @Autowired private OutcomeKpiRepository outcomeKpiRepository;
    @Autowired private PolicyRepository policyRepository;
    @Autowired private SegmentRepository segmentRepository;
    @Autowired private TechDomainRepository techDomainRepository;
    @Autowired private ThemeDivisionRepository themeDivisionRepository;
    /**
     * テーマ一覧を取得する。
     * 
     * @return テーマ一覧
     */
    public List<ThemeListItemDto> getThemeListItems(int fiscalYear) {
        // 年度でテーマを絞り込む
        List<Theme> themes = themeRepository.findByFiscalYear(fiscalYear);
        return themes.stream().map(theme -> {
            // 結果指標定義名をOutcomeKpiから取得
            List<String> outcomeKpiDefinition = new ArrayList<>();
            boolean complete = false;
            List<OutcomeKpi> outcomeKpis = outcomeKpiRepository.findByTheme(theme.getId());
            if (outcomeKpis != null && !outcomeKpis.isEmpty()) {
                for (OutcomeKpi ok : outcomeKpis) {
                    if (ok.getKpiDefinition() != null && ok.getKpiDefinition().getName() != null) {
                        outcomeKpiDefinition.add(ok.getKpiDefinition().getName());
                    }
                }
                // MiddleKpiから該当するものを取得し達成率を計算
                List<MiddleKpi> middleKpis = middleKpiRepository.findByTheme(theme.getId());

                complete = middleKpis.size() != 0;

                for (MiddleKpi mk : middleKpis) {
                    if (mk.getOutcomeKpi() != null && mk.getOutcomeKpi().getKpiDefinition() != null &&
                        outcomeKpiDefinition.contains(mk.getOutcomeKpi().getKpiDefinition().getName())) {
                        BigDecimal baseline = mk.getBaselineValue();
                        BigDecimal annualTarget = mk.getAnnualTarget();
                        BigDecimal rate = achivementRatioFunction.calculateAchivementRatio(
                            annualTarget, baseline,
                            mk.getQ1Result(), mk.getQ2Result(), mk.getQ3Result(), mk.getQ4Result()
                        );
                        if (rate.compareTo(BigDecimal.ONE) < 0) {
                            complete = false;
                            break;
                        }
                    }
                }
            }

            if(complete ==true){

                List<LeadingKpi> leadingKpis = leadingKpiRepository.findByTheme(theme.getId());
                if(leadingKpis.size() == 0){
                    complete = false;
                }else{
                    for(LeadingKpi lk : leadingKpis){
                        if (lk != null && lk.getDefinition() != null ){
                            BigDecimal baseline = lk.getBaselineValue();
                            BigDecimal annualTarget = lk.getAnnualTarget();
                            BigDecimal rate = achivementRatioFunction.calculateAchivementRatio(
                                annualTarget, baseline,
                                lk.getQ1Result(), lk.getQ2Result(), lk.getQ3Result(), lk.getQ4Result()
                            );
                            if (rate.compareTo(BigDecimal.ONE) < 0) {
                                complete = false;
                                break;
                            }
                        }
                    }
                }

            }
            


            return new ThemeListItemDto(
                theme.getId().toString(),
                theme.getCustomId(),
                theme.getName(),
                theme.getMajorThemeCategory() != null ? theme.getMajorThemeCategory().getName() : null,
                theme.getSegment() != null ? theme.getSegment().getName() : null,
                theme.getTechDomain() != null ? theme.getTechDomain().getName() : null,
                theme.getLifeCycle() != null ? theme.getLifeCycle().getName() : null,
                theme.getThemeDivision() != null ? theme.getThemeDivision().getName() : null,
                theme.getDitcMember() != null ? theme.getDitcMember().getName() : null,
                theme.getPolicy() != null ? theme.getPolicy().getName() : null,
                theme.getFiscalYear(),
                outcomeKpiDefinition,
                complete
            );
        }).toList();
    }
    /**
     * テーマKPI詳細を取得する。
     * 
     * @param themeId テーマID
     * @return テーマKPI詳細
     */
    public ThemeKpiDetailsDto getThemeKpiDetails(Integer themeId) {
        java.util.Optional<Theme> themeOpt = themeRepository.findById(themeId);
        if (themeOpt.isEmpty()) {
            throw new jp.co.toshiba.ditc.themekpi.exception.ThemeNotFoundException("テーマID " + themeId + " が見つかりません。");
        }
        Theme theme = themeOpt.get();

        List<MiddleKpi> middleKpis = middleKpiRepository.findByTheme(themeId);
        java.util.Map<String, java.util.List<MiddleKpi>> outcomeMiddleKpiMap = new java.util.HashMap<>();
        for (MiddleKpi mk : middleKpis) {
            String outcomeKpiName = "";
            if (mk.getOutcomeKpi() != null && mk.getOutcomeKpi().getKpiDefinition() != null) {
                outcomeKpiName = mk.getOutcomeKpi().getKpiDefinition().getName();
            }
            outcomeMiddleKpiMap.computeIfAbsent(outcomeKpiName, k -> new java.util.ArrayList<>()).add(mk);
        }

        List<LeadingKpi> leadingKpis = leadingKpiRepository.findByTheme(themeId);

        return new ThemeKpiDetailsDto(theme, outcomeMiddleKpiMap, leadingKpis);
    }
    
    /**
     * 指標情報一覧を取得する。
     * 
     * @return 指標情報一覧
     */
    public List<KpiListItemDto> getKpiListItems(Integer fiscalYear) {
        
        AchivementRatioFunction achivementRatioFunction = new AchivementRatioFunction();        
        List<KpiListItemDto> KpiList = new java.util.ArrayList<>();            
        CheckActualValueInput checkActualValueInput = new CheckActualValueInput();
        
        //指定された年度のテーマを全て取得する
        List<Theme> getThemesByFiscalYear = themeRepository.findByFiscalYear(fiscalYear);

        //取得したデータからKpiListItemDtoを作成してKpiListに追加していく
        for (Theme theme : getThemesByFiscalYear) {
            
                

            ThemeKpiDetailsDto themeKpiDetailsDto = this.getThemeKpiDetails(theme.getId());
            boolean checkInput = true;


            //結果指標と中間指標の組み合わせが空かnullならfalseを返す
            if(themeKpiDetailsDto.getOutcomeMiddleKpi()==null || themeKpiDetailsDto.getOutcomeMiddleKpi().isEmpty()){
                checkInput = false;
            }

            //themeKpiDetailsDto.outcomeMiddleKpiのMap<String,List<MiddleKpi>>型から
            //Map<String,Map<String, BigDecimal>>型に変換する
            Map<String, Map<String, BigDecimal>> middleKpiMap = new java.util.HashMap<>();
            for (Map.Entry<String, List<MiddleKpi>> entry : themeKpiDetailsDto.getOutcomeMiddleKpi().entrySet()) {

                String outerKey = entry.getKey();
                List<MiddleKpi> middleKpiList = entry.getValue();
                Map<String, BigDecimal> innerMap = new java.util.HashMap<String, BigDecimal>();    


                for( MiddleKpi middleKpi : middleKpiList ) {

                    //各中間指標の達成率を計算する
                    BigDecimal useVal;
                    useVal = achivementRatioFunction.calculateAchivementRatio(
                        middleKpi.getAnnualTarget(),
                        middleKpi.getBaselineValue(),
                        middleKpi.getQ1Result(),
                        middleKpi.getQ2Result(),
                        middleKpi.getQ3Result(),
                        middleKpi.getQ4Result()
                    );

                    //所定の時期に実績値が入力されているかを判断する
                    if(checkInput == false){
                        
                    }else{
                        checkInput = checkActualValueInput.makeFlag(
                            middleKpi.getQ1Result(),
                            middleKpi.getQ2Result(),
                            middleKpi.getQ3Result(),
                            middleKpi.getQ4Result(),
                            fiscalYear
                        );
                    }

                    innerMap.put(
                        middleKpi.getDefinition(),
                        useVal
                    );

                }

                middleKpiMap.put(outerKey, innerMap);
            }


            //themeKpiDetailsDto.getLeadingKpi()の中身が空かnullならfalseを返す
            if(themeKpiDetailsDto.getLeadingKpi() == null || themeKpiDetailsDto.getLeadingKpi().isEmpty()){
                checkInput = false;
            }


            //themeKpiDetailsDto.leadingKpiのList<LeadingKpi>型から
            //Map<String, BigDecimal>型に変換する
            Map<String, BigDecimal> leadingKpiMap = new java.util.HashMap<>();
            for (LeadingKpi leadingKpi : themeKpiDetailsDto.getLeadingKpi()) {
                // Process each leadingKpi here
                BigDecimal useVal;
                useVal = achivementRatioFunction.calculateAchivementRatio(
                    leadingKpi.getAnnualTarget(),
                    leadingKpi.getBaselineValue(),
                    leadingKpi.getQ1Result(),
                    leadingKpi.getQ2Result(),
                    leadingKpi.getQ3Result(),
                    leadingKpi.getQ4Result()
                );

                //所定の時期に実績値が入力されているかを判断する
                if(checkInput == false){
                    
                }else{
                    checkInput = checkActualValueInput.makeFlag(
                        leadingKpi.getQ1Result(),
                        leadingKpi.getQ2Result(),
                        leadingKpi.getQ3Result(),
                        leadingKpi.getQ4Result(),
                        fiscalYear
                    );
                }

                leadingKpiMap.put(leadingKpi.getDefinition(), useVal);
            }


            //KpiListに追加する

            if(theme.getName() != null ){

                KpiListItemDto kpiListItemDto = new KpiListItemDto(
                theme.getId() != null ? theme.getId(): null,
                theme.getName(),
                theme.getCustomId() != null ? theme.getCustomId(): null,
                fiscalYear,
                theme.getTechDomain() != null ? theme.getTechDomain().getName() : null,
                theme.getMajorThemeCategory() != null ? theme.getMajorThemeCategory().getName() : null,
                theme.getSegment() != null ? theme.getSegment().getName() : null,
                theme.getLifeCycle() != null ? theme.getLifeCycle().getName() : null,
                theme.getThemeDivision() != null ? theme.getThemeDivision().getName() : null,
                theme.getDitcMember() != null ? theme.getDitcMember().getName() : null,
                theme.getPolicy() != null ? theme.getPolicy().getName() : null,
                middleKpiMap,
                leadingKpiMap
                );
                kpiListItemDto.setInputActualValue(checkInput);
                KpiList.add(kpiListItemDto);

            }else{
                continue; //テーマ名がnullの場合はスキップする
            }
        }
    
           
        return KpiList;
    }


    /**
     * 分類項目とフィルタリング項目を取得する。
     * 
     * @return 分類項目とフィルタリング項目
     */
    public ThemeSearchDto getThemeSearch(Integer fiscalYear) {

           
        //年度リストを作成。fiscakYearの前後5年を持つリスト
        //fiscalYearの範囲を4桁に制限
        int startYear = Math.max(fiscalYear - 5, 1875); // 下限を1875年に設定
        int endYear = Math.min(fiscalYear + 5, 2100);   // 上限を2100年に設定
        List<Integer> fiscalYears = IntStream.rangeClosed(startYear, endYear)
                                    .boxed()
                                    .collect(Collectors.toList());

        if(fiscalYear>2100 || fiscalYear<1875){
            throw new ThemeNotFoundException("指定された年度が不正です。1875年から2100年の範囲で指定してください。");
        }
            

        //分類カテゴリ
        List<String> categories = Arrays.asList("大テーマ", "セグメント", "技術領域","骨太の方針", "ライフサイクル", "主担当部門", "テーマ責任者", "結果指標");

        
        //データベースから分類・フィルタリング項目を取得する
        List<MajorThemeCategory> majorcategorys =  majorThemeCategoryRepository.findByYearRange(fiscalYear);
        List<Segment> segments =  segmentRepository.findByYearRange(fiscalYear);
        List<TechDomain> techDomains =   techDomainRepository.findByYearRange(fiscalYear);
        List<LifeCycle> lifeCycles =  lifeCycleRepository.findByYearRange(fiscalYear);
        List<ThemeDivision> themeDivisions = themeDivisionRepository.findByYearRange(fiscalYear);
        List<Policy> policies = policyRepository.findByYearRange(fiscalYear);
        List<DitcMember> ditcMembers = ditcMemberRepository.findAllMembers();
        List<KpiDefinition> kpiDefinitions =  kpiDefinitionRepository.findByYearRange(fiscalYear);

        List<String> majorcat = new ArrayList<>();
        List<String> seg = new ArrayList<>();
        List<String> tech = new ArrayList<>();
        List<String> life = new ArrayList<>();
        List<String> themedi = new ArrayList<>();
        List<String> poli = new ArrayList<>();
        List<String> ditcm = new ArrayList<>();
        List<String> kpiDef = new ArrayList<>();

        //DTOに追加していく
        majorcat = majorcategorys.stream().map(MajorThemeCategory::getName).collect(Collectors.toList());
        seg = segments.stream().map(Segment::getName).collect(Collectors.toList());
        tech = techDomains.stream().map(TechDomain::getName).collect(Collectors.toList());
        life = lifeCycles.stream().map(LifeCycle::getName).collect(Collectors.toList());
        themedi = themeDivisions.stream().map(ThemeDivision::getName).collect(Collectors.toList());
        poli = policies.stream().map(Policy::getName).collect(Collectors.toList());
        ditcm = ditcMembers.stream().map(DitcMember::getName).collect(Collectors.toList());
        kpiDef = kpiDefinitions.stream().map(KpiDefinition::getName).collect(Collectors.toList());


        ThemeSearchDto themeSearchDto = new ThemeSearchDto(
            fiscalYears,
            categories,
            majorcat,
            seg,
            tech,
            life,
            themedi,
            poli,
            ditcm,
            kpiDef
        );

        
        
        return themeSearchDto;

    }
}
