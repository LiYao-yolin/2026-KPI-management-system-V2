package jp.co.toshiba.ditc.themekpi.unit.TestFile.service;

import static jp.co.toshiba.ditc.themekpi.util.EntityCloner.cloneTheme;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import jp.co.toshiba.ditc.themekpi.dto.ThemeDropdownAttributesDto;
import jp.co.toshiba.ditc.themekpi.entity.DitcMember;
import jp.co.toshiba.ditc.themekpi.entity.LifeCycle;
import jp.co.toshiba.ditc.themekpi.entity.MajorThemeCategory;
import jp.co.toshiba.ditc.themekpi.entity.Policy;
import jp.co.toshiba.ditc.themekpi.entity.Segment;
import jp.co.toshiba.ditc.themekpi.entity.TechDomain;
import jp.co.toshiba.ditc.themekpi.entity.Theme;
import jp.co.toshiba.ditc.themekpi.entity.ThemeDivision;
import jp.co.toshiba.ditc.themekpi.exception.ThemeNotFoundException;
import jp.co.toshiba.ditc.themekpi.exception.ThemeRegistrationException;
import jp.co.toshiba.ditc.themekpi.repository.DitcMemberRepository;
import jp.co.toshiba.ditc.themekpi.repository.LifeCycleRepository;
import jp.co.toshiba.ditc.themekpi.repository.MajorThemeCategoryRepository;
import jp.co.toshiba.ditc.themekpi.repository.PolicyRepository;
import jp.co.toshiba.ditc.themekpi.repository.SegmentRepository;
import jp.co.toshiba.ditc.themekpi.repository.TechDomainRepository;
import jp.co.toshiba.ditc.themekpi.repository.ThemeDivisionRepository;
import jp.co.toshiba.ditc.themekpi.repository.ThemeRepository;
import jp.co.toshiba.ditc.themekpi.service.ThemeService;
import jp.co.toshiba.ditc.themekpi.unit.TestDate.EntityTestDataFactory;
import jp.co.toshiba.ditc.themekpi.unit.TestDate.ErrorLowerData;
import jp.co.toshiba.ditc.themekpi.unit.TestDate.ErrorUpperData;
import jp.co.toshiba.ditc.themekpi.unit.TestDate.LimitLowerData;
import jp.co.toshiba.ditc.themekpi.unit.TestDate.LimitUpperData;
import jp.co.toshiba.ditc.themekpi.unit.TestDate.ThemeInfoDtoTestData;

@ExtendWith(MockitoExtension.class)
public class ThemeServiceTest {

    @InjectMocks
    private ThemeService themeService;

    // モック対象のリポジトリクラス
    @Mock
    private ThemeRepository themeRepository;

    @Mock
    private DitcMemberRepository ditcMemberRepository;

    @Mock
    private TechDomainRepository techDomainRepository;

    @Mock
    private MajorThemeCategoryRepository majorThemeCategoryRepository;

    @Mock
    private ThemeDivisionRepository themeDivisionRepository;

    @Mock
    private SegmentRepository segmentRepository;

    @Mock
    private LifeCycleRepository lifeCycleRepository;

    @Mock
    private PolicyRepository policyRepository;

    // テストデータ用の変数
    static private List<TechDomain> techDomains;
    static private List<MajorThemeCategory> majorThemeCategories;
    static private List<ThemeDivision> themeDivisions;
    static private List<Segment> segments;
    static private List<LifeCycle> lifeCycles;
    static private List<Policy> policies;
    static private List<DitcMember> ditcMembers;

    static private List<Theme> themes;

    static private final ThemeInfoDtoTestData themeInfoDtoTestData = new ThemeInfoDtoTestData();

    @BeforeAll
    static void setUpAll() throws Exception {
        techDomains = EntityTestDataFactory.createTechDomainTestData();
        majorThemeCategories = EntityTestDataFactory.createMajorThemeCategoryTestData();
        themeDivisions = EntityTestDataFactory.createThemeDivisionTestData();
        segments = EntityTestDataFactory.createSegmentTestData();
        lifeCycles = EntityTestDataFactory.createLifeCycleTestData();
        policies = EntityTestDataFactory.createPolicyTestData();
        ditcMembers = EntityTestDataFactory.createDitcMemberTestData();
        themes = EntityTestDataFactory.createThemeTestData();
    }

