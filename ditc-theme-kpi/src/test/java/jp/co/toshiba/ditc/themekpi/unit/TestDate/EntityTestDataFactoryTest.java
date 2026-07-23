package jp.co.toshiba.ditc.themekpi.unit.TestDate;

import static jp.co.toshiba.ditc.themekpi.util.EntityComparator.compareAttribute;
import static jp.co.toshiba.ditc.themekpi.util.EntityComparator.compareTheme;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import jp.co.toshiba.ditc.themekpi.entity.DitcMember;
import jp.co.toshiba.ditc.themekpi.entity.KpiDefinition;
import jp.co.toshiba.ditc.themekpi.entity.LifeCycle;
import jp.co.toshiba.ditc.themekpi.entity.MajorThemeCategory;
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
 * EntityTestDataFactoryのテストクラス。
 * 
 * <p>CSVベースのテストデータ管理が正しく動作することを検証する。</p>
 */
@DataJpaTest
@Transactional
@ActiveProfiles("test")
class EntityTestDataFactoryTest {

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
    @Autowired
    private MiddleKpiRepository middleKpiRepository;
    @Autowired
    private LeadingKpiRepository leadingKpiRepository;
    @Autowired
    private KpiTargetRepository kpiTargetRepository;

    @Test
    void testCreateTechDomain() {
        try {
            List<TechDomain> techDomains = EntityTestDataFactory.createTechDomainTestData();
            assertEquals(3, techDomains.size());
            assertEquals(0, techDomains.get(0).getId());
            assertEquals("AI・機械学習", techDomains.get(0).getName());
            assertEquals(1, techDomains.get(1).getId());
            assertEquals(2021, techDomains.get(1).getStartYear());
            assertEquals(2, techDomains.get(2).getId());
            assertEquals(2028, techDomains.get(2).getEndYear());
        } catch (IOException e) {
            fail("IOExceptionが発生しました: " + e.getMessage());
        }
    }

    @Test
    void testCreateMajorThemeCategory() {
        try {
            List<MajorThemeCategory> categories = EntityTestDataFactory.createMajorThemeCategoryTestData();
            assertEquals(3, categories.size());
            assertEquals(0, categories.get(0).getId());
            assertEquals("サステナビリティ", categories.get(0).getName());
            assertEquals(1, categories.get(1).getId());
            assertEquals(2021, categories.get(1).getStartYear());
            assertEquals(2, categories.get(2).getId());
            assertEquals(2028, categories.get(2).getEndYear());
        } catch (IOException e) {
            fail("IOExceptionが発生しました: " + e.getMessage());
        }
    }

    @Test
    void testCreateThemeDivision() {
        try {
            List<ThemeDivision> divisions = EntityTestDataFactory.createThemeDivisionTestData();
            assertEquals(3, divisions.size());
            assertEquals("システム事業部", divisions.get(0).getName());
            assertEquals(2022, divisions.get(0).getStartYear());
            assertEquals(2028, divisions.get(0).getEndYear());
            assertEquals("研究開発本部", divisions.get(1).getName());
            assertEquals(2021, divisions.get(1).getStartYear());
            assertEquals(null, divisions.get(1).getEndYear());
            assertEquals("AI・IoT事業部", divisions.get(2).getName());
            assertEquals(2026, divisions.get(2).getStartYear());
            assertEquals(2028, divisions.get(2).getEndYear());
        } catch (IOException e) {
            fail("IOExceptionが発生しました: " + e.getMessage());
        }
    }

    @Test
    void testCreateDitcMember() {
        try {
            List<DitcMember> members = EntityTestDataFactory.createDitcMemberTestData();
            assertEquals(3, members.size());
            assertEquals(0, members.get(0).getId());
            assertEquals("田中太郎", members.get(0).getName());
            assertEquals(1, members.get(1).getId());
            assertEquals("佐藤花子", members.get(1).getName());
            assertEquals(2, members.get(2).getId());
            assertEquals("山田次郎", members.get(2).getName());
        } catch (IOException e) {
            fail("IOExceptionが発生しました: " + e.getMessage());
        }
    }

