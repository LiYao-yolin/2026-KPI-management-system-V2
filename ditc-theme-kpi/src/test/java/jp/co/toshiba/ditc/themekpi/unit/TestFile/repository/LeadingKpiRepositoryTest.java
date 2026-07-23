package jp.co.toshiba.ditc.themekpi.unit.TestFile.repository;

import static org.junit.jupiter.api.Assertions.*;

import jp.co.toshiba.ditc.themekpi.entity.LeadingKpi;
import jp.co.toshiba.ditc.themekpi.entity.Theme;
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

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.annotation.DirtiesContext;
// import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;
import jp.co.toshiba.ditc.themekpi.unit.TestDate.EntityTestDataFactory;

import java.util.*;

/**
 * LeadingKpiRepository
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
public class LeadingKpiRepositoryTest {

        // @Autowired
        // private TestEntityManager entityManager;

        // private Map<Integer, Theme> themes = new HashMap<>();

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
         * findByTheme メソッド正常確認テスト
         */
        @Test
        void testFindByTheme() {
                Theme theme = themeRepository.findAll().stream().findFirst().orElse(null);
                assertNotNull(theme, "少なくとも1件のテーマが存在すること");
                Integer themeId = theme.getId();

                List<LeadingKpi> result = leadingKpiRepository.findByTheme(themeId);

                assertNotNull(result, "結果がnullでないこと");
                assertTrue(result.size() >= 1, "テーマに関連する先行指標が取得できること");
        }

        /**
         * findByTheme メソッド単一結果テスト
         */
        @Test
        void testFindByTheme_SingleResult() {
                Theme theme = themeRepository.findById(1).orElse(null);
                assertNotNull(theme, "テーマ1が存在すること");
                Integer themeId = theme.getId();

                List<LeadingKpi> result = leadingKpiRepository.findByTheme(themeId);

                System.out.println("テーマ1 result size: " + result.size());
                for (LeadingKpi kpi : result) {
                        System.out.println("定義: " + kpi.getDefinition() + ", 単位: " + kpi.getUnit());
                }

                assertNotNull(result, "結果がnullでないこと");
                assertEquals(1, result.size(), "テーマ1に関連する先行指標が1件取得できること");

        }

        /**
         * 境界値・異常系テスト
         */
        @Test
        void testBoundaryAndExceptionCases() {
                // 存在しないID
                assertTrue(leadingKpiRepository.findByTheme(99999).isEmpty());

                // Null値
                assertTrue(leadingKpiRepository.findByTheme(null).isEmpty());
        }

}