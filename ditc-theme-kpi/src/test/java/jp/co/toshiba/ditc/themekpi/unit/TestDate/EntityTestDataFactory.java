package jp.co.toshiba.ditc.themekpi.unit.TestDate;

import static java.util.function.Function.identity;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

import jp.co.toshiba.ditc.themekpi.entity.DitcMember;
import jp.co.toshiba.ditc.themekpi.entity.KpiDefinition;
import jp.co.toshiba.ditc.themekpi.entity.KpiTarget;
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
import jp.co.toshiba.ditc.themekpi.repository.DitcMemberRepository;
import jp.co.toshiba.ditc.themekpi.repository.KpiDefinitionRepository;
import jp.co.toshiba.ditc.themekpi.repository.KpiTargetRepository;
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

/**
 * CSVファイルからEntityテストデータを作成するファクトリクラス。
 * 
 * <p>testdata/フォルダ内のCSVファイルを読み込んで、対応するEntityオブジェクトのリストを生成する。</p>
 * <p>テストで使用する各Entityのテストデータを提供する。</p>
 * <p>各属性エンティティCSVファイルには3つのテストレコード（id=1,2,3）が含まれている。</p>
 * <p>ID=4のテーマは26年度用、ID=5のテーマ、指標データは異常系テスト用のデータである。</p>
 * <br>
 * <P>Entityを作成するcreateXXXTestData(), データベースをテストデータで初期化するinitXXXRepository()の2種類のメソッドを提供する。</p>
 */
public class EntityTestDataFactory {
    
    private static final String TESTDATA_PATH_PREFIX = "testdata/";
    
    /**
     * ThemeエンティティのテストデータをCSVから作成する。
     * 
     * @return Themeエンティティのリスト
     * @throws IOException CSVファイル読み込み時の例外
     */
    public static List<Theme> createThemeTestData() throws IOException {
        return createThemeFromCsv(TESTDATA_PATH_PREFIX + "Theme_test_data.csv");
    }
    
    /**
     * TechDomainエンティティのテストデータをCSVから作成する。
     * 
     * @return TechDomainエンティティのリスト
     * @throws IOException CSVファイル読み込み時の例外
     */
    public static List<TechDomain> createTechDomainTestData() throws IOException {
        return createTechDomainFromCsv(TESTDATA_PATH_PREFIX + "TechDomain_test_data.csv");
    }
    
    /**
     * MajorThemeCategoryエンティティのテストデータをCSVから作成する。
     * 
     * @return MajorThemeCategoryエンティティのリスト
     * @throws IOException CSVファイル読み込み時の例外
     */
    public static List<MajorThemeCategory> createMajorThemeCategoryTestData() throws IOException {
        return createMajorThemeCategoryFromCsv(TESTDATA_PATH_PREFIX + "MajorThemeCategory_test_data.csv");
    }
    
    /**
     * ThemeDivisionエンティティのテストデータをCSVから作成する。
     * 
     * @return ThemeDivisionエンティティのリスト
     * @throws IOException CSVファイル読み込み時の例外
     */
    public static List<ThemeDivision> createThemeDivisionTestData() throws IOException {
        return createThemeDivisionFromCsv(TESTDATA_PATH_PREFIX + "ThemeDivision_test_data.csv");
    }
    
    /**
     * DitcMemberエンティティのテストデータをCSVから作成する。
     * 
     * @return DitcMemberエンティティのリスト
     * @throws IOException CSVファイル読み込み時の例外
     */
    public static List<DitcMember> createDitcMemberTestData() throws IOException {
        return createDitcMemberFromCsv(TESTDATA_PATH_PREFIX + "DitcMember_test_data.csv");
    }
    
    /**
     * SegmentエンティティのテストデータをCSVから作成する。
     * 
     * @return Segmentエンティティのリスト
     * @throws IOException CSVファイル読み込み時の例外
     */
    public static List<Segment> createSegmentTestData() throws IOException {
        return createSegmentFromCsv(TESTDATA_PATH_PREFIX + "Segment_test_data.csv");
    }
    
    /**
     * PolicyエンティティのテストデータをCSVから作成する。
     * 
     * @return Policyエンティティのリスト
     * @throws IOException CSVファイル読み込み時の例外
     */
    public static List<Policy> createPolicyTestData() throws IOException {
        return createPolicyFromCsv(TESTDATA_PATH_PREFIX + "Policy_test_data.csv");
    }
    
