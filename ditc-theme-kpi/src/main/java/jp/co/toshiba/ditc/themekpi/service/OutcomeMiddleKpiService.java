package jp.co.toshiba.ditc.themekpi.service;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jp.co.toshiba.ditc.themekpi.dto.KpiResultDto;
import jp.co.toshiba.ditc.themekpi.dto.OutcomeMiddleKpiInfoDto;
import jp.co.toshiba.ditc.themekpi.entity.KpiDefinition;
import jp.co.toshiba.ditc.themekpi.entity.KpiTarget;
import jp.co.toshiba.ditc.themekpi.entity.MiddleKpi;
import jp.co.toshiba.ditc.themekpi.entity.OutcomeKpi;
import jp.co.toshiba.ditc.themekpi.entity.Theme;
import jp.co.toshiba.ditc.themekpi.exception.KpiDefinitionNotFoundException;
import jp.co.toshiba.ditc.themekpi.exception.MiddleKpiNotFoundException;
import jp.co.toshiba.ditc.themekpi.exception.OutcomeKpiNotFoundException;
import jp.co.toshiba.ditc.themekpi.exception.ThemeNotFoundException;
import jp.co.toshiba.ditc.themekpi.exception.ThemeRegistrationException;
import jp.co.toshiba.ditc.themekpi.repository.KpiDefinitionRepository;
import jp.co.toshiba.ditc.themekpi.repository.KpiTargetRepository;
import jp.co.toshiba.ditc.themekpi.repository.MiddleKpiRepository;
import jp.co.toshiba.ditc.themekpi.repository.OutcomeKpiRepository;
import jp.co.toshiba.ditc.themekpi.repository.ThemeRepository;
import jp.co.toshiba.ditc.themekpi.util.StringUtil;
import jp.co.toshiba.ditc.themekpi.util.ValidationUtil;
import jp.co.toshiba.ditc.themekpi.util.YearRange;

