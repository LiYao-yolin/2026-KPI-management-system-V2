package jp.co.toshiba.ditc.themekpi.unit.TestFile.repository;

import static org.junit.jupiter.api.Assertions.*;

import jp.co.toshiba.ditc.themekpi.entity.OutcomeKpi;
import jp.co.toshiba.ditc.themekpi.entity.Theme;
import jp.co.toshiba.ditc.themekpi.repository.DitcMemberRepository;
import jp.co.toshiba.ditc.themekpi.repository.KpiDefinitionRepository;
import jp.co.toshiba.ditc.themekpi.repository.KpiTargetRepository;
import jp.co.toshiba.ditc.themekpi.repository.LeadingKpiRepository;
import jp.co.toshiba.ditc.themekpi.repository.OutcomeKpiRepository;
import jp.co.toshiba.ditc.themekpi.repository.TechDomainRepository;
import jp.co.toshiba.ditc.themekpi.repository.MajorThemeCategoryRepository;
import jp.co.toshiba.ditc.themekpi.repository.MiddleKpiRepository;
import jp.co.toshiba.ditc.themekpi.repository.ThemeDivisionRepository;
import jp.co.toshiba.ditc.themekpi.repository.SegmentRepository;
import jp.co.toshiba.ditc.themekpi.repository.PolicyRepository;
import jp.co.toshiba.ditc.themekpi.repository.LifeCycleRepository;
import jp.co.toshiba.ditc.themekpi.repository.ThemeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import jp.co.toshiba.ditc.themekpi.unit.TestDate.EntityTestDataFactory;

import java.util.*;

/**
 * OutcomeKpiRepository
 * 
 * <p>
 * テスト対象：
 * </p>
 * <ul>
 * <li>findByTheme メソッド</li>
 * </ul>
 */
@DataJpaTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@ActiveProfiles("test")
public class OutcomeKpiRepositoryTest {

    @Autowired
    private TechDomainRepository techDomainRepository;
    @Autowired
    private MajorThemeCategoryRepository majorThemeCategoryRepository;
    @Autowired
    private ThemeDivisionRepository themeDivisionRepository;
    @Autowired
    private SegmentRepository segmentRepository;
    @Autowired
    private PolicyRepository policyRepository;
    @Autowired
    private LifeCycleRepository lifeCycleRepository;
    @Autowired
    private DitcMemberRepository ditcMemberRepository;
    @Autowired
    private KpiDefinitionRepository kpiDefinitionRepository;
    @Autowired
    private ThemeRepository themeRepository;
    @Autowired
    private LeadingKpiRepository leadingKpiRepository;
    @Autowired
    private OutcomeKpiRepository outcomeKpiRepository;
    @Autowired
    private MiddleKpiRepository middleKpiRepository;
    @Autowired
    private KpiTargetRepository kpiTargetRepository;

    @BeforeEach
    void setupFromFactory() throws Exception {
        EntityTestDataFactory.initAttributeRepositories(
                techDomainRepository,
                majorThemeCategoryRepository,
                themeDivisionRepository,
                ditcMemberRepository,
                segmentRepository,
                policyRepository,
                lifeCycleRepository,
                kpiDefinitionRepository);
        EntityTestDataFactory.initThemeRepositoryWithNormalData(
                themeRepository);
        EntityTestDataFactory.initOutcomeKpiRepositoryWithNormalData(
                outcomeKpiRepository, themeRepository);
        EntityTestDataFactory.initMiddleKpiRepositoryWithNormalData(
                middleKpiRepository, outcomeKpiRepository);
        EntityTestDataFactory.initLeadingKpiRepositoryWithNormalData(
                leadingKpiRepository, themeRepository);
        EntityTestDataFactory.initKpiTargetRepositoryWithNormalData(
                kpiTargetRepository, middleKpiRepository);
    }

    /**
     * メソッド正常確認テスト
     * インメモリにデータをセットし、それをメソッドで引き出す。
     * リポジトリを呼び出して、引数に渡した値が取得されているか確認する。
     * ○ 正常系 A:機能
     */
    @Test
    void testFindByTheme() {
        List<Theme> allThemes = themeRepository.findAll();

        for (Theme theme : allThemes) {
            Integer themeId = theme.getId();
            List<OutcomeKpi> result = outcomeKpiRepository.findByTheme(themeId);

            assertNotNull(result, "結果がnullでないこと");

            for (OutcomeKpi kpi : result) {
                assertNotNull(kpi.getTheme(), "テーマが設定されていること");
                assertEquals(themeId, kpi.getTheme().getId(), "テーマIDが一致すること");
                assertNotNull(kpi.getKpiDefinition(), "KPI定義が設定されていること");
            }
        }
    }

    /**
     * 境界値・異常系テスト
     */
    @Test
    void testBoundaryAndExceptionCases() {
        // 存在しないID
        assertTrue(outcomeKpiRepository.findByTheme(99999).isEmpty());

        // Null値
        assertTrue(outcomeKpiRepository.findByTheme(null).isEmpty());
    }
}