    /**
     * LifeCycleエンティティのテストデータをCSVから作成する。
     * 
     * @return LifeCycleエンティティのリスト
     * @throws IOException CSVファイル読み込み時の例外
     */
    public static List<LifeCycle> createLifeCycleTestData() throws IOException {
        return createLifeCycleFromCsv(TESTDATA_PATH_PREFIX + "LifeCycle_test_data.csv");
    }
    
    /**
     * KpiDefinitionエンティティのテストデータをCSVから作成する。
     * 
     * @return KpiDefinitionエンティティのリスト
     * @throws IOException CSVファイル読み込み時の例外
     */
    public static List<KpiDefinition> createKpiDefinitionTestData() throws IOException {
        return createKpiDefinitionFromCsv(TESTDATA_PATH_PREFIX + "KpiDefinition_test_data.csv");
    }
    
    /**
     * OutcomeKpiエンティティのテストデータをCSVから作成する。
     * 
     * @return OutcomeKpiエンティティのリスト
     * @throws IOException CSVファイル読み込み時の例外
     */
    public static List<OutcomeKpi> createOutcomeKpiTestData() throws IOException {
        return createOutcomeKpiFromCsv(TESTDATA_PATH_PREFIX + "OutcomeKpi_test_data.csv");
    }
    
    /**
     * MiddleKpiエンティティのテストデータをCSVから作成する。
     * 
     * @return MiddleKpiエンティティのリスト
     * @throws IOException CSVファイル読み込み時の例外
     */
    public static List<MiddleKpi> createMiddleKpiTestData() throws IOException {
        return createMiddleKpiFromCsv(TESTDATA_PATH_PREFIX + "MiddleKpi_test_data.csv");
    }
    
    /**
     * LeadingKpiエンティティのテストデータをCSVから作成する。
     * 
     * @return LeadingKpiエンティティのリスト
     * @throws IOException CSVファイル読み込み時の例外
     */
    public static List<LeadingKpi> createLeadingKpiTestData() throws IOException {
        return createLeadingKpiFromCsv(TESTDATA_PATH_PREFIX + "LeadingKpi_test_data.csv");
    }
    
    /**
     * KpiTargetエンティティのテストデータをCSVから作成する。
     * 
     * @return KpiTargetエンティティのリスト
     * @throws IOException CSVファイル読み込み時の例外
     */
    public static List<KpiTarget> createKpiTargetTestData() throws IOException {
        return createKpiTargetFromCsv(TESTDATA_PATH_PREFIX + "KpiTarget_test_data.csv");
    }

    /**
     * 技術領域等のデータベースをテストデータで初期化する。
     * @param techDomainRepository
     * @param majorThemeCategoryRepository
     * @param themeDivisionRepository
     * @param ditcMemberRepository
     * @param segmentRepository
     * @param policyRepository
     * @param lifeCycleRepository
     * @param kpiDefinitionRepository
     * @throws IOException
     */
    public static void initAttributeRepositories(
        TechDomainRepository techDomainRepository,
        MajorThemeCategoryRepository majorThemeCategoryRepository,
        ThemeDivisionRepository themeDivisionRepository,
        DitcMemberRepository ditcMemberRepository,
        SegmentRepository segmentRepository,
        PolicyRepository policyRepository,
        LifeCycleRepository lifeCycleRepository,
        KpiDefinitionRepository kpiDefinitionRepository
    ) throws IOException {
        var techDomains = createTechDomainTestData();
        var majorThemeCategories = createMajorThemeCategoryTestData();
        var themeDivisions = createThemeDivisionTestData();
        var ditcMembers = createDitcMemberTestData();
        var segments = createSegmentTestData();
        var policies = createPolicyTestData();
        var lifeCycles = createLifeCycleTestData();
        var kpiDefinitions = createKpiDefinitionTestData();

        techDomains.forEach(t -> {t.setId(null);});
        majorThemeCategories.forEach(m -> {m.setId(null);});
        themeDivisions.forEach(d -> {d.setId(null);});
        segments.forEach(s -> {s.setId(null);});
        policies.forEach(p -> {p.setId(null);});
        lifeCycles.forEach(l -> {l.setId(null);});
        ditcMembers.forEach(d -> {d.setId(null);});
        kpiDefinitions.forEach(k -> {k.setId(null);});

        techDomainRepository.saveAll(techDomains);
        majorThemeCategoryRepository.saveAll(majorThemeCategories);
        themeDivisionRepository.saveAll(themeDivisions);
        segmentRepository.saveAll(segments);
        policyRepository.saveAll(policies);
        lifeCycleRepository.saveAll(lifeCycles);
        ditcMemberRepository.saveAll(ditcMembers);
        kpiDefinitionRepository.saveAll(kpiDefinitions);
    }