    @BeforeEach
    void setUp() {

    }

    /**
     * {@link ThemeService#registerTheme(Theme)} の正常系テスト
     */
    @Test
    public void testRegisterThemeSuccess() throws Exception {
        // テスト用のDitcMemberを設定
        var newTheme = EntityTestDataFactory.createThemeTestData().get(0);
        newTheme = cloneTheme(newTheme);
        newTheme.setId(null); // 新規登録のため

        // モックの設定
        String memberName = newTheme.getDitcMember().getName();
        when(ditcMemberRepository.findByName(memberName)).thenReturn(ditcMembers.stream().filter(m -> m.getName().equals(memberName)).toList());
        
        setUpValidateTheme();

        when(themeRepository.save(newTheme)).thenAnswer(invocation -> {
            Theme theme = EntityTestDataFactory.createThemeTestData().get(0);
            return theme;
        });

        // テスト実行
        String result = themeService.registerTheme(newTheme);
        
        // 検証
        assertEquals("/themeKpi/0", result);
        verify(themeRepository, times(1)).save(newTheme);
        verify(ditcMemberRepository, times(1)).findByName(memberName);
    }

    /**
     * {@link ThemeService#registerTheme(Theme)} の正常系テスト（新規メンバー登録）
     */
    @Test
    public void testRegisterThemeWithNewMemberSuccess() throws Exception {
        var newTheme = themes.get(0);
        newTheme = cloneTheme(newTheme);
        newTheme.setId(null); // 新規登録のため
        var newMember = new DitcMember();
        newMember.setName("東芝 太郎");
        newTheme.setDitcMember(newMember);

        String memberName = "東芝太郎"; // スペース除去後の名前
        when(ditcMemberRepository.findByName(memberName)).thenReturn(ditcMembers.stream().filter(m -> m.getName().equals(memberName)).toList());
        setUpValidateTheme();

        var savedMember = new DitcMember();
        savedMember.setId(ditcMembers.size());
        savedMember.setName(memberName);
        when(ditcMemberRepository.save(any(DitcMember.class))).thenReturn(savedMember);
        var savedTheme = cloneTheme(newTheme);
        savedTheme.setDitcMember(savedMember);
        savedTheme.setId(0);
        when(themeRepository.save(newTheme)).thenReturn(savedTheme);
        when(themeRepository.save(newTheme)).thenReturn(savedTheme);

        String result = themeService.registerTheme(newTheme);

        assertEquals("/themeKpi/0", result);
        verify(themeRepository, times(1)).save(newTheme);
        verify(ditcMemberRepository, times(1)).save(any(DitcMember.class));
    }

    /**
     * {@link ThemeService#registerTheme(Theme)} の正常系テスト（既存テーマ更新）
     */
    @Test
    public void testRegisterExistingThemeSuccess() throws Exception {
        var themeToUpdate = themes.get(0);
        themeToUpdate = cloneTheme(themeToUpdate);
        themeToUpdate.setName("更新後テーマ名");

        String memberName = themeToUpdate.getDitcMember().getName();
        when(ditcMemberRepository.findByName(memberName)).thenReturn(ditcMembers.stream().filter(m -> m.getName().equals(memberName)).toList());
        when(themeRepository.existsById(themeToUpdate.getId())).thenReturn(true);
        setUpValidateTheme();

        when(themeRepository.save(themeToUpdate)).thenReturn(themeToUpdate);

        String result = themeService.registerTheme(themeToUpdate);

        assertEquals("/themeKpi/" + themeToUpdate.getId(), result);
        verify(themeRepository, times(1)).save(themeToUpdate);
        verify(ditcMemberRepository, times(1)).findByName(memberName);
    }

