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

import jp.co.toshiba.ditc.themekpi.entity.DitcMember;
import jp.co.toshiba.ditc.themekpi.entity.LifeCycle;
import jp.co.toshiba.ditc.themekpi.entity.MajorThemeCategory;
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
import jp.co.toshiba.ditc.themekpi.unit.TestDate.EntityTestDataFactory;

@ActiveProfiles("test")
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@DataJpaTest
class ThemeRepositoryTest {
    @Autowired
    private ThemeRepository themeRepository;
    @Autowired
    private MajorThemeCategoryRepository majorThemeCategoryRepository;
    @Autowired
    private SegmentRepository segmentRepository;
    @Autowired
    private TechDomainRepository techDomainRepository;
    @Autowired
    private LifeCycleRepository lifeCycleRepository;
    @Autowired
    private PolicyRepository policyRepository;
    @Autowired
    private ThemeDivisionRepository themeDivisionRepository;
    @Autowired
    private DitcMemberRepository ditcMemberRepository;
    @Autowired
    private KpiDefinitionRepository kpiDefinitionRepository;
    @Autowired
    private OutcomeKpiRepository outcomeKpiRepository;
    @Autowired
    private MiddleKpiRepository middleKpiRepository;
    @Autowired
    private LeadingKpiRepository leadingKpiRepository;
    @Autowired
    private KpiTargetRepository kpiTargetRepository;

    private MajorThemeCategory majorTheme;
    private Segment segment;
    private TechDomain techDomain;
    private LifeCycle lifeCycle;
    private Policy policy;
    private ThemeDivision themeDivision;
    private DitcMember ditcMember;

    @BeforeEach
    void insertTestData() throws Exception {
        EntityTestDataFactory.initAttributeRepositories(techDomainRepository, majorThemeCategoryRepository, themeDivisionRepository, ditcMemberRepository,
                segmentRepository, policyRepository, lifeCycleRepository, kpiDefinitionRepository);
        EntityTestDataFactory.initThemeRepositoryWithNormalData(themeRepository);
        EntityTestDataFactory.initOutcomeKpiRepositoryWithNormalData(
            outcomeKpiRepository, themeRepository);
        EntityTestDataFactory.initMiddleKpiRepositoryWithNormalData(
            middleKpiRepository, outcomeKpiRepository);
        EntityTestDataFactory.initLeadingKpiRepositoryWithNormalData(
            leadingKpiRepository, themeRepository);
        EntityTestDataFactory.initKpiTargetRepositoryWithNormalData(
            kpiTargetRepository, middleKpiRepository);

        majorTheme = majorThemeCategoryRepository.findAll().get(0);
        segment = segmentRepository.findAll().get(0);
        techDomain = techDomainRepository.findAll().get(0);
        lifeCycle = lifeCycleRepository.findAll().get(0);
        policy = policyRepository.findAll().get(0);
        themeDivision = themeDivisionRepository.findAll().get(0);
        ditcMember = ditcMemberRepository.findAll().get(0);
    }

    @Test
    void testFindByFiscalYear() {
        List<Theme> result = themeRepository.findByFiscalYear(2025);
        assertEquals(3, result.size());
        assertTrue(result.stream().anyMatch(t -> "AIスマートファクトリー実現".equals(t.getName())));
        assertTrue(result.stream().anyMatch(t -> "持続可能エネルギーマネジメント".equals(t.getName())));
        assertTrue(result.stream().anyMatch(t -> "次世代クラウドインフラストラクチャー".equals(t.getName())));
    }

    @Test
    void testFindByFiscalYearNull() {
        List<Theme> result = themeRepository.findByFiscalYear(null);
        assertTrue(result.isEmpty());
    }

    @Test
    void testFindByFiscalYearExtreme() {
        List<Theme> resultLow = themeRepository.findByFiscalYear(-9999);
        assertTrue(resultLow.isEmpty());
        List<Theme> resultHigh = themeRepository.findByFiscalYear(9999);
        assertTrue(resultHigh.isEmpty());
    }

    @Test
    void testFilterByName() {
        List<Theme> all = themeRepository.findAll();
        List<Theme> result = all.stream().filter(t -> "次世代クラウドインフラストラクチャー".equals(t.getName())).toList();
        assertEquals(1, result.size());
        assertEquals("次世代クラウドインフラストラクチャー", result.get(0).getName());
    }

    @Test
    void testFilterByMajorThemeCategory() {
        MajorThemeCategory majorTheme = majorThemeCategoryRepository.findAll().get(0);

        List<Theme> all = themeRepository.findAll();
        List<Theme> result = all.stream()
            .filter(t -> t.getMajorThemeCategory() != null
                    && t.getMajorThemeCategory().getId().equals(majorTheme.getId())
                    && t.getMajorThemeCategory().getName().equals(majorTheme.getName()))
            .toList();

        assertFalse(result.isEmpty());
        result.forEach(t -> {
            assertNotNull(t.getMajorThemeCategory());
            assertEquals(majorTheme.getId(), t.getMajorThemeCategory().getId());
            assertEquals(majorTheme.getName(), t.getMajorThemeCategory().getName());
        });
    }