    /**
     * テーマ等のデータベースをテストデータで初期化する。
     * @param themeRepository
     * @throws IOException
     */
    public static void initThemeRepositoryWithNormalData(
        ThemeRepository themeRepository
    ) throws IOException{
        var themes = createThemeTestData();
        themes.forEach(t -> {
            if (t.getDitcMember() != null) {
                DitcMember newMember = new DitcMember();
                newMember.setId(t.getDitcMember().getId());
                t.setDitcMember(newMember);
            }
        });
        themes.forEach(t -> {t.setId(null);});
        themeRepository.saveAll(themes.stream().limit(4).toList()); // id=4は保存しない
    }

    public static void initOutcomeKpiRepositoryWithNormalData(
        OutcomeKpiRepository outcomeKpiRepository,
        ThemeRepository themeRepository
    ) throws IOException{
        IntStream.range(0, 4).forEach(i -> {
            themeRepository.findById(i).orElseThrow(() -> new IllegalStateException("必要なテーマが存在しません。EntityTestDataFactory.initThemeRepositoryWithNormalData()を先に実行してください。"));
        });
        var outcomeKpis = createOutcomeKpiTestData();
        outcomeKpis.forEach(k -> {k.setId(null);});
        outcomeKpiRepository.saveAll(outcomeKpis.stream().limit(4).toList()); // id=4は保存しない
    }

    public static void initMiddleKpiRepositoryWithNormalData(
        MiddleKpiRepository middleKpiRepository,
        OutcomeKpiRepository outcomeKpiRepository
    ) throws IOException{
        IntStream.range(0, 4).forEach(i -> {
            outcomeKpiRepository.findById(i).orElseThrow(() -> new IllegalStateException("必要な結果指標が存在しません。EntityTestDataFactory.initOutcomeKpiRepositoryWithNormalData()を先に実行してください。"));
        });
        var middleKpis = createMiddleKpiTestData();
        middleKpis.forEach(k -> {k.setId(null);});
        middleKpiRepository.saveAll(middleKpis.stream().limit(4).toList()); // id=4は保存しない
    }

    public static void initKpiTargetRepositoryWithNormalData(
        KpiTargetRepository kpiTargetRepository,
        MiddleKpiRepository middleKpiRepository
    ) throws IOException{
        IntStream.range(0, 4).forEach(i -> {
            middleKpiRepository.findById(i).orElseThrow(() -> new IllegalStateException("必要な中間指標が存在しません。EntityTestDataFactory.initMiddleKpiRepositoryWithNormalData()を先に実行してください。"));    
        });
        var kpiTargets = createKpiTargetTestData();
        kpiTargets.forEach(k -> {k.setId(null);});
        kpiTargetRepository.saveAll(kpiTargets.stream().limit(4).toList()); // id=4は保存しない
    }

    public static void initLeadingKpiRepositoryWithNormalData(
        LeadingKpiRepository leadingKpiRepository,
        ThemeRepository themeRepository
    ) throws IOException{
        IntStream.range(0, 4).forEach(i -> {
            themeRepository.findById(i).orElseThrow(() -> new IllegalStateException("必要なテーマが存在しません。EntityTestDataFactory.initThemeRepositoryWithNormalData()を先に実行してください。"));
        });
        var leadingKpis = createLeadingKpiTestData();
        leadingKpis.forEach(k -> {k.setId(null);});
        leadingKpiRepository.saveAll(leadingKpis.stream().limit(4).toList()); // id=4は保存しない
    }
    
    // ===========================================
    // Private helper methods for each Entity
    // ===========================================
    