    /**
     * {@link ThemeService#registerTheme(Theme)} の正常系テスト（任意項目がnull）
     * @throws Exception
     */
    @Test
    public void testRegisterThemeWithNullOptionalFields() throws Exception {
        var newTheme = new Theme();
        newTheme.setName("新規テーマ");
        newTheme.setFiscalYear(2028);
        newTheme.setId(null); // 新規登録のため
        newTheme.setTechDomain(null);
        newTheme.setMajorThemeCategory(null);
        newTheme.setThemeDivision(null);
        newTheme.setSegment(null);
        newTheme.setLifeCycle(null);
        newTheme.setPolicy(null);
        newTheme.setDitcMember(null);

        when(themeRepository.save(newTheme)).thenAnswer(invocation -> {
            Theme theme = EntityTestDataFactory.createThemeTestData().get(0);
            return theme;
        });

        String result = themeService.registerTheme(newTheme);

        assertEquals("/themeKpi/0", result);
        verify(themeRepository, times(1)).save(newTheme);
        verify(ditcMemberRepository, never()).findByName(any());
    }

    /**
     * {@link ThemeService#deleteTheme(Integer)} の正常系テスト
     */
    @Test
    public void testDeleteThemeSuccess() throws Exception {
        int themeIdToDelete = themes.get(0).getId();
        when(themeRepository.existsById(themeIdToDelete)).thenReturn(true);
        doNothing().when(themeRepository).deleteById(themeIdToDelete);

        themeService.deleteTheme(themeIdToDelete);

        verify(themeRepository, times(1)).existsById(themeIdToDelete);
        verify(themeRepository, times(1)).deleteById(themeIdToDelete);
    }

    /**
     * {@link ThemeService#getThemeDropdownAttributes(int)} の正常系テスト
     */
    @Test
    public void testGetThemeDropdownAttributesSuccess() throws Exception {
        int begin = 2020;
        int end = 2030;
        for (int year = begin; year <= end; year++) {
            testGetThemeDropdownAttributesInner(year);
        }
    }

    private void testGetThemeDropdownAttributesInner(int fiscalYear) throws Exception {
        when(techDomainRepository.findByYearRange(fiscalYear)).thenReturn(techDomains.stream().filter(td -> yearInAttributeYearRange(td, fiscalYear)).toList());
        when(majorThemeCategoryRepository.findByYearRange(fiscalYear)).thenReturn(majorThemeCategories.stream().filter(mtc -> yearInAttributeYearRange(mtc, fiscalYear)).toList());
        when(themeDivisionRepository.findByYearRange(fiscalYear)).thenReturn(themeDivisions.stream().filter(td -> yearInAttributeYearRange(td, fiscalYear)).toList());
        when(segmentRepository.findByYearRange(fiscalYear)).thenReturn(segments.stream().filter(s -> yearInAttributeYearRange(s, fiscalYear)).toList());
        when(lifeCycleRepository.findByYearRange(fiscalYear)).thenReturn(lifeCycles.stream().filter(lc -> yearInAttributeYearRange(lc, fiscalYear)).toList());
        when(policyRepository.findByYearRange(fiscalYear)).thenReturn(policies.stream().filter(p -> yearInAttributeYearRange(p, fiscalYear)).toList());

        var expectedDto = new ThemeDropdownAttributesDto();
        expectedDto.setTechDomains(techDomains.stream()
            .filter(td -> yearInAttributeYearRange(td, fiscalYear))
            .collect(Collectors.toMap(TechDomain::getId, TechDomain::getName))
        );
        expectedDto.setMajorThemeCategories(majorThemeCategories.stream()
            .filter(mtc -> yearInAttributeYearRange(mtc, fiscalYear))
            .collect(Collectors.toMap(MajorThemeCategory::getId, MajorThemeCategory::getName))
        );
        expectedDto.setThemeDivisions(themeDivisions.stream()
            .filter(td -> yearInAttributeYearRange(td, fiscalYear))
            .collect(Collectors.toMap(ThemeDivision::getId, ThemeDivision::getName))
        );
        expectedDto.setSegments(segments.stream()
            .filter(s -> yearInAttributeYearRange(s, fiscalYear))
            .collect(Collectors.toMap(Segment::getId, Segment::getName))
        );
        expectedDto.setLifeCycles(lifeCycles.stream()
            .filter(lc -> yearInAttributeYearRange(lc, fiscalYear))
            .collect(Collectors.toMap(LifeCycle::getId, LifeCycle::getName))
        );
        expectedDto.setPolicies(policies.stream()
            .filter(p -> yearInAttributeYearRange(p, fiscalYear))
            .collect(Collectors.toMap(Policy::getId, Policy::getName))
        );
        expectedDto.setFiscalYears(
            IntStream.rangeClosed(fiscalYear - 5, fiscalYear + 5).boxed().collect(Collectors.toList())
        );

        ThemeDropdownAttributesDto resultDto = themeService.getThemeDropdownAttributes(fiscalYear);

        assertEquals(expectedDto.getFiscalYears(), resultDto.getFiscalYears());
        assertEquals(expectedDto.getTechDomains(), resultDto.getTechDomains());
        assertEquals(expectedDto.getMajorThemeCategories(), resultDto.getMajorThemeCategories());
        assertEquals(expectedDto.getThemeDivisions(), resultDto.getThemeDivisions());
        assertEquals(expectedDto.getSegments(), resultDto.getSegments());
        assertEquals(expectedDto.getLifeCycles(), resultDto.getLifeCycles());
        assertEquals(expectedDto.getPolicies(), resultDto.getPolicies());
    }

