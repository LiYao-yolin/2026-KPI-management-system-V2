package jp.co.toshiba.ditc.themekpi.unit.TestFile.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import jp.co.toshiba.ditc.themekpi.entity.KpiTarget;
import jp.co.toshiba.ditc.themekpi.repository.DitcMemberRepository;
import jp.co.toshiba.ditc.themekpi.repository.KpiDefinitionRepository;
import jp.co.toshiba.ditc.themekpi.repository.KpiTargetRepository;
import jp.co.toshiba.ditc.themekpi.repository.LifeCycleRepository;
import jp.co.toshiba.ditc.themekpi.repository.MajorThemeCategoryRepository;
import jp.co.toshiba.ditc.themekpi.repository.MiddleKpiRepository;
import jp.co.toshiba.ditc.themekpi.repository.OutcomeKpiRepository;
import jp.co.toshiba.ditc.themekpi.repository.PolicyRepository;
import jp.co.toshiba.ditc.themekpi.repository.SegmentRepository;
import jp.co.toshiba.ditc.themekpi.repository.TechDomainRepository;
import jp.co.toshiba.ditc.themekpi.repository.ThemeDivisionRepository;
import jp.co.toshiba.ditc.themekpi.repository.ThemeRepository;
import jp.co.toshiba.ditc.themekpi.unit.TestDate.EntityTestDataFactory;


@DataJpaTest
@ActiveProfiles("test")
@Transactional
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class KpiTargetRepositoryTest {
   
	@Autowired
	private KpiTargetRepository kpiTargetRepository;

	@Autowired
	private MiddleKpiRepository middleKpiRepository;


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
    private OutcomeKpiRepository outcomeKpiRepository;

    @BeforeEach
	void testRepository() throws Exception {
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
        EntityTestDataFactory.initKpiTargetRepositoryWithNormalData(kpiTargetRepository, middleKpiRepository);
    }

	@Test
	void testFindByMiddleKpiId() {
		// 例: middleKpiId=1のデータを取得
		Integer middleKpiId = 1;
		List<KpiTarget> result = kpiTargetRepository.findByMiddleKpiId(middleKpiId);
		assertNotNull(result);
		assertFalse(result.isEmpty(), "middleKpiId=1のKpiTargetが取得できること");
		for (KpiTarget k : result) {
			assertNotNull(k.getMiddleKpi());
			assertEquals(middleKpiId, k.getMiddleKpi().getId());
		}
	}
	 @Test
    void testDeleteByMiddleKpiId() {
        Integer middleKpiId = 1;
        // 事前にデータが存在することを確認
        List<KpiTarget> beforeDelete = kpiTargetRepository.findByMiddleKpiId(middleKpiId);
        assertFalse(beforeDelete.isEmpty(), "削除前にmiddleKpiId=1のデータが存在すること");

        // データ削除
        kpiTargetRepository.deleteByMiddleKpiId(middleKpiId);

        // 削除後にデータが存在しないことを確認
        List<KpiTarget> afterDelete = kpiTargetRepository.findByMiddleKpiId(middleKpiId);
        assertTrue(afterDelete.isEmpty(), "削除後にmiddleKpiId=1のデータが存在しないこと");
    }
}