    /**
     * ThemeエンティティをCSVから作成する（参照エンティティIDを含む完全版）。
     * CSVファイルのフォーマット：
     * テーマID,カスタムテーマID,（小）テーマ,テーマ概要,予定成果,年度,技術領域ID,大テーマID,主担当部門ID,テーマ責任者ID,セグメントID,骨太の方針ID,ライフサイクルID,結果指標定義ID
     */
    private static List<Theme> createThemeFromCsv(String csvPath) throws IOException {
        List<String[]> csvData = readCsvFile(csvPath);
        List<Theme> themes = new ArrayList<>();
        
        // 参照エンティティをロードしてマップに格納
        var techDomains = createTechDomainTestData();
        var majorThemeCategories = createMajorThemeCategoryTestData();
        var themeDivisions = createThemeDivisionTestData();
        var ditcMembers = createDitcMemberTestData();
        var segments = createSegmentTestData();
        var policies = createPolicyTestData();
        var lifeCycles = createLifeCycleTestData();
        
        // Skip header row (index 0)
        for (int i = 1; i < csvData.size(); i++) {
            String[] row = csvData.get(i);
            if (row.length >= 13) {
                Theme theme = new Theme();
                theme.setId(parseInteger(row[0]));  // テーマID
                theme.setCustomId(parseString(row[1]));  // カスタムテーマID
                theme.setName(parseString(row[2]));  // （小）テーマ
                theme.setOverview(parseString(row[3]));  // テーマ概要
                theme.setExpectedOutcome(parseString(row[4]));  // 予定成果
                theme.setFiscalYear(parseInteger(row[5]));  // 年度
                
                // 参照エンティティの設定（IDが空でない場合のみ）
                Integer techDomainId = parseInteger(row[6]);  // 技術領域ID
                if (techDomainId != null) {
                    theme.setTechDomain(findEntityById(techDomains, techDomainId));
                }
                
                Integer majorThemeCategoryId = parseInteger(row[7]);  // 大テーマID
                if (majorThemeCategoryId != null) {
                    theme.setMajorThemeCategory(findEntityById(majorThemeCategories, majorThemeCategoryId));
                }
                
                Integer themeDivisionId = parseInteger(row[8]);  // 主担当部門ID
                if (themeDivisionId != null) {
                    theme.setThemeDivision(findEntityById(themeDivisions, themeDivisionId));
                }
                
                Integer ditcMemberId = parseInteger(row[9]);  // テーマ責任者ID
                if (ditcMemberId != null) {
                    theme.setDitcMember(findEntityById(ditcMembers, ditcMemberId));
                }
                
                Integer segmentId = parseInteger(row[10]);  // セグメントID
                if (segmentId != null) {
                    theme.setSegment(findEntityById(segments, segmentId));
                }
                
                Integer policyId = parseInteger(row[11]);  // 骨太の方針ID
                if (policyId != null) {
                    theme.setPolicy(findEntityById(policies, policyId));
                }
                
                Integer lifeCycleId = parseInteger(row[12]);  // ライフサイクルID
                if (lifeCycleId != null) {
                    theme.setLifeCycle(findEntityById(lifeCycles, lifeCycleId));
                }
                
                // 結果指標定義IDは現在未使用（将来の拡張用）
                // Integer kpiDefinitionId = parseInteger(row[13]);
                
                themes.add(theme);
            }
        }
        return themes;
    }
    
    /**
     * TechDomainエンティティをCSVから作成する。
     */
    private static List<TechDomain> createTechDomainFromCsv(String csvPath) throws IOException {
        List<String[]> csvData = readCsvFile(csvPath);
        List<TechDomain> techDomains = new ArrayList<>();
        
        for (int i = 1; i < csvData.size(); i++) {
            String[] row = csvData.get(i);
            if (row.length >= 2) {
                TechDomain techDomain = new TechDomain();
                techDomain.setId(parseInteger(row[0]));  // id
                techDomain.setName(parseString(row[1]));  // 技術領域
                techDomain.setStartYear(parseInteger(row[2]));  // 適用開始年度
                techDomain.setEndYear(parseInteger(row[3]));    // 適用終了年度

                techDomains.add(techDomain);
            }
        }
        return techDomains;
    }
    