    /**
     * {@link ThemeService#getTheme(Integer)} の正常系テスト
     */
    @Test
    public void testGetThemeSuccess() throws Exception {
        List<Integer> ids = List.of(0, 1, 2, 3);
        for (int id : ids) {
            when(themeRepository.findById(id)).thenReturn(themes.stream().filter(t -> t.getId() == id).findFirst());
        }
        for (int id: ids) {
            Theme theme = themeService.getTheme(id);
            assertEquals(id, theme.getId());
            verify(themeRepository, times(1)).findById(id);
        }
    }

    /**
     * {@link ThemeService#getThemeInfo(Integer)} の正常系テスト
     */
    @Test
    public void testGetThemeInfoSuccess() throws Exception {
        var themeInfoDto = themeInfoDtoTestData.normalData1();
        when(themeRepository.getThemeInfoDtoById(0)).thenReturn(java.util.Optional.of(themeInfoDto));
        var resultDto = themeService.getThemeInfo(0);
        assertEquals(themeInfoDto, resultDto);
        verify(themeRepository, times(1)).getThemeInfoDtoById(0);
    }

    /*----------- エラー・意地悪テスト ----------- */

    /**
     * {@link ThemeService#registerTheme(Theme)} の異常系テスト。存在しないテーマIDで更新しようとした場合。
     * @throws Exception
     */
    @Test
    public void testRegisterThemeWithInvalidId() throws Exception {
        setUpThemeExistenceCheck();

        assertThrows(ThemeRegistrationException.class, () -> {
            var invalidTheme = cloneTheme(themes.get(1));
            invalidTheme.setId(4); // 存在しないID
            themeService.registerTheme(invalidTheme);
        });
        verify(themeRepository, times(1)).existsById(4);
        verify(themeRepository, never()).save(any(Theme.class));
    }

    /**
     * {@link ThemeService#registerTheme(Theme)} の異常系テスト。必須項目が欠落しているテーマを登録しようとした場合。
     * @throws Exception
     */
    @Test
    public void testRegisterThemeWithMissingRequiredFields() throws Exception {
        setUpValidateTheme();

        assertThrows(ThemeRegistrationException.class, () -> {
            var invalidTheme = cloneTheme(themes.get(1));
            invalidTheme.setId(null);
            invalidTheme.setName(null); // 必須項目欠落
            themeService.registerTheme(invalidTheme);
        });
        assertThrows(ThemeRegistrationException.class, () -> {
            var invalidTheme = cloneTheme(themes.get(1));
            invalidTheme.setId(null);
            invalidTheme.setFiscalYear(0); // 必須項目欠落
            themeService.registerTheme(invalidTheme);
        });
        verify(themeRepository, never()).save(any(Theme.class));
    }