/**
 * 結果指標・中間指標に関するビジネスロジックを提供するサービスクラス。
 *
 * <p>このサービスクラスは以下の機能を実装する。</p>
 * <ul>
 *  <li>結果指標・中間指標の登録</li>
 *  <li>中間指標の実績値更新</li>
 *  <li>結果指標の削除</li>
 *  <li>中間指標の削除</li>
 *  <li>すべての結果指標定義の取得</li>
 *  <li>結果指標IDを用いた結果指標定義の取得</li>
 *  <li>テーマIDを用いた結果指標の年度範囲の取得</li>
 *  <li>テーマIDを用いたテーマの年度の取得</li>
 *  <li>結果指標・中間指標部分情報の取得</li>
 *  <li>中間指標実績値の取得</li>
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
public class OutcomeMiddleKpiService {
    @Autowired private ThemeRepository themeRepository;
    @Autowired private KpiDefinitionRepository kpiDefinitionRepository;
    @Autowired private KpiTargetRepository kpiTargetRepository;
    @Autowired private MiddleKpiRepository middleKpiRepository;
    @Autowired private OutcomeKpiRepository outcomeKpiRepository;

    // Integer themeId; // エラー対策の仮のテーマID。実装の際は削除。
    // Integer middleKpiId; // エラー対策の仮の中間KPI ID。実装の際は削除。
    // Integer leadingKpiId; // エラー対策の仮の先行KPI ID。実装の際は削除。

    /**
     * 結果指標・中間指標の登録や更新を行う。
     * <p>このメソッド内部で詳細画面に遷移するか、実績値入力画面に遷移するかを判断し、返す必要がある。</p>
     * @param themeId テーマID
     * @param outcomeMiddleKpiInfoDto 結果指標・中間指標部分情報DTO
     * @param proceedResultEditPage 実績値入力画面に遷移するかどうかのフラグ
     * @return {@code "/themeKpi/" + encodedThemeId} もしくは {@code "/themeKpi/" + encodedThemeId + "/middleKpi/" + encodedMiddleKpiId + "/result"}
     */
    public String registerOutcomeMiddleKpi(Integer themeId, OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto, boolean proceedResultEditPage) {
        outcomeMiddleKpiInfoDto.setMiddleKpiDefinition(StringUtil.trimToNull(outcomeMiddleKpiInfoDto.getMiddleKpiDefinition()));
        outcomeMiddleKpiInfoDto.setMeasurementItem(StringUtil.trimToNull(outcomeMiddleKpiInfoDto.getMeasurementItem()));
        outcomeMiddleKpiInfoDto.setUnit(StringUtil.trimToNull(outcomeMiddleKpiInfoDto.getUnit()));
        List<List<String>> middleBusinessProject = outcomeMiddleKpiInfoDto.getMiddleBusinessProject();
        if (middleBusinessProject != null) {
            // 新しいArrayListを作成して、不変リストの問題を回避
            List<List<String>> mutableList = new ArrayList<>();
            
            for (List<String> targetProject : middleBusinessProject) {
                if (targetProject != null && targetProject.size() >= 2) {
                    // 内部のリストも可変リストに変換
                    List<String> mutableProject = new ArrayList<>(targetProject);
                    String division = mutableProject.get(0);
                    String project = mutableProject.get(1);
                    
                    // 両方ともnullまたは空文字でない場合のみ追加
                    if (!((division == null || division.isEmpty()) && (project == null || project.isEmpty()))) {
                        mutableList.add(mutableProject);
                    }
                }
            }
            
            outcomeMiddleKpiInfoDto.setMiddleBusinessProject(mutableList.isEmpty() ? null : mutableList);
        }
        try {
            // 入力チェック
            ValidationUtil.validateOutcomeMiddleKpiInfoDto(getOutcomeKpiDefinitionById(outcomeMiddleKpiInfoDto.getOutcomeKpiDefinitionId()), outcomeMiddleKpiInfoDto);
            ValidationUtil.validateOutcomeKpiYearRange(getOutcomeKpiYearRangeByThemeId(outcomeMiddleKpiInfoDto.getOutcomeKpiDefinitionId()), themeRepository.getThemeFiscalYearById(themeId));
        } catch (IllegalArgumentException e) {
            throw new ThemeRegistrationException(e.getMessage(), e);
        }
        try {
            OutcomeKpi outcomeKpi;
            MiddleKpi middleKpi;
            KpiDefinition kpiDefinition;
            List<KpiTarget> kpiTargets = new ArrayList<>();

            // 中間指標IDがあれば取り出し、なければ新規作成（中間指標IDがデータベース上に存在するかどうかのチェックも行う）
            if(outcomeMiddleKpiInfoDto.getMiddleKpiId() != null){
                Optional<MiddleKpi> middleKpiOpt = middleKpiRepository.findById(outcomeMiddleKpiInfoDto.getMiddleKpiId());
                if(middleKpiOpt.isPresent()){
                    middleKpi = middleKpiOpt.get();
                } else {
                    throw new MiddleKpiNotFoundException("中間指標ID " + outcomeMiddleKpiInfoDto.getMiddleKpiId() + " が見つかりません。");
                }
            } else {
                middleKpi = new MiddleKpi();
            }

            Integer outcomeKpiId = middleKpi.getOutcomeKpi() != null ? middleKpi.getOutcomeKpi().getId() : null;
            // 結果指標IDがあれば取り出し、なければ新規作成（結果指標IDがデータベース上に存在するかどうかのチェックも行う）
            if(outcomeKpiId != null){
                Optional<OutcomeKpi> outcomeKpiOpt = outcomeKpiRepository.findById(outcomeKpiId);
                if(outcomeKpiOpt.isPresent()){
                    outcomeKpi = outcomeKpiOpt.get();
                } else {
                    throw new OutcomeKpiNotFoundException("結果指標ID " + outcomeKpiId + " が見つかりません。");
                }
            } else {
                outcomeKpi = new OutcomeKpi();
                if (themeRepository.existsById(themeId)) {
                    Theme theme = new Theme();
                    theme.setId(themeId);
                    outcomeKpi.setTheme(theme);
                } else {
                    throw new ThemeNotFoundException("テーマID " + themeId + " が見つかりません。");
                }
            }

            // 中間指標が更新される場合は既存のKpiTargetsを削除
            if(middleKpi.getId() != null){
                kpiTargetRepository.deleteByMiddleKpiId(middleKpi.getId());
            }
            
            // 結果指標定義IDがあれば取り出し（結果指標定義IDがデータベース上に存在するかどうかのチェックも行う）
            if(outcomeMiddleKpiInfoDto.getOutcomeKpiDefinitionId() != null){
                Optional<KpiDefinition> kpiDefinitionOpt = kpiDefinitionRepository.findById(outcomeMiddleKpiInfoDto.getOutcomeKpiDefinitionId());
                if(kpiDefinitionOpt.isPresent()){
                    kpiDefinition = kpiDefinitionOpt.get();
                    outcomeKpi.setKpiDefinition(kpiDefinition);   // 結果指標定義が選択された場合のみ結果指標定義をセット
                } else {
                    throw new KpiDefinitionNotFoundException("結果指標定義ID " + outcomeMiddleKpiInfoDto.getOutcomeKpiDefinitionId() + " が見つかりません。");
                }
            }
            
            // 中間指標のセット
            middleKpi.setOutcomeKpi(outcomeKpi);
            middleKpi.setDefinition(outcomeMiddleKpiInfoDto.getMiddleKpiDefinition());
            middleKpi.setMeasurementItem(outcomeMiddleKpiInfoDto.getMeasurementItem());
            middleKpi.setUnit(outcomeMiddleKpiInfoDto.getUnit());
            middleKpi.setBaselineValue(outcomeMiddleKpiInfoDto.getBaselineValue());
            middleKpi.setLastYearValue(outcomeMiddleKpiInfoDto.getLastYearValue());
            middleKpi.setFirstHalfTarget(outcomeMiddleKpiInfoDto.getFirstHalfTarget());
            middleKpi.setAnnualTarget(outcomeMiddleKpiInfoDto.getAnnualTarget());

            // KpiTargetエンティティを作成
            if(outcomeMiddleKpiInfoDto.getMiddleBusinessProject() != null){
                for(List<String> targetProject: outcomeMiddleKpiInfoDto.getMiddleBusinessProject()){
                    String division = StringUtil.trimToNull(targetProject.get(0));
                    String project = StringUtil.trimToNull(targetProject.get(1));
                    if ((division != null && !division.isEmpty()) || (project != null && !project.isEmpty())) {
                        KpiTarget kpiTarget = new KpiTarget();
                        kpiTarget.setBusinessDivision(division);
                        kpiTarget.setProject(project);
                        kpiTargets.add(kpiTarget);
                    }
                }
            }

            // 新規登録あるいは更新処理
            outcomeKpi = outcomeKpiRepository.save(outcomeKpi);
            middleKpi.setOutcomeKpi(outcomeKpi);
            middleKpi = middleKpiRepository.save(middleKpi);
            for (KpiTarget kpiTarget : kpiTargets) {
                kpiTarget.setMiddleKpi(middleKpi);
            }
            kpiTargetRepository.saveAll(kpiTargets);

            if(proceedResultEditPage){
                String encodedThemeId = URLEncoder.encode(themeId.toString(), "UTF-8");
                String encodedMiddleKpiId = URLEncoder.encode(middleKpi.getId().toString(), "UTF-8");
                return "/themeKpi/" + encodedThemeId + "/middleKpi/" + encodedMiddleKpiId + "/result"; // 実績値入力画面のパスを返す。
            }else{
                String encodedThemeId = URLEncoder.encode(themeId.toString(), "UTF-8");
                return "/themeKpi/" + encodedThemeId;  //登録したテーマの詳細画面のパスを返す。
            }

        } catch (UnsupportedEncodingException e) {
            throw new ThemeRegistrationException("URLエンコードに失敗しました", e);
        } catch (Exception e) {
            throw new ThemeRegistrationException("ターゲットの登録中にエラーが発生しました", e);
        }
    }

    /**
     * 中間指標の実績値を更新する。
     * 
     * @param themeId テーマID
     * @param middleKpiId 中間指標ID
     * @param middleKpiResultDto 中間指標実績値DTO
     * @return {@code "/themeKpi/" + encodedThemeId + "/middleKpi/" + encodedMiddleKpiId + "/edit"}  結果指標・中間指標部分情報の編集画面へのリダイレクトURL
     *
     */
    public String updateMiddleKpiResult(Integer themeId, Integer middleKpiId, KpiResultDto middleKpiResultDto) {
        try {
            ValidationUtil.validateKpiResultDto(middleKpiResultDto);   // 入力チェック
        } catch (IllegalArgumentException e) {
            throw new ThemeRegistrationException(e.getMessage(), e);
        }
        try {
            MiddleKpi middleKpi;
            Optional<MiddleKpi> middleKpiOptional = middleKpiRepository.findById(middleKpiId);
            // 中間指標が存在するかチェック
            if (middleKpiOptional.isPresent()) {
                middleKpi = middleKpiOptional.get();
            } else {
                throw new MiddleKpiNotFoundException("中間指標ID " + middleKpiId + " が見つかりません。");
            }

            // 中間指標実績値のセット
            middleKpi.setQ1Result(middleKpiResultDto.getQ1Result());
            middleKpi.setQ2Result(middleKpiResultDto.getQ2Result());
            middleKpi.setQ3Result(middleKpiResultDto.getQ3Result());
            middleKpi.setQ4Result(middleKpiResultDto.getQ4Result());
            middleKpiRepository.save(middleKpi);

            String encodedThemeId = URLEncoder.encode(themeId.toString(), "UTF-8");
            String encodedMiddleKpiId = URLEncoder.encode(middleKpiId.toString(), "UTF-8");
            return "/themeKpi/" + encodedThemeId + "/middleKpi/" + encodedMiddleKpiId + "/edit";  // 結果指標と中間指標の情報入力画面へのリダイレクトURL
        } catch (UnsupportedEncodingException e) {
            throw new ThemeRegistrationException("URLエンコードに失敗しました", e);
        } catch (Exception e) {
            throw new ThemeRegistrationException("中間指標の更新中にエラーが発生しました", e);
        }
    }

    /**
     * 結果指標を削除する。
     * @param  outcomeKpiId 結果指標ID
     */
    public void deleteOutcomeKpi(Integer outcomeKpiId) {
    try {
        if (outcomeKpiId == null) {
            throw new OutcomeKpiNotFoundException("結果指標IDが無効です。");
        }
        if (!outcomeKpiRepository.findById(outcomeKpiId).isPresent()) {
            throw new OutcomeKpiNotFoundException("結果指標ID " + outcomeKpiId + " が見つかりません。");
        }
        outcomeKpiRepository.deleteById(outcomeKpiId);
        } catch (Exception e) {
            throw new ThemeRegistrationException("結果指標の削除中にエラーが発生しました", e);
        }
    }
    /**
     * 中間指標を削除する。
     * @param middleKpiId 中間指標ID
     */
    public void deleteMiddleKpi(Integer middleKpiId) {
        try {
            // MiddleKpi取得
            Optional<MiddleKpi> middleKpiOpt = middleKpiRepository.findById(middleKpiId);
            if (!middleKpiOpt.isPresent()) {
                throw new MiddleKpiNotFoundException("中間指標ID " + middleKpiId + " が見つかりません。");
            }
            MiddleKpi middleKpi = middleKpiOpt.get();
            // OutcomeKpi削除
            if (middleKpi.getOutcomeKpi() != null) {
                deleteOutcomeKpi(middleKpi.getOutcomeKpi().getId());
                // Integer outcomeKpiId = middleKpi.getOutcomeKpi().getId();
                // List<MiddleKpi> associatedMiddleKpis = middleKpiRepository.findByOutcomeKpi(outcomeKpiId);
                // if (associatedMiddleKpis.size() <= 1) {
                //     // 他に関連する中間指標がなければ結果指標も削除
                //     deleteOutcomeKpi(outcomeKpiId);
                // }
            }
            // MiddleKpi削除
            middleKpiRepository.deleteById(middleKpiId);
        } catch (Exception e) {
            throw new ThemeRegistrationException("中間指標の削除中にエラーが発生しました", e);
        }
    }

    /**
     * 指定された年度のの結果指標定義を取得する。
     * 
     * @return 結果指標定義一覧
     */
    public List<KpiDefinition> getOutcomeKpiDefinitions(int fiscalYear) {
        List<KpiDefinition> kpiDefinitions = kpiDefinitionRepository.findByYearRange(fiscalYear);
        return kpiDefinitions;
    }

    /**
     * 結果指標定義IDで結果指標定義を取得する。
     * 
     * @param outcomeKpiDefinitionId 結果指標定義ID
     * @return 結果指標定義
     */
    public KpiDefinition getOutcomeKpiDefinitionById(Integer outcomeKpiDefinitionId) {
        Optional<KpiDefinition> kpiDefinitionOpt = kpiDefinitionRepository.findById(outcomeKpiDefinitionId);
        if(kpiDefinitionOpt.isPresent()){
            return kpiDefinitionOpt.get();
        }else {
            throw new KpiDefinitionNotFoundException("結果指標定義ID " + outcomeKpiDefinitionId + " が見つかりません。");
        }
    }

    /**
     * テーマIDで結果指標の年度範囲を取得する。
     * @param outcomeKpiDefinitionId 結果指標定義ID
     * @return 結果指標の年度範囲
     */
    public YearRange getOutcomeKpiYearRangeByThemeId(Integer outcomeKpiDefinitionId) {
        Integer[] yearRange = new Integer[2];
        Optional<KpiDefinition> kpiDefinitionOpt = kpiDefinitionRepository.findById(outcomeKpiDefinitionId);
        if(kpiDefinitionOpt.isPresent()){
            KpiDefinition kpiDefinition = kpiDefinitionOpt.get();
            yearRange[0] = kpiDefinition.getStartYear();
            yearRange[1] = kpiDefinition.getEndYear();
            return new YearRange(yearRange[0], yearRange[1]);
        }else {
            throw new KpiDefinitionNotFoundException("結果指標定義ID " + outcomeKpiDefinitionId + " が見つかりません。");
        }
    }

    /**
     * 結果指標・中間指標情報部分情報を取得する。
     * @param middleKpiId 中間指標ID
     * @return 結果指標・中間指標部分情報
     */
    public OutcomeMiddleKpiInfoDto getOutcomeMiddleKpiInfo(Integer middleKpiId) {
        OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = new OutcomeMiddleKpiInfoDto();
        Optional<MiddleKpi> middleKpiOpt = middleKpiRepository.findById(middleKpiId);
        MiddleKpi middleKpi;
        if(middleKpiOpt.isPresent()){
            middleKpi = middleKpiOpt.get();
        }else {
            throw new MiddleKpiNotFoundException("中間指標ID " + middleKpiId + " が見つかりません。");
        }

        if(middleKpi.getOutcomeKpi() != null){
            Integer kpiDefinitionId = middleKpi.getOutcomeKpi().getKpiDefinition().getId();
            outcomeMiddleKpiInfoDto.setOutcomeKpiDefinitionId(kpiDefinitionId);
        }

        List<KpiTarget> kpiTargets = kpiTargetRepository.findByMiddleKpiId(middleKpiId);
        if(kpiTargets != null){
            List<List<String>> businessProjects = new ArrayList<>();
            for(KpiTarget kpiTarget : kpiTargets){
                List<String> businessProject = new ArrayList<>();
                businessProject.add(kpiTarget.getBusinessDivision());
                businessProject.add(kpiTarget.getProject());
                businessProjects.add(businessProject);
            }
            outcomeMiddleKpiInfoDto.setMiddleBusinessProject(businessProjects);
        }
        outcomeMiddleKpiInfoDto.setMiddleKpiId(middleKpi.getId());
        outcomeMiddleKpiInfoDto.setMiddleKpiDefinition(middleKpi.getDefinition());
        outcomeMiddleKpiInfoDto.setMeasurementItem(middleKpi.getMeasurementItem());
        outcomeMiddleKpiInfoDto.setUnit(middleKpi.getUnit());
        outcomeMiddleKpiInfoDto.setLastYearValue(middleKpi.getLastYearValue());
        outcomeMiddleKpiInfoDto.setFirstHalfTarget(middleKpi.getFirstHalfTarget());
        outcomeMiddleKpiInfoDto.setAnnualTarget(middleKpi.getAnnualTarget());
        outcomeMiddleKpiInfoDto.setBaselineValue(middleKpi.getBaselineValue());

        return outcomeMiddleKpiInfoDto;
    }

    /**
     * 中間指標実績値を取得する。
     *
     * @param middleKpiId 中間指標ID
     * @return 中間指標の実績値
     */
    public KpiResultDto getMiddleKpiResult(Integer middleKpiId) {
        KpiResultDto middleKpiResultDto = new KpiResultDto();
        Optional<MiddleKpi> middleKpiOpt = middleKpiRepository.findById(middleKpiId);
        MiddleKpi middleKpi;
        if(middleKpiOpt.isPresent()){
            middleKpi = middleKpiOpt.get();
        }else {
            throw new MiddleKpiNotFoundException("中間指標ID " + middleKpiId + " が見つかりません。");
        }

        middleKpiResultDto.setQ1Result(middleKpi.getQ1Result());
        middleKpiResultDto.setQ2Result(middleKpi.getQ2Result());
        middleKpiResultDto.setQ3Result(middleKpi.getQ3Result());
        middleKpiResultDto.setQ4Result(middleKpi.getQ4Result());
        return middleKpiResultDto;
    }
}