    /**
     * MajorThemeCategoryエンティティをCSVから作成する。
     */
    private static List<MajorThemeCategory> createMajorThemeCategoryFromCsv(String csvPath) throws IOException {
        List<String[]> csvData = readCsvFile(csvPath);
        List<MajorThemeCategory> categories = new ArrayList<>();
        
        for (int i = 1; i < csvData.size(); i++) {
            String[] row = csvData.get(i);
            if (row.length >= 2) {
                MajorThemeCategory category = new MajorThemeCategory();
                category.setId(parseInteger(row[0]));  // id
                category.setName(parseString(row[1]));  // 大テーマ
                category.setStartYear(parseInteger(row[2]));  // 適用開始年度
                category.setEndYear(parseInteger(row[3]));    // 適用終了年度

                categories.add(category);
            }
        }
        return categories;
    }
    
    /**
     * ThemeDivisionエンティティをCSVから作成する。
     */
    private static List<ThemeDivision> createThemeDivisionFromCsv(String csvPath) throws IOException {
        List<String[]> csvData = readCsvFile(csvPath);
        List<ThemeDivision> divisions = new ArrayList<>();
        
        for (int i = 1; i < csvData.size(); i++) {
            String[] row = csvData.get(i);
            if (row.length >= 2) {
                ThemeDivision division = new ThemeDivision();
                division.setId(parseInteger(row[0]));  // id
                division.setName(parseString(row[1]));  // 主担当部門
                division.setStartYear(parseInteger(row[2]));  // 適用開始年度
                division.setEndYear(parseInteger(row[3]));    // 適用終了年度

                divisions.add(division);
            }
        }
        return divisions;
    }
    
    /**
     * DitcMemberエンティティをCSVから作成する。
     */
    private static List<DitcMember> createDitcMemberFromCsv(String csvPath) throws IOException {
        List<String[]> csvData = readCsvFile(csvPath);
        List<DitcMember> members = new ArrayList<>();
        
        for (int i = 1; i < csvData.size(); i++) {
            String[] row = csvData.get(i);
            if (row.length >= 2) {
                DitcMember member = new DitcMember();
                member.setId(parseInteger(row[0]));  // id
                member.setName(parseString(row[1]));  // テーマ責任者
                
                members.add(member);
            }
        }
        return members;
    }
    
    /**
     * SegmentエンティティをCSVから作成する。
     */
    private static List<Segment> createSegmentFromCsv(String csvPath) throws IOException {
        List<String[]> csvData = readCsvFile(csvPath);
        List<Segment> segments = new ArrayList<>();
        
        for (int i = 1; i < csvData.size(); i++) {
            String[] row = csvData.get(i);
            if (row.length >= 2) {
                Segment segment = new Segment();
                segment.setId(parseInteger(row[0]));  // id
                segment.setName(parseString(row[1]));  // セグメント
                segment.setStartYear(parseInteger(row[2]));  // 適用開始年度
                segment.setEndYear(parseInteger(row[3]));    // 適用終了年度

                segments.add(segment);
            }
        }
        return segments;
    }
    
    /**
     * PolicyエンティティをCSVから作成する。
     */
    private static List<Policy> createPolicyFromCsv(String csvPath) throws IOException {
        List<String[]> csvData = readCsvFile(csvPath);
        List<Policy> policies = new ArrayList<>();
        
        for (int i = 1; i < csvData.size(); i++) {
            String[] row = csvData.get(i);
            if (row.length >= 2) {
                Policy policy = new Policy();
                policy.setId(parseInteger(row[0]));  // id
                policy.setName(parseString(row[1]));  // 骨太の方針
                policy.setStartYear(parseInteger(row[2]));  // 適用開始年度
                policy.setEndYear(parseInteger(row[3]));    // 適用終了年度

                policies.add(policy);
            }
        }
        return policies;
    }
    
    /**
     * LifeCycleエンティティをCSVから作成する。
     */
    private static List<LifeCycle> createLifeCycleFromCsv(String csvPath) throws IOException {
        List<String[]> csvData = readCsvFile(csvPath);
        List<LifeCycle> lifeCycles = new ArrayList<>();
        
        for (int i = 1; i < csvData.size(); i++) {
            String[] row = csvData.get(i);
            if (row.length >= 2) {
                LifeCycle lifeCycle = new LifeCycle();
                lifeCycle.setId(parseInteger(row[0]));  // id
                lifeCycle.setName(parseString(row[1]));  // ライフサイクル
                lifeCycle.setStartYear(parseInteger(row[2]));  // 適用開始年度
                lifeCycle.setEndYear(parseInteger(row[3]));    // 適用終了年度

                lifeCycles.add(lifeCycle);
            }
        }
        return lifeCycles;
    }
    