    /**
     * {@link ThemeService#registerTheme(Theme)} の異常系テスト。存在しない属性IDを持つテーマを登録しようとした場合。
     */
    @Test
    public void testRegisterThemeWithNonexistentAttribute() throws Exception {
        setUpValidateTheme();

        assertThrows(ThemeRegistrationException.class, () -> {
            var invalidTheme = cloneTheme(themes.get(1));
            invalidTheme.setId(null);
            var invalidTechDomain = new TechDomain();
            invalidTechDomain.setId(999); // 存在しないID
            invalidTheme.setTechDomain(invalidTechDomain);
            themeService.registerTheme(invalidTheme);
        });
        assertThrows(ThemeRegistrationException.class, () -> {
            var invalidTheme = cloneTheme(themes.get(1));
            invalidTheme.setId(null);
            var invalidThemeDivision = new ThemeDivision();
            invalidThemeDivision.setId(999); // 存在しないID
            invalidTheme.setThemeDivision(invalidThemeDivision);
            themeService.registerTheme(invalidTheme);
        });
        assertThrows(ThemeRegistrationException.class, () -> {
            var invalidTheme = cloneTheme(themes.get(1));
            invalidTheme.setId(null);
            var invalidSegment = new Segment();
            invalidSegment.setId(999); // 存在しないID
            invalidTheme.setSegment(invalidSegment);
            themeService.registerTheme(invalidTheme);
        });
        assertThrows(ThemeRegistrationException.class, () -> {
            var invalidTheme = cloneTheme(themes.get(1));
            invalidTheme.setId(null);
            var invalidLifeCycle = new LifeCycle();
            invalidLifeCycle.setId(999); // 存在しないID
            invalidTheme.setLifeCycle(invalidLifeCycle);
            themeService.registerTheme(invalidTheme);
        });
        assertThrows(ThemeRegistrationException.class, () -> {
            var invalidTheme = cloneTheme(themes.get(1));
            invalidTheme.setId(null);
            var invalidMajorThemeCategory = new MajorThemeCategory();
            invalidMajorThemeCategory.setId(999); // 存在しないID
            invalidTheme.setMajorThemeCategory(invalidMajorThemeCategory);
            themeService.registerTheme(invalidTheme);
        });
        assertThrows(ThemeRegistrationException.class, () -> {
            var invalidTheme = cloneTheme(themes.get(1));
            invalidTheme.setId(null);
            var invalidPolicy = new Policy();
            invalidPolicy.setId(999); // 存在しないID
            invalidTheme.setPolicy(invalidPolicy);
            themeService.registerTheme(invalidTheme);
        });
        verify(themeRepository, never()).save(any(Theme.class));
    }

    /**
     * {@link ThemeService#registerTheme(Theme)} の正常系意地悪テスト。空のメンバー名で登録しようとした場合。
     * @throws Exception
     */
    @Test
    public void testRegisterThemeWithEmptyMemberName() throws Exception {
        setUpValidateTheme();

        lenient().when(themeRepository.save(any(Theme.class))).thenReturn(themes.get(0));

        var invalidTheme = cloneTheme(themes.get(1));
        invalidTheme.setId(null);
        var invalidMember = new DitcMember();
        invalidMember.setName("   "); // 空のメンバー名
        invalidTheme.setDitcMember(invalidMember);
        themeService.registerTheme(invalidTheme);
        verify(ditcMemberRepository, never()).save(any());
    }

