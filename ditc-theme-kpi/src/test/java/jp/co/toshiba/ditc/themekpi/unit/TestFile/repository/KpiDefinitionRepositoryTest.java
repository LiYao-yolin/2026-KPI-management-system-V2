
package jp.co.toshiba.ditc.themekpi.unit.TestFile.repository;

import jp.co.toshiba.ditc.themekpi.entity.KpiDefinition;
import jp.co.toshiba.ditc.themekpi.repository.DitcMemberRepository;
import jp.co.toshiba.ditc.themekpi.repository.KpiDefinitionRepository;
import jp.co.toshiba.ditc.themekpi.repository.KpiTargetRepository;
import jp.co.toshiba.ditc.themekpi.repository.LeadingKpiRepository;
import jp.co.toshiba.ditc.themekpi.repository.LifeCycleRepository;
import jp.co.toshiba.ditc.themekpi.repository.MajorThemeCategoryRepository;
import jp.co.toshiba.ditc.themekpi.repository.MiddleKpiRepository;
import jp.co.toshiba.ditc.themekpi.repository.PolicyRepository;
import jp.co.toshiba.ditc.themekpi.repository.SegmentRepository;
import jp.co.toshiba.ditc.themekpi.repository.TechDomainRepository;
import jp.co.toshiba.ditc.themekpi.repository.ThemeDivisionRepository;
import jp.co.toshiba.ditc.themekpi.repository.ThemeRepository;
import jp.co.toshiba.ditc.themekpi.unit.TestDate.EntityTestDataFactory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@Transactional
@ActiveProfiles("test")
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class KpiDefinitionRepositoryTest {


	@Autowired
	private KpiTargetRepository kpiTargetRepository;

	@Autowired
	private MiddleKpiRepository middleKpiRepository;

	@Autowired
	private jp.co.toshiba.ditc.themekpi.repository.OutcomeKpiRepository outcomeKpiRepository;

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


	@Test
	void test_FindByName() throws Exception {
		List<KpiDefinition> result = kpiDefinitionRepository.findByName("売上高");
		assertEquals(1, result.size());
		assertEquals("売上高", result.get(0).getName());
	}


	@Test
	void test_FindByStartYear() throws Exception {
		// 依存するテーブルもクリア
		kpiTargetRepository.deleteAll();
		middleKpiRepository.deleteAll();
		outcomeKpiRepository.deleteAll();
		kpiDefinitionRepository.deleteAll();

		List<KpiDefinition> testData = EntityTestDataFactory.createKpiDefinitionTestData();
		for (KpiDefinition k : testData) {
			k.setId(null);
			k.setStartYear(2025); 
			kpiDefinitionRepository.save(k);
		}
		List<KpiDefinition> result = kpiDefinitionRepository.findByStartYear(2025);
		assertEquals(testData.size(), result.size());
	}


	@Test
	void test_FindByYearRange() throws Exception {
		outcomeKpiRepository.deleteAll();
		kpiDefinitionRepository.deleteAll();
		List<KpiDefinition> testData = EntityTestDataFactory.createKpiDefinitionTestData();
		for (KpiDefinition k : testData) {
			k.setId(null);
			k.setStartYear(2020);
			k.setEndYear(2030);
			kpiDefinitionRepository.save(k);
		}
		List<KpiDefinition> result = kpiDefinitionRepository.findByYearRange(2025);
		assertEquals(testData.size(), result.size());
	}

	@Test
	void test_IsValidForYear() throws Exception {
		outcomeKpiRepository.deleteAll();
		kpiDefinitionRepository.deleteAll();
		List<KpiDefinition> testData = EntityTestDataFactory.createKpiDefinitionTestData();
		// 1件目: 2020-2030, 2件目: 2025-2028, 3件目: 2022-2025
		int[] startYears = {2020, 2025, 2022};
		Integer[] endYears = {2030, 2028, 2025};
		for (int i = 0; i < testData.size(); i++) {
			KpiDefinition k = testData.get(i);
			k.setId(null);
			k.setStartYear(startYears[i % startYears.length]);
			k.setEndYear(endYears[i % endYears.length]);
			kpiDefinitionRepository.save(k);
		}
		List<KpiDefinition> saved = kpiDefinitionRepository.findAll();
		// 2025年: 1件目(2020-2030), 2件目(2025-2028), 3件目(2022-2025)が有効
		for (KpiDefinition k : saved) {
			boolean valid2025 = kpiDefinitionRepository.isValidForYear(k.getId(), 2025);
			assertTrue(valid2025, "ID=" + k.getId() + "は2025年に有効であるべき");
		}
		// 2031年: 1件目のみ無効
		for (KpiDefinition k : saved) {
			boolean valid2031 = kpiDefinitionRepository.isValidForYear(k.getId(), 2031);
			if (k.getEndYear() != null && k.getEndYear() < 2031) {
				assertFalse(valid2031, "ID=" + k.getId() + "は2031年に無効であるべき");
			} else {
				assertTrue(valid2031, "ID=" + k.getId() + "は2031年に有効であるべき");
			}
		}
	}
}