    @Test
    void testFilterBySegment() {
        Segment segment = segmentRepository.findAll().get(0);

        List<Theme> all = themeRepository.findAll();
        List<Theme> result = all.stream()
            .filter(t -> t.getSegment() != null
                    && t.getSegment().getId().equals(segment.getId())
                    && t.getSegment().getName().equals(segment.getName()))
            .toList();

        assertFalse(result.isEmpty());
        result.forEach(t -> {
            assertNotNull(t.getSegment());
            assertEquals(segment.getId(), t.getSegment().getId());
            assertEquals(segment.getName(), t.getSegment().getName());
        });
    }

    @Test
    void testFilterByTechDomain() {
        TechDomain techDomain = techDomainRepository.findAll().get(0);

        List<Theme> all = themeRepository.findAll();
        List<Theme> result = all.stream()
            .filter(t -> t.getTechDomain() != null
                    && t.getTechDomain().getId().equals(techDomain.getId())
                    && t.getTechDomain().getName().equals(techDomain.getName()))
            .toList();

        assertFalse(result.isEmpty());
        result.forEach(t -> {
            assertNotNull(t.getTechDomain());
            assertEquals(techDomain.getId(), t.getTechDomain().getId());
            assertEquals(techDomain.getName(), t.getTechDomain().getName());
        });
    }

    @Test
    void testFilterByLifeCycle() {
        LifeCycle lifeCycle = lifeCycleRepository.findAll().get(0);

        List<Theme> all = themeRepository.findAll();
        List<Theme> result = all.stream()
            .filter(t -> t.getLifeCycle() != null
                    && t.getLifeCycle().getId().equals(lifeCycle.getId())
                    && t.getLifeCycle().getName().equals(lifeCycle.getName()))
            .toList();

        assertFalse(result.isEmpty());
        result.forEach(t -> {
            assertNotNull(t.getLifeCycle());
            assertEquals(lifeCycle.getId(), t.getLifeCycle().getId());
            assertEquals(lifeCycle.getName(), t.getLifeCycle().getName());
        });
    }

    @Test
    void testFilterByPolicy() {
        Policy policy = policyRepository.findAll().get(0);

        List<Theme> all = themeRepository.findAll();
        List<Theme> result = all.stream()
            .filter(t -> t.getPolicy() != null
                    && t.getPolicy().getId().equals(policy.getId())
                    && t.getPolicy().getName().equals(policy.getName()))
            .toList();

        assertFalse(result.isEmpty());
        result.forEach(t -> {
            assertNotNull(t.getPolicy());
            assertEquals(policy.getId(), t.getPolicy().getId());
            assertEquals(policy.getName(), t.getPolicy().getName());
        });
    }

    @Test
    void testInsertAndDelete() {
        Theme theme = new Theme("CUSTZ", techDomain, majorTheme, "テーマZ", themeDivision, ditcMember, segment, policy, lifeCycle, "概要Z", "成果Z", 2025);
        Theme saved = themeRepository.save(theme);
        assertNotNull(saved.getId());
        Theme found = themeRepository.findById(saved.getId()).orElse(null);
        assertNotNull(found);
        assertEquals("テーマZ", found.getName());
        themeRepository.delete(found);
        assertFalse(themeRepository.findById(saved.getId()).isPresent());
    }

    @Test
    void testSaveNullsAndCombinations() {
        Theme t1 = new Theme("CUSTX", null, null, "テーマX", null, null, null, null, null, null, null, 2020);
        Theme t2 = new Theme(null, techDomain, majorTheme, "テーマY", null, null, null, null, null, null, null, 2022);
        Theme t3 = new Theme("CUSTY", null, null, "テーマZ", null, null, segment, null, null, null, null, 2022);
        themeRepository.save(t1);
        themeRepository.save(t2);
        themeRepository.save(t3);
        List<Theme> all = themeRepository.findAll();
        assertTrue(all.stream().anyMatch(t -> "テーマX".equals(t.getName())));
        assertTrue(all.stream().anyMatch(t -> "テーマY".equals(t.getName())));
        assertTrue(all.stream().anyMatch(t -> "テーマZ".equals(t.getName())));
    }

    @Test
    void testExistsById() {
        Theme theme = themeRepository.findAll().get(0);
        assertTrue(themeRepository.existsById(theme.getId()));
        assertFalse(themeRepository.existsById(-1)); // unlikely to exist
    }

    @Test
    void testGetThemeInfoDtoById() {
        Theme theme = themeRepository.findAll().get(0);
        var dtoOpt = themeRepository.getThemeInfoDtoById(theme.getId());
        assertTrue(dtoOpt.isPresent());
        var dto = dtoOpt.get();
        assertEquals(theme.getCustomId(), dto.getThemeCustomId());
        assertEquals(theme.getName(), dto.getThemeName());
        assertEquals(theme.getFiscalYear(), dto.getFiscalYear());
        // domain and division names may be null if not set, so just check type
        // (no direct getTechDomainName()/getThemeDivisionName(), use getTechDomain()/getThemeDivision())
        // Not found case
        assertTrue(themeRepository.getThemeInfoDtoById(-1).isEmpty());
    }

    @Test
    void testGetThemeFiscalYearById() {
        Theme theme = themeRepository.findAll().get(0);
        Integer fiscalYear = themeRepository.getThemeFiscalYearById(theme.getId());
        assertEquals(theme.getFiscalYear(), fiscalYear);
        // Not found case
        Integer notFound = themeRepository.getThemeFiscalYearById(-1);
        org.junit.jupiter.api.Assertions.assertNull(notFound);
    }
}