    /**
     * {@link ThemeService#registerTheme(Theme)} の異常系テスト。年度の観点で不正な属性を持つテーマを登録しようとした場合。
     */
    @Test
    public void testRegisterThemeWithInvalidAttributes() throws Exception {
        setUpValidateTheme();

        var theme1 = themes.get(0);
        var theme4 = themes.get(3);
        assertThrows(ThemeRegistrationException.class, () -> {
            var invalidTheme = cloneTheme(theme1);
            invalidTheme.setId(null);
            invalidTheme.setTechDomain(theme4.getTechDomain()); // techDomainの年度範囲外
            themeService.registerTheme(invalidTheme);
        });
        assertThrows(ThemeRegistrationException.class, () -> {
            var invalidTheme = cloneTheme(theme1);
            invalidTheme.setId(null);
            invalidTheme.setMajorThemeCategory(theme4.getMajorThemeCategory()); // majorThemeCategoryの年度範囲外
            themeService.registerTheme(invalidTheme);
        });
        assertThrows(ThemeRegistrationException.class, () -> {
            var invalidTheme = cloneTheme(theme1);
            invalidTheme.setId(null);
            invalidTheme.setThemeDivision(theme4.getThemeDivision()); // themeDivisionの年度範囲外
            themeService.registerTheme(invalidTheme);
        });
        assertThrows(ThemeRegistrationException.class, () -> {
            var invalidTheme = cloneTheme(theme1);
            invalidTheme.setId(null);
            invalidTheme.setSegment(theme4.getSegment()); // segmentの年度範囲外
            themeService.registerTheme(invalidTheme);
        });
        assertThrows(ThemeRegistrationException.class, () -> {
            var invalidTheme = cloneTheme(theme1);
            invalidTheme.setId(null);
            invalidTheme.setLifeCycle(theme4.getLifeCycle()); // lifeCycleの年度範囲外
            themeService.registerTheme(invalidTheme);
        });
        assertThrows(ThemeRegistrationException.class, () -> {
            var invalidTheme = cloneTheme(theme1);
            invalidTheme.setId(null);
            invalidTheme.setPolicy(theme4.getPolicy()); // policyの年度範囲外
            themeService.registerTheme(invalidTheme);
        });
        verify(techDomainRepository, times(6)).isValidForYear(anyInt(), anyInt());
        verify(themeDivisionRepository, times(5)).isValidForYear(anyInt(), anyInt());
        verify(segmentRepository, times(4)).isValidForYear(anyInt(), anyInt());
        verify(majorThemeCategoryRepository, times(3)).isValidForYear(anyInt(), anyInt());
        verify(lifeCycleRepository, times(2)).isValidForYear(anyInt(), anyInt());
        verify(policyRepository, times(1)).isValidForYear(anyInt(), anyInt());
        verify(themeRepository, never()).save(any(Theme.class));
    }

    

    /**
     * {@link ThemeService#deleteTheme(Integer)} の異常系テスト
     */
    @Test
    public void testInvalidThemeDeletion() throws Exception {
        int invalidThemeId = -1;
        when(themeRepository.existsById(invalidThemeId)).thenReturn(false);

        assertThrows(ThemeNotFoundException.class, () -> themeService.deleteTheme(invalidThemeId));

        verify(themeRepository, times(1)).existsById(invalidThemeId);
        verify(themeRepository, never()).deleteById(invalidThemeId);
    }

    /**
     * {@link ThemeService#getThemeDropdownAttributesDto()} の異常系テスト。不正な年度を指定した場合
     */
    @Test
    public void testGetThemeDropdownAttributesWithInvalidYear() throws Exception {
        int[] invalidYears = {0, 999, 10000, -2020};
        for (int year : invalidYears) {
            var result = themeService.getThemeDropdownAttributes(year);
            assert(result.getTechDomains().isEmpty());
            assert(result.getMajorThemeCategories().isEmpty());
            assert(result.getThemeDivisions().isEmpty());
            assert(result.getSegments().isEmpty());
            assert(result.getLifeCycles().isEmpty());
            assert(result.getPolicies().isEmpty());
            assert(result.getFiscalYears().stream().allMatch(y -> 1000 <= y && y <= 9999));
        }
    }

    /**
     * {@link ThemeService#getTheme(Integer)} の異常系テスト。存在しないテーマIDを指定した場合
     */
    @Test
    public void testGetThemeWithInvalidId() throws Exception {
        List<Integer> validIds = List.of(0, 1, 2, 3);
        when(themeRepository.findById(anyInt())).thenAnswer(invocation -> {
            int id = invocation.getArgument(0);
            return themes.stream().limit(4).filter(t -> t.getId() == id).findFirst();
        });

        List<Integer> invalidIds = IntStream.range(-10, 10)
            .filter(id -> !validIds.contains(id))
            .boxed()
            .toList();

        for (int invalidId : invalidIds) {
            assertThrows(ThemeNotFoundException.class, () -> themeService.getTheme(invalidId));
            verify(themeRepository, times(1)).findById(invalidId);
        }
    }