    @Test
    void testCreateSegment() {
        try {
            List<Segment> segments = EntityTestDataFactory.createSegmentTestData();
            assertEquals(3, segments.size());
            assertEquals("ビル・施設", segments.get(0).getName());
            assertEquals(2022, segments.get(0).getStartYear());
            assertEquals(2028, segments.get(0).getEndYear());
            assertEquals("デジタルソリューション", segments.get(1).getName());
            assertEquals(2021, segments.get(1).getStartYear());
            assertEquals(null, segments.get(1).getEndYear());
            assertEquals("リテール・印刷", segments.get(2).getName());
            assertEquals(2026, segments.get(2).getStartYear());
            assertEquals(2028, segments.get(2).getEndYear());
        } catch (IOException e) {
            fail("IOExceptionが発生しました: " + e.getMessage());
        }
    }

    @Test
    void testCreatePolicy() {
        try {
            List<Policy> policies = EntityTestDataFactory.createPolicyTestData();
            assertEquals(3, policies.size());
            assertEquals("グリーントランスフォ－メーション", policies.get(0).getName());
            assertEquals(2022, policies.get(0).getStartYear());
            assertEquals(2028, policies.get(0).getEndYear());
            assertEquals("人への投資の抜本強化", policies.get(1).getName());
            assertEquals(2021, policies.get(1).getStartYear());
            assertEquals(null, policies.get(1).getEndYear());
            assertEquals("Society5.0の実現", policies.get(2).getName());
            assertEquals(2026, policies.get(2).getStartYear());
            assertEquals(2028, policies.get(2).getEndYear());
        } catch (IOException e) {
            fail("IOExceptionが発生しました: " + e.getMessage());
        }
    }

    @Test
    void testCreateLifeCycle() {
        try {
            List<LifeCycle> lifeCycles = EntityTestDataFactory.createLifeCycleTestData();
            assertEquals(3, lifeCycles.size());
            assertEquals("研究", lifeCycles.get(0).getName());
            assertEquals(2022, lifeCycles.get(0).getStartYear());
            assertEquals(2028, lifeCycles.get(0).getEndYear());
            assertEquals("開発", lifeCycles.get(1).getName());
            assertEquals(2021, lifeCycles.get(1).getStartYear());
            assertEquals(null, lifeCycles.get(1).getEndYear());
            assertEquals("運用", lifeCycles.get(2).getName());
            assertEquals(2026, lifeCycles.get(2).getStartYear());
            assertEquals(2028, lifeCycles.get(2).getEndYear());
        } catch (IOException e) {
            fail("IOExceptionが発生しました: " + e.getMessage());
        }
    }

    @Test
    void testCreateKpiDefinition() {
        try {
            List<KpiDefinition> definitions = EntityTestDataFactory.createKpiDefinitionTestData();
            assertEquals(3, definitions.size());
            assertEquals("売上高", definitions.get(0).getName());
            assertEquals(2022, definitions.get(0).getStartYear());
            assertEquals(2028, definitions.get(0).getEndYear());
            assertEquals("利益率", definitions.get(1).getName());
            assertEquals(2021, definitions.get(1).getStartYear());
            assertEquals(null, definitions.get(1).getEndYear());
            assertEquals("品質指標", definitions.get(2).getName());
            assertEquals(2026, definitions.get(2).getStartYear());
            assertEquals(2028, definitions.get(2).getEndYear());
        } catch (IOException e) {
            fail("IOExceptionが発生しました: " + e.getMessage());
        }
    }