    /**
     * KpiDefinitionエンティティをCSVから作成する。
     */
    private static List<KpiDefinition> createKpiDefinitionFromCsv(String csvPath) throws IOException {
        List<String[]> csvData = readCsvFile(csvPath);
        List<KpiDefinition> definitions = new ArrayList<>();
        
        for (int i = 1; i < csvData.size(); i++) {
            String[] row = csvData.get(i);
            if (row.length >= 2) {
                KpiDefinition definition = new KpiDefinition();
                definition.setId(parseInteger(row[0]));  // id
                definition.setName(parseString(row[1]));  // 結果指標定義
                definition.setStartYear(parseInteger(row[2]));  // 適用開始年度
                definition.setEndYear(parseInteger(row[3]));    // 適用終了年度

                definitions.add(definition);
            }
        }
        return definitions;
    }
    
    /**
     * OutcomeKpiエンティティをCSVから作成する（Theme参照とKpiDefinition参照）。
     * CSVファイルのフォーマット：結果指標ID,テーマID,結果指標定義ID
     */
    private static List<OutcomeKpi> createOutcomeKpiFromCsv(String csvPath) throws IOException {
        List<String[]> csvData = readCsvFile(csvPath);
        List<OutcomeKpi> outcomeKpis = new ArrayList<>();
        
        // 参照エンティティをロード
        var themes = createThemeTestData();
        var kpiDefinitions = createKpiDefinitionTestData();
        
        // Skip header row (index 0)
        for (int i = 1; i < csvData.size(); i++) {
            String[] row = csvData.get(i);
            if (row.length >= 3) {  // 結果指標ID,テーマID,結果指標定義ID
                OutcomeKpi outcomeKpi = new OutcomeKpi();
                outcomeKpi.setId(parseInteger(row[0]));  // 結果指標ID
                
                // テーマIDからThemeを設定
                Integer themeId = parseInteger(row[1]);  // テーマID
                if (themeId != null) {
                    Theme theme = findEntityById(themes, themeId);
                    outcomeKpi.setTheme(theme);
                }
                
                // 結果指標定義IDからKpiDefinitionを設定
                Integer kpiDefinitionId = parseInteger(row[2]);  // 結果指標定義ID
                if (kpiDefinitionId != null) {
                    KpiDefinition kpiDefinition = findEntityById(kpiDefinitions, kpiDefinitionId);
                    outcomeKpi.setKpiDefinition(kpiDefinition);
                }
                
                outcomeKpis.add(outcomeKpi);
            }
        }
        return outcomeKpis;
    }
    