    /**
     * {@link ThemeService#getThemeInfo(Integer)} の異常系テスト。存在しないテーマIDを指定した場合
     */
    @Test
    public void testGetThemeInfoWithInvalidId() throws Exception {
        when(themeRepository.getThemeInfoDtoById(anyInt())).thenReturn(java.util.Optional.empty());

        List<Integer> invalidIds = IntStream.range(-10, 10)
            .boxed()
            .toList();

        for (int invalidId : invalidIds) {
            assertThrows(ThemeNotFoundException.class, () -> themeService.getThemeInfo(invalidId));
            verify(themeRepository, times(1)).getThemeInfoDtoById(invalidId);
        }
    }

    /*-------- 境界値テスト --------*/

    /**
     * {@link ThemeService#registerTheme(Theme)} の正常系境界値テスト
     */
    @Test
    public void testRegisterThemeBoundaryValues() throws Exception {
        setUpValidateTheme();
        var boundaryThemeNameHigh = LimitUpperData.LimitString30_1;
        var boundaryThemeNameLow = LimitLowerData.LowerString;
        var boundaryOverviewHigh = LimitUpperData.LimitString500_1;
        var boundaryOverviewLow = LimitLowerData.LowerString;
        var boundaryExpectedOutcomeHigh = LimitUpperData.LimitString500_2;
        var boundaryExpectedOutcomeLow = LimitLowerData.LowerString;
        var boundaryFiscalYearLow = LimitLowerData.LowerYear;
        var boundaryFiscalYearHigh = LimitUpperData.LimitYear;

        var theme = new Theme();

        theme.setName(boundaryThemeNameLow);
        theme.setFiscalYear(boundaryFiscalYearLow);
        theme.setOverview(boundaryOverviewLow);
        theme.setExpectedOutcome(boundaryExpectedOutcomeLow);

        when(themeRepository.save(any(Theme.class))).thenAnswer(invocation -> {
            Theme t = cloneTheme(invocation.getArgument(0));
            t.setId(0);
            return t;
        });

        var result = themeService.registerTheme(theme);
        assertEquals("/themeKpi/0", result);

        theme.setName(boundaryThemeNameHigh);
        theme.setFiscalYear(boundaryFiscalYearHigh);
        theme.setOverview(boundaryOverviewHigh);
        theme.setExpectedOutcome(boundaryExpectedOutcomeHigh);
        result = themeService.registerTheme(theme);
        assertEquals("/themeKpi/0", result);
    }

    /**
     * {@link ThemeService#registerTheme(Theme)} の異常系境界値テスト
     */
    @Test
    public void testRegisterThemeWithInvalidBoundaryValues() throws Exception {
        setUpValidateTheme();
        var invalidTheme = new Theme();
        invalidTheme.setId(null);
        invalidTheme.setFiscalYear(2025);

        assertThrows(ThemeRegistrationException.class, () -> {
            invalidTheme.setName(ErrorUpperData.ErrorString30_1);
            themeService.registerTheme(invalidTheme);
        });
        assertThrows(ThemeRegistrationException.class, () -> {
            invalidTheme.setName("");
            themeService.registerTheme(invalidTheme);
        });
        assertThrows(ThemeRegistrationException.class, () -> {
            invalidTheme.setName("テーマ");
            invalidTheme.setFiscalYear(ErrorUpperData.ErrorYear);
            themeService.registerTheme(invalidTheme);
        });
        assertThrows(ThemeRegistrationException.class, () -> {
            invalidTheme.setFiscalYear(ErrorLowerData.LowerYear);
            themeService.registerTheme(invalidTheme);
        });
        assertThrows(ThemeRegistrationException.class, () -> {
            invalidTheme.setFiscalYear(2025);
            invalidTheme.setOverview(ErrorUpperData.ErrorString500_1);
            themeService.registerTheme(invalidTheme);
        });
        assertThrows(ThemeRegistrationException.class, () -> {
            invalidTheme.setOverview(null);
            invalidTheme.setExpectedOutcome(ErrorUpperData.ErrorString500_1);
            themeService.registerTheme(invalidTheme);
        });
        assertThrows(ThemeRegistrationException.class, () -> {
            invalidTheme.setExpectedOutcome(null);
            var invalidDitcMember = new DitcMember();
            invalidDitcMember.setName(ErrorUpperData.ErrorString20_1);
            invalidTheme.setDitcMember(invalidDitcMember);
            themeService.registerTheme(invalidTheme);
        });
        verify(themeRepository, never()).save(any(Theme.class));
    }
    