    @Test
    void testCreateTheme() {
        List<Theme> themes;
        List<TechDomain> techDomains;
        List<MajorThemeCategory> majorThemeCategories;
        List<ThemeDivision> themeDivisions;
        List<Segment> segments;
        List<Policy> policies;
        List<LifeCycle> lifeCycles;
        List<DitcMember> ditcMembers;
        try {
            themes = EntityTestDataFactory.createThemeTestData();
            techDomains = EntityTestDataFactory.createTechDomainTestData();
            majorThemeCategories = EntityTestDataFactory.createMajorThemeCategoryTestData();
            themeDivisions = EntityTestDataFactory.createThemeDivisionTestData();
            segments = EntityTestDataFactory.createSegmentTestData();
            policies = EntityTestDataFactory.createPolicyTestData();
            lifeCycles = EntityTestDataFactory.createLifeCycleTestData();
            ditcMembers = EntityTestDataFactory.createDitcMemberTestData();
        } catch (IOException e) {
            fail("IOExceptionが発生しました: " + e.getMessage());
            return;
        }
        assertEquals(themes.size(), 5);
        // Check Attributes
        Stream.of(0, 2, 3).forEach(i -> {
            // id = 0, 2, 3
            Theme theme = themes.get(i);
            int attrId = i > 0 ? i - 1 : i;
            assert(compareAttribute(theme.getTechDomain(), techDomains.get(attrId)));
            assert(compareAttribute(theme.getMajorThemeCategory(), majorThemeCategories.get(attrId)));
            assert(compareAttribute(theme.getThemeDivision(), themeDivisions.get(attrId)));
            assert(compareAttribute(theme.getSegment(), segments.get(attrId)));
            assert(compareAttribute(theme.getPolicy(), policies.get(attrId)));
            assert(compareAttribute(theme.getLifeCycle(), lifeCycles.get(attrId)));
            assertEquals(theme.getDitcMember().getName(), ditcMembers.get(attrId).getName());
        });
        // id = 1, 4
        Theme theme2 = themes.get(1);
        assertNull(theme2.getTechDomain());
        assertNull(theme2.getMajorThemeCategory());
        assertNull(theme2.getThemeDivision());
        assertNull(theme2.getSegment());
        assertNull(theme2.getPolicy());
        assertNull(theme2.getLifeCycle());
        assertNull(theme2.getDitcMember());
        Theme theme5 = themes.get(4);
        assertNull(theme5.getTechDomain());
        assertNull(theme5.getMajorThemeCategory());
        assertNull(theme5.getThemeDivision());
        assertNull(theme5.getSegment());
        assertNull(theme5.getPolicy());
        assertNull(theme5.getLifeCycle());
        assertNull(theme5.getDitcMember());

        // check year
        Stream.of(0, 1, 2, 4).forEach(i -> {
            assertEquals(themes.get(i).getFiscalYear(), 2025);
        });
        assertEquals(themes.get(3).getFiscalYear(), 2026);

        // check name
        Stream.of(0, 1, 2, 3).forEach(i -> {
            int nameLength = themes.get(i).getName().length();
            assert(nameLength >= 1 && nameLength <= 30);
        });
        assert(themes.get(4).getName().length() > 30);

        Stream.of(0, 2, 3).forEach(i -> {
            int customIdlength = themes.get(i).getCustomId().length();
            int OverviewLength = themes.get(i).getOverview().length();
            int expectedOutcomeLength = themes.get(i).getExpectedOutcome().length();
            assert(customIdlength >= 1 && customIdlength <= 10);
            assert(OverviewLength >= 1 && OverviewLength <= 500);
            assert(expectedOutcomeLength >= 1 && expectedOutcomeLength <= 500);
        });
        assertNull(themes.get(1).getCustomId());
        assertNull(themes.get(1).getOverview());
        assertNull(themes.get(1).getExpectedOutcome());
        assert(themes.get(4).getCustomId().length() > 10);
        assert(themes.get(4).getOverview().length() > 500);
        assert(themes.get(4).getExpectedOutcome().length() > 500);
    }

    @Test
    void testCreateOutcomeKpi() {
        List<KpiDefinition> kpiDefinitions;
        List<Theme> themes;
        List<OutcomeKpi> outcomeKpis;
        try {
            kpiDefinitions = EntityTestDataFactory.createKpiDefinitionTestData();
            themes = EntityTestDataFactory.createThemeTestData();
            outcomeKpis = EntityTestDataFactory.createOutcomeKpiTestData();
        } catch (IOException e) {
            fail("IOExceptionが発生しました: " + e.getMessage());
            return;
        }
        IntStream.range(0, 5).forEach(i -> {
                    OutcomeKpi kpi = outcomeKpis.get(i);
                    assertEquals(i, kpi.getId());
                    assert(compareTheme(kpi.getTheme(), themes.get(i)));
        });
        assert(compareAttribute(outcomeKpis.get(0).getKpiDefinition(), kpiDefinitions.get(0)));
        assert(compareAttribute(outcomeKpis.get(1).getKpiDefinition(), kpiDefinitions.get(1)));
        assert(compareAttribute(outcomeKpis.get(2).getKpiDefinition(), kpiDefinitions.get(0)));
        assert(compareAttribute(outcomeKpis.get(3).getKpiDefinition(), kpiDefinitions.get(2)));
        assert(compareAttribute(outcomeKpis.get(4).getKpiDefinition(), kpiDefinitions.get(1)));
    }

    @Test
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
}