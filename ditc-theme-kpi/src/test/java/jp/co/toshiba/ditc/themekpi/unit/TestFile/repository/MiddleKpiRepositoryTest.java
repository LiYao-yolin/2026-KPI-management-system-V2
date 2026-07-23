package jp.co.toshiba.ditc.themekpi.unit.TestFile.repository;

import static org.junit.jupiter.api.Assertions.*;

import jp.co.toshiba.ditc.themekpi.entity.MiddleKpi;
import jp.co.toshiba.ditc.themekpi.entity.Theme;
import jp.co.toshiba.ditc.themekpi.entity.OutcomeKpi;
import jp.co.toshiba.ditc.themekpi.repository.MiddleKpiRepository;
import jp.co.toshiba.ditc.themekpi.repository.TechDomainRepository;
import jp.co.toshiba.ditc.themekpi.repository.MajorThemeCategoryRepository;
import jp.co.toshiba.ditc.themekpi.repository.ThemeDivisionRepository;
import jp.co.toshiba.ditc.themekpi.repository.SegmentRepository;
import jp.co.toshiba.ditc.themekpi.repository.PolicyRepository;
import jp.co.toshiba.ditc.themekpi.repository.LifeCycleRepository;
import jp.co.toshiba.ditc.themekpi.repository.DitcMemberRepository;
import jp.co.toshiba.ditc.themekpi.repository.KpiDefinitionRepository;
import jp.co.toshiba.ditc.themekpi.repository.ThemeRepository;
import jp.co.toshiba.ditc.themekpi.repository.LeadingKpiRepository;
import jp.co.toshiba.ditc.themekpi.repository.OutcomeKpiRepository;
import jp.co.toshiba.ditc.themekpi.repository.KpiTargetRepository;
import jp.co.toshiba.ditc.themekpi.unit.TestDate.EntityTestDataFactory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;

import java.util.*;

/**
 * MiddleKpiRepository のテストクラス
 * 
 * <p>
 * テスト対象：
 * </p>
 * <ul>
 * <li>findByTheme メソッド</li>
 * <li>findByOutcomeKpi メソッド</li>
 * </ul>
 */
@DataJpaTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@ActiveProfiles("test")
public class MiddleKpiRepositoryTest {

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
        EntityTestDataFactory.initThemeRepositoryWithNormalData(themeRepository);
        EntityTestDataFactory.initOutcomeKpiRepositoryWithNormalData(outcomeKpiRepository, themeRepository);
        EntityTestDataFactory.initMiddleKpiRepositoryWithNormalData(middleKpiRepository, outcomeKpiRepository);
        EntityTestDataFactory.initLeadingKpiRepositoryWithNormalData(leadingKpiRepository, themeRepository);
        EntityTestDataFactory.initKpiTargetRepositoryWithNormalData(kpiTargetRepository, middleKpiRepository);
    }

    /**
     * findByTheme メソッド正常確認テスト
     */
    @Test
    void testFindByTheme() {
        Theme theme = themeRepository.findAll().stream().findFirst().orElse(null);
        assertNotNull(theme, "少なくとも1件のテーマが存在すること");
        Integer themeId = theme.getId();

        List<MiddleKpi> result = middleKpiRepository.findByTheme(themeId);

        assertNotNull(result, "結果がnullでないこと");
        assertTrue(result.size() >= 1, "テーマに関連する中間指標が取得できること");
    }

    /**
     * findByOutcomeKpi メソッド正常確認テスト
     */
    @Test
    void testFindByOutcomeKpi() {
        OutcomeKpi outcome = outcomeKpiRepository.findAll().stream().findFirst().orElse(null);
        assertNotNull(outcome, "少なくとも1件の結果指標が存在すること");
        Integer outcomeKpiId = outcome.getId();

        List<MiddleKpi> result = middleKpiRepository.findByOutcomeKpi(outcomeKpiId);

        assertNotNull(result, "結果がnullでないこと");
        assertTrue(result.size() >= 1, "結果指標に関連する中間指標が取得できること");
    }

    /**
     * 境界値・異常系テスト
     */
    @Test
    void testBoundaryAndExceptionCases() {
        // 存在しないID
        assertTrue(middleKpiRepository.findByTheme(99999).isEmpty());
        assertTrue(middleKpiRepository.findByOutcomeKpi(99999).isEmpty());

        // Null値
        assertTrue(middleKpiRepository.findByTheme(null).isEmpty());
        assertTrue(middleKpiRepository.findByOutcomeKpi(null).isEmpty());
    }

}