    public void setUpValidateTheme() {
        // EntityTestDataFactoryで生成した属性データの有効年度範囲内チェックを行うモック設定
        lenient().when(techDomainRepository.isValidForYear(anyInt(), anyInt())).thenAnswer(invocation -> {
            var id = (Integer) invocation.getArgument(0);
            var year = (Integer) invocation.getArgument(1);
            var td = techDomains.stream().filter(t -> t.getId() == id).findFirst();
            return td.isPresent() && yearInAttributeYearRange(td.get(), year);
        });
        lenient().when(majorThemeCategoryRepository.isValidForYear(anyInt(), anyInt())).thenAnswer(invocation -> {
            var id = (Integer) invocation.getArgument(0);
            var year = (Integer) invocation.getArgument(1);
            var mtc = majorThemeCategories.stream().filter(m -> m.getId() == id).findFirst();
            return mtc.isPresent() && yearInAttributeYearRange(mtc.get(), year);
        });
        lenient().when(themeDivisionRepository.isValidForYear(anyInt(), anyInt())).thenAnswer(invocation -> {
            var id = (Integer) invocation.getArgument(0);
            var year = (Integer) invocation.getArgument(1);
            var td = themeDivisions.stream().filter(t -> t.getId() == id).findFirst();
            return td.isPresent() && yearInAttributeYearRange(td.get(), year);
        });
        lenient().when(segmentRepository.isValidForYear(anyInt(), anyInt())).thenAnswer(invocation -> {
            var id = (Integer) invocation.getArgument(0);
            var year = (Integer) invocation.getArgument(1);
            var s = segments.stream().filter(seg -> seg.getId() == id).findFirst();
            return s.isPresent() && yearInAttributeYearRange(s.get(), year);
        });
        lenient().when(lifeCycleRepository.isValidForYear(anyInt(), anyInt())).thenAnswer(invocation -> {
            var id = (Integer) invocation.getArgument(0);
            var year = (Integer) invocation.getArgument(1);
            var lc = lifeCycles.stream().filter(l -> l.getId() == id).findFirst();
            return lc.isPresent() && yearInAttributeYearRange(lc.get(), year);
        });
        lenient().when(policyRepository.isValidForYear(anyInt(), anyInt())).thenAnswer(invocation -> {
            var id = (Integer) invocation.getArgument(0);
            var year = (Integer) invocation.getArgument(1);
            var p = policies.stream().filter(pol -> pol.getId() == id).findFirst();
            return p.isPresent() && yearInAttributeYearRange(p.get(), year);
        });
    }

    private void setUpThemeExistenceCheck() {
        when(themeRepository.existsById(anyInt())).thenAnswer(invocation -> {
            int id = invocation.getArgument(0);
            return themes.stream().limit(4).filter(t -> t.getId() == id).findFirst().isPresent();
        });
    }

    /**
     * 属性の有効年度範囲内かを判定するユーティリティメソッド
     * @param <T> 属性エンティティの型
     * @param attribute 属性エンティティ
     * @param year 判定する年度
     * @return 有効年度範囲内ならtrue、そうでなければfalse
     */
    static private <T> boolean yearInAttributeYearRange(T attribute, int year) {
        try {
            var startYearMethod = attribute.getClass().getMethod("getStartYear");
            var endYearMethod = attribute.getClass().getMethod("getEndYear");
            int startYear = (int) startYearMethod.invoke(attribute);
            Integer endYear = (Integer) endYearMethod.invoke(attribute);
            return startYear <= year && (endYear == null || year <= endYear);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