    /**
     * MiddleKpiエンティティをCSVから作成する。
     * CSVファイルのフォーマット：
     * 中間指標ID,結果指標ID,その他のフィールド...
     * 
     * 参照関係:
     * - MiddleKpi → OutcomeKpi
     */
    private static List<MiddleKpi> createMiddleKpiFromCsv(String csvPath) throws IOException {
        List<String[]> csvData = readCsvFile(csvPath);
        List<MiddleKpi> middleKpis = new ArrayList<>();
        
        // 参照エンティティをロードしてマップに格納
        var outcomeKpis = createOutcomeKpiTestData();
        var outcomeKpiMap = outcomeKpis.stream().collect(
            java.util.stream.Collectors.toMap(OutcomeKpi::getId, identity(), (existing, replacement) -> existing));
        
        for (int i = 1; i < csvData.size(); i++) {
            String[] row = csvData.get(i);
            if (row.length >= 13) { 
                MiddleKpi middleKpi = new MiddleKpi();

                // 中間指標ID
                middleKpi.setId(parseInteger(row[0]));  
                // OutcomeKpi参照
                Integer outcomeKpiId = parseInteger(row[1]);  // 結果指標ID
                if (outcomeKpiId != null) {
                    OutcomeKpi outcomeKpi = outcomeKpiMap.get(outcomeKpiId);
                    middleKpi.setOutcomeKpi(outcomeKpi);  // 結果指標を設定（nullの場合もある）
                }
                // 中間指標定義
                middleKpi.setDefinition(parseString(row[2]));
                // 計測項目
                middleKpi.setMeasurementItem(parseString(row[3]));
                // 単位
                middleKpi.setUnit(parseString(row[4]));
                // 基準値
                middleKpi.setBaselineValue(parseBigDecimal(row[5]));
                // 前年度実績値
                middleKpi.setLastYearValue(parseBigDecimal(row[6]));
                // 上期目標値
                middleKpi.setFirstHalfTarget(parseBigDecimal(row[7]));
                // 年度目標値
                middleKpi.setAnnualTarget(parseBigDecimal(row[8]));
                // 1Q実績値
                middleKpi.setQ1Result(parseBigDecimal(row[9]));
                // 2Q実績値
                middleKpi.setQ2Result(parseBigDecimal(row[10]));
                // 3Q実績値
                middleKpi.setQ3Result(parseBigDecimal(row[11]));
                // 4Q実績値
                middleKpi.setQ4Result(parseBigDecimal(row[12]));
                
                middleKpis.add(middleKpi);
            }
        }
        return middleKpis;
    }
    
    /**
     * LeadingKpiエンティティをCSVから作成する。
     * 参照関係:
     * - LeadingKpi → Theme
     */
    private static List<LeadingKpi> createLeadingKpiFromCsv(String csvPath) throws IOException {
        List<String[]> csvData = readCsvFile(csvPath);
        List<LeadingKpi> leadingKpis = new ArrayList<>();
        
        // 参照エンティティをロードしてマップに格納
        var themes = createThemeTestData();
        var themeMap = themes.stream().collect(
            java.util.stream.Collectors.toMap(Theme::getId, theme -> theme, (existing, replacement) -> existing));
        
        for (int i = 1; i < csvData.size(); i++) {
            String[] row = csvData.get(i);
            if (row.length >= 13) {
                LeadingKpi leadingKpi = new LeadingKpi();
                // 先行指標ID
                leadingKpi.setId(parseInteger(row[0]));  
                // Theme参照設定
                Integer themeId = parseInteger(row[1]);  // テーマID
                if (themeId != null) {
                    Theme theme = themeMap.get(themeId);
                    leadingKpi.setTheme(theme);  // テーマを設定
                }
                // 先行指標定義
                leadingKpi.setDefinition(parseString(row[2]));
                // 計測項目
                leadingKpi.setMeasurementItem(parseString(row[3]));
                // 単位
                leadingKpi.setUnit(parseString(row[4]));
                // 基準値
                leadingKpi.setBaselineValue(parseBigDecimal(row[5]));
                // 前年度実績値
                leadingKpi.setLastYearValue(parseBigDecimal(row[6]));
                // 上期目標値
                leadingKpi.setFirstHalfTarget(parseBigDecimal(row[7]));
                // 年度目標値
                leadingKpi.setAnnualTarget(parseBigDecimal(row[8]));
                // 1Q実績値
                leadingKpi.setQ1Result(parseBigDecimal(row[9]));
                // 2Q実績値
                leadingKpi.setQ2Result(parseBigDecimal(row[10]));
                // 3Q実績値
                leadingKpi.setQ3Result(parseBigDecimal(row[11]));
                // 4Q実績値
                leadingKpi.setQ4Result(parseBigDecimal(row[12]));
                
                leadingKpis.add(leadingKpi);
            }
        }
        return leadingKpis;
    }
    
    /**
     * KpiTargetエンティティをCSVから作成する。
     * CSVファイルのフォーマット：
     * 中間評価対象ID,中間指標ID,その他のフィールド...
     * 
     * 参照関係:
     * - KpiTarget → MiddleKpi
     */
    private static List<KpiTarget> createKpiTargetFromCsv(String csvPath) throws IOException {
        List<String[]> csvData = readCsvFile(csvPath);
        List<KpiTarget> kpiTargets = new ArrayList<>();
        
        // 参照エンティティをロードしてマップに格納
        var middleKpis = createMiddleKpiTestData();
        var middleKpiMap = middleKpis.stream().collect(
            java.util.stream.Collectors.toMap(MiddleKpi::getId, kpi -> kpi, (existing, replacement) -> existing));
        
        for (int i = 1; i < csvData.size(); i++) {
            String[] row = csvData.get(i);
            if (row.length >= 2) {  // 中間評価対象ID,中間指標ID
                KpiTarget kpiTarget = new KpiTarget();
                kpiTarget.setId(parseInteger(row[0]));  // 中間評価対象ID
                
                // MiddleKpi参照設定
                Integer middleKpiId = parseInteger(row[1]);  // 中間指標ID
                if (middleKpiId != null) {
                    MiddleKpi middleKpi = middleKpiMap.get(middleKpiId);
                    kpiTarget.setMiddleKpi(middleKpi);  // 中間指標を設定（nullの場合もある）
                }
                
                kpiTargets.add(kpiTarget);
            }
        }
        return kpiTargets;
    }
    
    // ===========================================
    // Utility methods
    // ===========================================
    
    /**
     * CSVファイルを読み込んで文字列配列のリストとして返す。
     */
    private static List<String[]> readCsvFile(String csvPath) throws IOException {
        List<String[]> data = new ArrayList<>();
        Resource resource = new ClassPathResource(csvPath);
        
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Simple CSV parsing (handles quotes and commas)
                String[] fields = parseCsvLine(line);
                data.add(fields);
            }
        }
        return data;
    }
    
    /**
     * CSV行を解析して文字列配列に分割する。
     */
    private static String[] parseCsvLine(String line) {
        List<String> fields = new ArrayList<>();
        boolean inQuotes = false;
        StringBuilder field = new StringBuilder();
        
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            
            if (c == '"') {
                if (inQuotes && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    // Double quote - escaped quote
                    field.append('"');
                    i++; // Skip next quote
                } else {
                    // Toggle quote state
                    inQuotes = !inQuotes;
                }
            } else if (c == ',' && !inQuotes) {
                // Field separator
                fields.add(field.toString());
                field = new StringBuilder();
            } else {
                field.append(c);
            }
        }
        fields.add(field.toString());
        
        return fields.toArray(new String[0]);
    }
    
    /**
     * 文字列をIntegerに変換する。空文字列やnullの場合はnullを返す。
     * 「2025年度」のような形式の場合は数値部分のみを抽出する。
     */
    private static Integer parseInteger(String value) {
        if (value == null || value.trim().isEmpty() || value.equals("\"\"")) {
            return null;
        }
        try {
            String cleanValue = value.trim();
            // 「年度」が含まれている場合は数値部分のみを抽出
            if (cleanValue.contains("年度")) {
                cleanValue = cleanValue.replace("年度", "").trim();
            }
            return Integer.parseInt(cleanValue);
        } catch (NumberFormatException e) {
            return null;
        }
    }
    
    /**
     * 文字列をパースする。空の引用符の場合はnullを返す。
     */
    private static String parseString(String value) {
        if (value == null || value.equals("\"\"")) {
            return null;
        }
        if (value.trim().isEmpty()) {
            return null;
        }
        return value.trim();
    }

    private static BigDecimal parseBigDecimal(String value) {
        String str = parseString(value);
        if (str == null) {
            return null;
        }
        try {
            return new BigDecimal(str);
        } catch (NumberFormatException e) {
            return null;
        }
    }
    
    /**
     * エンティティリストからIDで指定されたエンティティを検索する。
     * エンティティはIDを持つ基底インターフェースがないため、リフレクションを使用。
     * 
     * @param <T> エンティティの型
     * @param entities エンティティのリスト
     * @param id 検索するID
     * @return 見つかったエンティティ、見つからない場合はnull
     */
    private static <T> T findEntityById(List<T> entities, Integer id) {
        if (id == null || entities == null) {
            return null;
        }
        
        for (T entity : entities) {
            try {
                // リフレクションでgetIdメソッドを呼び出し
                var idMethod = entity.getClass().getMethod("getId");
                Integer entityId = (Integer) idMethod.invoke(entity);
                if (id.equals(entityId)) {
                    return entity;
                }
            } catch (Exception e) {
                // リフレクション失敗時は無視してnullを返す
                return null;
            }
        }
        return null;
    }
}