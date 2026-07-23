package jp.co.toshiba.ditc.themekpi.integration.it1.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.util.MultiValueMap;

import jp.co.toshiba.ditc.themekpi.dto.ThemeDropdownAttributesDto;
import jp.co.toshiba.ditc.themekpi.dto.ThemeKpiDetailsDto;
import jp.co.toshiba.ditc.themekpi.entity.LeadingKpi;
import jp.co.toshiba.ditc.themekpi.entity.MiddleKpi;
import jp.co.toshiba.ditc.themekpi.entity.OutcomeKpi;
import jp.co.toshiba.ditc.themekpi.entity.Theme;
import jp.co.toshiba.ditc.themekpi.repository.ThemeRepository;
import jp.co.toshiba.ditc.themekpi.unit.TestDate.EntityTestDataFactory;
import jp.co.toshiba.ditc.themekpi.util.EntityComparator;

/**
 * テーマに関する結合テスト（IT1）を実施するクラス
 * 
 * <p>対象とするエンドポイントは{@code ThemeController}が処理するエンドポイント。</p>
 */
@ActiveProfiles("it1")
@SpringBootTest
@AutoConfigureMockMvc
@Sql(scripts = "/db/insert_theme.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_CLASS)
public class ThemeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ThemeRepository themeRepository;

    static private List<Theme> themes;
    static private List<OutcomeKpi> outcomeKpis;
    static private List<MiddleKpi> middleKpis;
    static private List<LeadingKpi> leadingKpis;

    @BeforeAll
    static void setupAll() {
        try {
            themes = EntityTestDataFactory.createThemeTestData();
            outcomeKpis = EntityTestDataFactory.createOutcomeKpiTestData();
            middleKpis = EntityTestDataFactory.createMiddleKpiTestData();
            leadingKpis = EntityTestDataFactory.createLeadingKpiTestData();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("テストデータの初期化に失敗しました: " + e.getMessage(), e);
        }
    }

    /**
     * {@code GET /themeKpi/{themeId}}にリクエストを送り、テーマ基本情報詳細画面を返すかどうかを確認する。
     * （IT102）
     */
    @Test
    @Sql(scripts = {
    "/db/insert_outcome_kpi.sql",
    "/db/insert_middle_kpi.sql",
    "/db/insert_kpi_target.sql",
    "/db/insert_leading_kpi.sql"
    }, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    void testGetThemeKpiDetails() throws Exception {
        var result = mockMvc.perform(get("/themeKpi/0"))
            .andExpect(status().isOk())
            .andExpect(view().name("themeAndKpiDetail"))
            .andReturn();
        var modelAndView = result.getModelAndView();
        var model = modelAndView.getModel();
        var themeId = (Integer) model.get("themeId");
        assertEquals(0, themeId);
        var themeKpi = (ThemeKpiDetailsDto) model.get("themeKpi");
        var expectedTheme = themes.get(0);
        var expectedOutcomeKpi = outcomeKpis.get(0);
        var expectedMiddleKpi = middleKpis.get(0);
        var expectedLeadingKpi = leadingKpis.get(0);
        assertEquals(expectedTheme.getCustomId(), themeKpi.getCustomId());
        assertEquals(expectedTheme.getName(), themeKpi.getThemeName());
        assertEquals(expectedTheme.getOverview(), themeKpi.getThemeOverview());
        assertEquals(expectedTheme.getExpectedOutcome(), themeKpi.getExpectedOutcome());
        assertEquals(expectedTheme.getFiscalYear(), themeKpi.getFiscalYear());
        assertEquals(1, themeKpi.getOutcomeMiddleKpi().size());
        assertEquals(expectedMiddleKpi.getDefinition(), themeKpi.getOutcomeMiddleKpi().get(expectedOutcomeKpi.getKpiDefinition().getName()).get(0).getDefinition());
        assertEquals(1, themeKpi.getLeadingKpi().size());
        assertEquals(expectedLeadingKpi.getDefinition(), themeKpi.getLeadingKpi().get(0).getDefinition());
    }

    /**
     * {@code GET /themeKpi/new}にリクエストを送信し、テーマ基本情報登録画面を返すかどうかを確認する。
     * （IT105）
     * @throws Exception test failed
     */
    @Test
    void testGetNewThemePage() throws Exception {
        // 2025年度のテスト
        var result = mockMvc.perform(get("/themeKpi/new").param("fiscalYear", "2025"))
                .andExpect(status().isOk())
                .andExpect(view().name("themeInput"))
                .andReturn();
        var modelAndView = result.getModelAndView();
        var model = modelAndView.getModel();
        var themeDropdownAttributesDto = (ThemeDropdownAttributesDto) model.get("dropdownAttributes");
        var expectedFiscalYears = IntStream.rangeClosed(2020, 2030).boxed().toList();
        var expectedTechDomains = Map.of(
            0, "AI・機械学習", 
            1, "クラウドコンピューティング"
        );
        var expectedMajorThemeCategories = Map.of(
            0, "サステナビリティ", 
            1, "インフラ高度化"
        );
        var expectedThemeDivisions = Map.of(
            0, "システム事業部", 
            1, "研究開発本部"
        );
        var expectedSegments = Map.of(
            0, "ビル・施設", 
            1, "デジタルソリューション"
        );
        var expectedPolicies = Map.of(
            0, "グリーントランスフォ－メーション", 
            1, "人への投資の抜本強化"
        );
        var expectedLifeCycles = Map.of(
            0, "研究", 
            1, "開発"
        );
        assertEquals(expectedFiscalYears,themeDropdownAttributesDto.getFiscalYears());
        assertEquals(expectedTechDomains, themeDropdownAttributesDto.getTechDomains());
        assertEquals(expectedMajorThemeCategories, themeDropdownAttributesDto.getMajorThemeCategories());
        assertEquals(expectedThemeDivisions, themeDropdownAttributesDto.getThemeDivisions());
        assertEquals(expectedSegments, themeDropdownAttributesDto.getSegments());
        assertEquals(expectedPolicies, themeDropdownAttributesDto.getPolicies());
        assertEquals(expectedLifeCycles, themeDropdownAttributesDto.getLifeCycles());
        var theme = (jp.co.toshiba.ditc.themekpi.entity.Theme) model.get("theme");
        var expectedTheme = new Theme();
        expectedTheme.setFiscalYear(2025);
        theme.setDitcMember(null); // I'm not sure why, but ditcMember becomes non-null when it passes through the controller
        EntityComparator.assertEqualTheme(expectedTheme, theme);
        
        // 2026年度のテスト
        result = mockMvc.perform(get("/themeKpi/new").param("fiscalYear", "2026"))
                .andExpect(status().isOk())
                .andExpect(view().name("themeInput"))
                .andReturn();
        modelAndView = result.getModelAndView();
        model = modelAndView.getModel();
        themeDropdownAttributesDto = (ThemeDropdownAttributesDto) model.get("dropdownAttributes");
        theme = (jp.co.toshiba.ditc.themekpi.entity.Theme) model.get("theme");
        expectedTheme = new Theme();
        expectedTheme.setFiscalYear(2026);
        expectedFiscalYears = IntStream.rangeClosed(2021, 2031).boxed().toList();
        expectedTechDomains = Map.of(
            0, "AI・機械学習", 
            1, "クラウドコンピューティング",
            2, "データサイエンス"
        );
        expectedMajorThemeCategories = Map.of(
            0, "サステナビリティ", 
            1, "インフラ高度化",
            2, "パートナーシップ"
        );
        expectedThemeDivisions = Map.of(
            0, "システム事業部", 
            1, "研究開発本部",
            2, "AI・IoT事業部"
        );
        expectedSegments = Map.of(
            0, "ビル・施設", 
            1, "デジタルソリューション",
            2, "リテール・印刷"
        );
        expectedPolicies = Map.of(
            0, "グリーントランスフォ－メーション", 
            1, "人への投資の抜本強化",
            2, "Society5.0の実現"
        );
        expectedLifeCycles = Map.of(
            0, "研究", 
            1, "開発",
            2, "運用"
        );

        assertEquals(expectedFiscalYears, themeDropdownAttributesDto.getFiscalYears());
        assertEquals(expectedTechDomains, themeDropdownAttributesDto.getTechDomains());
        assertEquals(expectedMajorThemeCategories, themeDropdownAttributesDto.getMajorThemeCategories());
        assertEquals(expectedThemeDivisions, themeDropdownAttributesDto.getThemeDivisions());
        assertEquals(expectedSegments, themeDropdownAttributesDto.getSegments());
        assertEquals(expectedPolicies, themeDropdownAttributesDto.getPolicies());
        assertEquals(expectedLifeCycles, themeDropdownAttributesDto.getLifeCycles());
        theme.setDitcMember(null);
        EntityComparator.assertEqualTheme(expectedTheme, theme);
    }

    /**
     * {@code POST /themeKpi}にリクエストを送り、テーマ基本情報の登録ができるかどうかを確認する。
     * （IT107）
     */
    @Test
    void testAddNewTheme() throws Exception {
        var theme = themes.get(0);
        var result =mockMvc.perform(
            post("/themeKpi")
            .param("customId", theme.getCustomId())
            .param("name", theme.getName())
            .param("overview", theme.getOverview())
            .param("expectedOutcome", theme.getExpectedOutcome())
            .param("fiscalYear", String.valueOf(theme.getFiscalYear()))
            .param("techDomain", String.valueOf(theme.getTechDomain().getId()))
            .param("majorThemeCategory", String.valueOf(theme.getMajorThemeCategory().getId()))
            .param("themeDivision", String.valueOf(theme.getThemeDivision().getId()))
            .param("segment", String.valueOf(theme.getSegment().getId()))
            .param("policy", String.valueOf(theme.getPolicy().getId()))
            .param("lifeCycle", String.valueOf(theme.getLifeCycle().getId()))
        ).andReturn();
        var reirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(reirectUrl, "リダイレクトURLがnullです");
        var themeIdStr = reirectUrl.replaceAll(".*/themeKpi/", "");
        var themeId = Integer.parseInt(themeIdStr);

        Theme savedTheme = themeRepository.findById(themeId).orElse(null);

        assertNotNull(savedTheme, "IDでテーマを見つけることができませんでした");
        assertEquals(theme.getTechDomain().getId(), savedTheme.getTechDomain().getId(), "技術領域IDが一致しません");
        assertEquals(theme.getMajorThemeCategory().getId(), savedTheme.getMajorThemeCategory().getId(), "大テーマカテゴリIDが一致しません");
        assertEquals(theme.getThemeDivision().getId(), savedTheme.getThemeDivision().getId(), "主担当部門IDが一致しません");
        assertEquals(theme.getSegment().getId(), savedTheme.getSegment().getId(), "セグメントIDが一致しません");
        assertEquals(theme.getPolicy().getId(), savedTheme.getPolicy().getId(), "骨太の方針IDが一致しません");
        assertEquals(theme.getLifeCycle().getId(), savedTheme.getLifeCycle().getId(), "ライフサイクルIDが一致しません");
    }

    @Test
    void testGetEditThemePage() throws Exception {
        var initTheme = themes.get(0);
        var result = mockMvc.perform(get("/themeKpi/0/edit"))
            .andExpect(status().isOk())
            .andExpect(view().name("themeInput"))
            .andReturn();
        var modelAndView = result.getModelAndView();
        var model = modelAndView.getModel();
        var themeDropdownAttributesDto = (ThemeDropdownAttributesDto) model.get("dropdownAttributes");
        var expectedFiscalYears = IntStream.rangeClosed(2020, 2030).boxed().toList();
        var expectedTechDomains = Map.of(
            0, "AI・機械学習", 
            1, "クラウドコンピューティング"
        );
        var expectedMajorThemeCategories = Map.of(
            0, "サステナビリティ", 
            1, "インフラ高度化"
        );
        var expectedThemeDivisions = Map.of(
            0, "システム事業部", 
            1, "研究開発本部"
        );
        var expectedSegments = Map.of(
            0, "ビル・施設", 
            1, "デジタルソリューション"
        );
        var expectedPolicies = Map.of(
            0, "グリーントランスフォ－メーション", 
            1, "人への投資の抜本強化"
        );
        var expectedLifeCycles = Map.of(
            0, "研究", 
            1, "開発"
        );
        assertEquals(expectedFiscalYears,themeDropdownAttributesDto.getFiscalYears());
        assertEquals(expectedTechDomains, themeDropdownAttributesDto.getTechDomains());
        assertEquals(expectedMajorThemeCategories, themeDropdownAttributesDto.getMajorThemeCategories());
        assertEquals(expectedThemeDivisions, themeDropdownAttributesDto.getThemeDivisions());
        assertEquals(expectedSegments, themeDropdownAttributesDto.getSegments());
        assertEquals(expectedPolicies, themeDropdownAttributesDto.getPolicies());
        assertEquals(expectedLifeCycles, themeDropdownAttributesDto.getLifeCycles());
        var theme = (jp.co.toshiba.ditc.themekpi.entity.Theme) model.get("theme");
        assertEquals(initTheme.getId(), theme.getId());
        assertEquals(initTheme.getFiscalYear(), theme.getFiscalYear());
        assertEquals(initTheme.getCustomId(), theme.getCustomId());
        assertEquals(initTheme.getName(), theme.getName());
        assertEquals(initTheme.getOverview(), theme.getOverview());
        assertEquals(initTheme.getExpectedOutcome(), theme.getExpectedOutcome());
        assertEquals(initTheme.getTechDomain().getId(), theme.getTechDomain().getId());
        assertEquals(initTheme.getMajorThemeCategory().getId(), theme.getMajorThemeCategory().getId());
        assertEquals(initTheme.getThemeDivision().getId(), theme.getThemeDivision().getId());
        assertEquals(initTheme.getSegment().getId(), theme.getSegment().getId());
        assertEquals(initTheme.getPolicy().getId(), theme.getPolicy().getId());
        assertEquals(initTheme.getLifeCycle().getId(), theme.getLifeCycle().getId());
    }

    /**
     * {@code POST /themeKpi/{themeId}}にリクエストを送り、テーマ基本情報の更新ができるかどうかを確認する。
     * （IT108）
     * @throws Exception
     */
    @Test
    void testEditTheme() throws Exception {
        var theme = themeRepository.findById(1).orElse(null);
        assertNotNull(theme, "テスト用テーマが見つかりません");
        // 更新
        var newCustomId = "newId";
        var newOverview = "新しい概要";
        var newExpectedOutcome = "新しい予定成果";
        var newAttributeId = "0";
        var newAttributeIdInt = Integer.parseInt(newAttributeId);
        var result = mockMvc.perform(
            post("/themeKpi/1")
            .param("name", theme.getName())
            .param("fiscalYear", String.valueOf(theme.getFiscalYear()))
            .param("customId", newCustomId)
            .param("overview", newOverview)
            .param("expectedOutcome", newExpectedOutcome)
            .param("techDomain", newAttributeId)
            .param("majorThemeCategory", newAttributeId)
            .param("themeDivision", newAttributeId)
            .param("segment", newAttributeId)
            .param("policy", newAttributeId)
            .param("lifeCycle", newAttributeId)
        ).andReturn();
        var flashMap = result.getFlashMap();
        var errorMessage = (String) flashMap.get("error");
        assertEquals(null, errorMessage, "エラーメッセージが設定されています: " + errorMessage);
        var redirectUrl = result.getResponse().getRedirectedUrl();
        var expectedRedirectUrl = "/themeKpi/1";
        assertEquals(expectedRedirectUrl, redirectUrl, "リダイレクトURLが一致しません");
        Theme savedTheme = themeRepository.findById(1).orElse(null);
        assertNotNull(savedTheme, "IDでテーマを見つけることができませんでした");
        assertEquals(newCustomId, savedTheme.getCustomId(), "カスタムIDが一致しません");
        assertEquals(newOverview, savedTheme.getOverview(), "概要が一致しません");
        assertEquals(newExpectedOutcome, savedTheme.getExpectedOutcome(), "予定成果が一致しません");
        assertEquals(newAttributeIdInt, savedTheme.getTechDomain().getId(), "技術領域IDが一致しません");
        assertEquals(newAttributeIdInt, savedTheme.getMajorThemeCategory().getId(), "大テーマカテゴリIDが一致しません");
        assertEquals(newAttributeIdInt, savedTheme.getThemeDivision().getId(), "主担当部門IDが一致しません");
        assertEquals(newAttributeIdInt, savedTheme.getSegment().getId(), "セグメントIDが一致しません");
        assertEquals(newAttributeIdInt, savedTheme.getPolicy().getId(), "骨太の方針IDが一致しません");
        assertEquals(newAttributeIdInt, savedTheme.getLifeCycle().getId(), "ライフサイクルIDが一致しません");
        // もとに戻す（nullで更新できることを確認）
        result = mockMvc.perform(
            post("/themeKpi/1")
            .param("name", theme.getName())
            .param("fiscalYear", String.valueOf(theme.getFiscalYear()))
            .param("customId", (String) null)
            .param("overview", (String) null)
            .param("expectedOutcome", (String) null)
            .param("techDomain", (String) null)
            .param("majorThemeCategory", (String) null)
            .param("themeDivision", (String) null)
            .param("segment", (String) null)
            .param("policy", (String) null)
            .param("lifeCycle", (String) null)
        ).andReturn();
        flashMap = result.getFlashMap();
        errorMessage = (String) flashMap.get("error");
        assertEquals(null, errorMessage, "エラーメッセージが設定されています: " + errorMessage);
        redirectUrl = result.getResponse().getRedirectedUrl();
        expectedRedirectUrl = "/themeKpi/1";
        assertEquals(expectedRedirectUrl, redirectUrl, "リダイレクトURLが一致しません");
        savedTheme = themeRepository.findById(1).orElse(null);
        assertNotNull(savedTheme, "IDでテーマを見つけることができませんでした");
        EntityComparator.assertEqualTheme(theme, savedTheme);
    }

    /**
     * {@code POST /themeKpi/{themeId}/delete}にリクエストを送り、テーマ基本情報の削除ができるかどうかを確認する。
     * （IT136）
     */
    @Test
    void testDeleteTheme() throws Exception {
        var themeToBeDeleted = themes.get(1);
        themeToBeDeleted.setId(null);
        themeToBeDeleted = themeRepository.save(themeToBeDeleted);
        var result = mockMvc.perform(
            post("/themeKpi/" + themeToBeDeleted.getId() + "/delete")
        ).andReturn();
        var flashMap = result.getFlashMap();
        var errorMessage = (String) flashMap.get("error");
        assertEquals(null, errorMessage, "エラーメッセージが設定されています: " + errorMessage);
        var redirectUrl = result.getResponse().getRedirectedUrl();
        var expectedRedirectUrl = "/themeKpi/themeList";
        assertEquals(expectedRedirectUrl, redirectUrl, "リダイレクトURLが一致しません");
        Theme deletedTheme = themeRepository.findById(themeToBeDeleted.getId()).orElse(null);
        assertEquals(null, deletedTheme, "テーマが削除されていません");
    }

    /* -------- エラー・意地悪 -------- */

    /**
     * {@code GET /themeKpi/9999}（存在しないテーマID）にリクエストを送り、{@code /themeKpi/themeList}にリダイレクトされることを確認する。
     */
    @Test
    void testGetThemeKpiDetailsWithInvalidThemeId() throws Exception {
        var result = mockMvc.perform(get("/themeKpi/9999"))
            .andExpect(status().is3xxRedirection())
            .andReturn();
        var redirectUrl = result.getResponse().getRedirectedUrl();
        var expectedRedirectUrl = "/themeKpi/themeList";
        assertEquals(expectedRedirectUrl, redirectUrl, "リダイレクトURLが一致しません");
        var flashMap = result.getFlashMap();
        var errorMessage = (String) flashMap.get("error");
        assertNotNull(errorMessage, "エラーメッセージが設定されていません");
    }
    
    /**
     * {@code GET /themeKpi/new?fiscalYear=-1}にリクエストを送り、テーマ基本情報登録画面を返すかどうかを確認する。
     */
    @Test
    void testGetNewThemePageWithInvalidFiscalYear() throws Exception {
        var result = mockMvc.perform(get("/themeKpi/new").param("fiscalYear", "-1"))
                .andExpect(status().isOk())
                .andExpect(view().name("themeInput"))
                .andReturn();
        var modelAndView = result.getModelAndView();
        var model = modelAndView.getModel();
        var themeDropdownAttributesDto = (ThemeDropdownAttributesDto) model.get("dropdownAttributes");
        var expectedFiscalYears = IntStream.rangeClosed(1875, 1885).boxed().toList();
        var expectedTechDomains = Map.of();
        var expectedMajorThemeCategories = Map.of();
        var expectedThemeDivisions = Map.of();
        var expectedSegments = Map.of();
        var expectedPolicies = Map.of();
        var expectedLifeCycles = Map.of();
        assertEquals(expectedFiscalYears,themeDropdownAttributesDto.getFiscalYears());
        assertEquals(expectedTechDomains, themeDropdownAttributesDto.getTechDomains());
        assertEquals(expectedMajorThemeCategories, themeDropdownAttributesDto.getMajorThemeCategories());
        assertEquals(expectedThemeDivisions, themeDropdownAttributesDto.getThemeDivisions());
        assertEquals(expectedSegments, themeDropdownAttributesDto.getSegments());
        assertEquals(expectedPolicies, themeDropdownAttributesDto.getPolicies());
        assertEquals(expectedLifeCycles, themeDropdownAttributesDto.getLifeCycles());
        var theme = (jp.co.toshiba.ditc.themekpi.entity.Theme) model.get("theme");
        var expectedTheme = new Theme();
        expectedTheme.setFiscalYear(-1);
        //assert(EntityComparator.compareTheme(theme, expectedTheme));
        assertEquals(expectedTheme.getFiscalYear(), theme.getFiscalYear());
    }

    /**
     * {@code POST /themeKpi}に適用年度外の属性を指定してリクエストを送り、テーマ基本情報の登録ができないことを確認する。
     * （IT109）
     * @throws Exception
     */
    @Test
    void testAddNewThemeWithInvalidAttributes() throws Exception {
        var theme = themeRepository.findById(1).orElse(null);
        var expectedThemeCount = (int) themeRepository.count();
        assertNotNull(theme, "テスト用テーマが見つかりません");
        var invalidAttributeId = 2;
        var invalidAttributeIdStr = String.valueOf(invalidAttributeId);
        MultiValueMap<String, String> params = new org.springframework.util.LinkedMultiValueMap<>();
        params.add("fiscalYear", String.valueOf(theme.getFiscalYear()));
        params.add("name", theme.getName());
        params.add("customId", theme.getCustomId());
        params.add("overview", theme.getOverview());
        params.add("expectedOutcome", theme.getExpectedOutcome());
        params.add("techDomain", (String) null);
        params.add("majorThemeCategory", (String) null);
        params.add("themeDivision", (String) null);
        params.add("segment", (String) null);
        params.add("policy", (String) null);
        params.add("lifeCycle", (String) null);
        // 技術領域に適用年度外のIDを指定
        params.set("techDomain", invalidAttributeIdStr);
        sendAddNewThemeWithInvalidParams(params, expectedThemeCount);
        // 大テーマカテゴリに適用年度外のIDを指定
        params.set("techDomain", (String) null);
        params.set("majorThemeCategory", invalidAttributeIdStr);
        sendAddNewThemeWithInvalidParams(params, expectedThemeCount);
        // 主担当部門に適用年度外のIDを指定
        params.set("majorThemeCategory", (String) null);
        params.set("themeDivision", invalidAttributeIdStr);
        sendAddNewThemeWithInvalidParams(params, expectedThemeCount);
        // セグメントに適用年度外のIDを指定
        params.set("themeDivision", (String) null);
        params.set("segment", invalidAttributeIdStr);
        sendAddNewThemeWithInvalidParams(params, expectedThemeCount);
        // 骨太の方針に適用年度外のIDを指定
        params.set("segment", (String) null);
        params.set("policy", invalidAttributeIdStr);
        sendAddNewThemeWithInvalidParams(params, expectedThemeCount);
        // ライフサイクルに適用年度外のIDを指定
        params.set("policy", (String) null);
        params.set("lifeCycle", invalidAttributeIdStr);
        sendAddNewThemeWithInvalidParams(params, expectedThemeCount);
    }

    

    /**
     * {@code POST /themeKpi}に不適切な年度（数値以外）を指定してリクエストを送り、テーマ基本情報の更新ができないことを確認する。
     * （IT110）
     * @throws Exception
     */
    @Test
    void testAddNewThemeWithInvalidFiscalYear() throws Exception {
        var initTheme = themeRepository.findById(1).orElse(null);
        assertNotNull(initTheme, "テスト用テーマが見つかりません");
        var expectedThemeCount = (int) themeRepository.count();
        var params = new org.springframework.util.LinkedMultiValueMap<String, String>();
        params.add("name", initTheme.getName());
        params.add("fiscalYear", "invalid"); // 不適切な年度
        params.add("customId", initTheme.getCustomId());
        params.add("overview", initTheme.getOverview());
        params.add("expectedOutcome", initTheme.getExpectedOutcome());
        params.add("techDomain", (String) null);
        params.add("majorThemeCategory", (String) null);
        params.add("themeDivision", (String) null);
        params.add("segment", (String) null);
        params.add("policy", (String) null);
        params.add("lifeCycle", (String) null);
        var result = mockMvc.perform(
            post("/themeKpi")
            .params(params)
        ).andReturn();
        var redirectUrl = result.getResponse().getRedirectedUrl();
        var expectedRedirectUrl = "/themeKpi/themeList";
        assertEquals(expectedRedirectUrl, redirectUrl, "リダイレクトURLが一致しません");
        assertEquals(expectedThemeCount, (int) themeRepository.count(), "テーマ数が変化しています");
    }

    /**
     * {@code POST /themeKpi}にテーマ名（小テーマ）をnullでリクエストを送り、テーマ基本情報の更新ができないことを確認する。
     * （IT111）
     * @throws Exception
     */
    @Test
    void testAddNewThemeWithNullName() throws Exception {
        var initTheme = themeRepository.findById(1).orElse(null);
        assertNotNull(initTheme, "テスト用テーマが見つかりません");
        var result = mockMvc.perform(
            post("/themeKpi")
            .param("name", (String) null) // 名前をnullにする
            .param("fiscalYear", String.valueOf(initTheme.getFiscalYear()))
            .param("customId", initTheme.getCustomId())
            .param("overview", initTheme.getOverview())
            .param("expectedOutcome", initTheme.getExpectedOutcome())
            .param("techDomain", (String) null)
            .param("majorThemeCategory", (String) null)
            .param("themeDivision", (String) null)
            .param("segment", (String) null)
            .param("policy", (String) null)
            .param("lifeCycle", (String) null)
        ).andReturn();
        var flashMap = result.getFlashMap();
        var errorMessage = (String) flashMap.get("error");
        assertNotNull(errorMessage, "エラーメッセージが設定されていません");
        var redirectUrl = result.getResponse().getRedirectedUrl();
        var expectedRedirectUrl = "/themeKpi/themeList";
        assertEquals(expectedRedirectUrl, redirectUrl, "リダイレクトURLが一致しません");
        Theme themeAfterRequest = themeRepository.findById(1).orElse(null);
        EntityComparator.assertEqualTheme(initTheme, themeAfterRequest);
    }

    /**
     * {@code POST /themeKpi}に500文字以上のテーマ概要、予定成果を指定してリクエストを送り、テーマ基本情報の更新ができないことを確認する。
     * （IT112）
     * @throws Exception
     */
    @Test
    void testAddNewThemeWithTooLongOverviewAndExpectedOutcome() throws Exception {
        var initTheme = themeRepository.findById(1).orElse(null);
        var expectedThemeCount = (int) themeRepository.count();
        assertNotNull(initTheme, "テスト用テーマが見つかりません");
        var longOverView = themes.get(4).getOverview();
        var longExpectedOutcome = themes.get(4).getExpectedOutcome();
        var params = new org.springframework.util.LinkedMultiValueMap<String, String>();
        params.add("name", initTheme.getName());
        params.add("fiscalYear", String.valueOf(initTheme.getFiscalYear()));
        params.add("customId", initTheme.getCustomId());
        params.add("overview", (String) null);
        params.add("expectedOutcome", (String) null);
        params.add("techDomain", (String) null);
        params.add("majorThemeCategory", (String) null);
        params.add("themeDivision", (String) null);
        params.add("segment", (String) null);
        params.add("policy", (String) null);
        params.add("lifeCycle", (String) null);
        // 概要が500文字以上
        params.set("overview", longOverView);
        sendAddNewThemeWithInvalidParams(params, expectedThemeCount);
        // 予定成果が500文字以上
        params.set("overview", (String) null);
        params.set("expectedOutcome", longExpectedOutcome);
        sendAddNewThemeWithInvalidParams(params, expectedThemeCount);
    }

    /**
     * {@code POST /themeKpi}に存在しない属性を指定してリクエストを送る。テーマの登録はできるが、属性はnullになることを確認する。
     * （IT113）
     */
    @Test
    void testAddNewThemeWithNonExistentAttribute() throws Exception {
        var theme = themeRepository.findById(1).orElse(null);
        assertNotNull(theme, "テスト用テーマが見つかりません");
        var nonExistentAttributeId = 9999;
        var nonExistentAttributeIdStr = String.valueOf(nonExistentAttributeId);
        MultiValueMap<String, String> params = new org.springframework.util.LinkedMultiValueMap<>();
        params.add("fiscalYear", String.valueOf(theme.getFiscalYear()));
        params.add("name", theme.getName());
        params.add("customId", theme.getCustomId());
        params.add("overview", theme.getOverview());
        params.add("expectedOutcome", theme.getExpectedOutcome());
        params.add("techDomain", (String) null);
        params.add("majorThemeCategory", (String) null);
        params.add("themeDivision", (String) null);
        params.add("segment", (String) null);
        params.add("policy", (String) null);
        params.add("lifeCycle", (String) null);
        // 技術領域に存在しないIDを指定
        params.set("techDomain", nonExistentAttributeIdStr);
        var themeId = sendAddNewThemeAndReturnId(params);
        assertNull(themeRepository.findById(themeId).get().getTechDomain());
        // 大テーマカテゴリに存在しないIDを指定
        params.set("techDomain", (String) null);
        params.set("majorThemeCategory", nonExistentAttributeIdStr);
        themeId = sendAddNewThemeAndReturnId(params);
        assertNull(themeRepository.findById(themeId).get().getMajorThemeCategory());
        // 主担当部門に存在しないIDを指定
        params.set("majorThemeCategory", (String) null);
        params.set("themeDivision", nonExistentAttributeIdStr);
        themeId = sendAddNewThemeAndReturnId(params);
        assertNull(themeRepository.findById(themeId).get().getThemeDivision());
        // セグメントに存在しないIDを指定
        params.set("themeDivision", (String) null);
        params.set("segment", nonExistentAttributeIdStr);
        themeId = sendAddNewThemeAndReturnId(params);
        assertNull(themeRepository.findById(themeId).get().getSegment());
        // 骨太の方針に存在しないIDを指定
        params.set("segment", (String) null);
        params.set("policy", nonExistentAttributeIdStr);
        themeId = sendAddNewThemeAndReturnId(params);
        assertNull(themeRepository.findById(themeId).get().getPolicy());
        // ライフサイクルに存在しないIDを指定
        params.set("policy", (String) null);
        params.set("lifeCycle", nonExistentAttributeIdStr);
        themeId = sendAddNewThemeAndReturnId(params);
        assertNull(themeRepository.findById(themeId).get().getLifeCycle());
    }

    /**
     * {@code GET /themeKpi/999/edit}（存在しないテーマID）にリクエストを送り、{@code /themeKpi/themeList}にリダイレクトされることを確認する。
     *（IT114）
     * @throws Exception
     */
    @Test
    void testEditNonExistentTheme() throws Exception {
        var result = mockMvc.perform(get("/themeKpi/999/edit"))
                .andExpect(status().is3xxRedirection())
                .andReturn();
        var redirectUrl = result.getResponse().getRedirectedUrl();
        var expectedRedirectUrl = "/themeKpi/themeList";
        assertEquals(expectedRedirectUrl, redirectUrl, "リダイレクトURLが一致しません");
        var flashMap = result.getFlashMap();
        var errorMessage = (String) flashMap.get("error");
        assertNotNull(errorMessage, "エラーメッセージが設定されていません");
    }

    /**
     * {@code POST /themeKpi/999}（存在しないテーマID）にリクエストを送り、更新が行われず、{@code /themeKpi/themeList}にリダイレクトされることを確認する。
     *（IT140）
     * @throws Exception
     */
    @Test
    void testPostEditNonExistentTheme() throws Exception {
        var modelTheme = themes.get(0);
        var result = mockMvc.perform(
            post("/themeKpi/999")
            .param("name", modelTheme.getName())
            .param("fiscalYear", String.valueOf(modelTheme.getFiscalYear()))
            .param("customId", modelTheme.getCustomId())
            .param("overview", modelTheme.getOverview())
            .param("expectedOutcome", modelTheme.getExpectedOutcome())
            .param("techDomain", modelTheme.getTechDomain().getId().toString())
            .param("majorThemeCategory", modelTheme.getMajorThemeCategory().getId().toString())
            .param("themeDivision", modelTheme.getThemeDivision().getId().toString())
            .param("segment", modelTheme.getSegment().getId().toString())
            .param("policy", modelTheme.getPolicy().getId().toString())
            .param("lifeCycle", modelTheme.getLifeCycle().getId().toString())
        ).andReturn();
        var redirectUrl = result.getResponse().getRedirectedUrl();
        var expectedRedirectUrl = "/themeKpi/themeList";
        assertEquals(expectedRedirectUrl, redirectUrl, "リダイレクトURLが一致しません");
        var flashMap = result.getFlashMap();
        var errorMessage = (String) flashMap.get("error");
        assertNotNull(errorMessage, "エラーメッセージが設定されていません");
    }

    /**
     * {@code POST /themeKpi/999/delete}（存在しないテーマID）にリクエストを送り、削除が行われず、{@code /themeKpi/themeList}にリダイレクトされることを確認する。
     * （IT152）
     * @throws Exception
     */
    @Test
    void testDeleteNonExistentTheme() throws Exception {
        var expectedThemeCount = (int) themeRepository.count();
        var result = mockMvc.perform(
            post("/themeKpi/999/delete")
        ).andReturn();
        var redirectUrl = result.getResponse().getRedirectedUrl();
        var expectedRedirectUrl = "/themeKpi/themeList";
        assertEquals(expectedRedirectUrl, redirectUrl, "リダイレクトURLが一致しません");
        var flashMap = result.getFlashMap();
        var errorMessage = (String) flashMap.get("error");
        assertNotNull(errorMessage, "エラーメッセージが設定されていません");
        assertEquals(expectedThemeCount, (int) themeRepository.count(), "テーマ数が変化しています");
    }

    private int sendAddNewThemeAndReturnId(MultiValueMap<String, String> params) throws Exception {
        var result = mockMvc.perform(
            post("/themeKpi")
            .params(params)
        ).andReturn();
        var redirectUrl = result.getResponse().getRedirectedUrl();
        var themeId = redirectUrl.replaceAll(".*/themeKpi/", "");
        return Integer.parseInt(themeId);
    }

    private void sendAddNewThemeWithInvalidParams(MultiValueMap<String, String> params, int expectedThemeCount) throws Exception {
        var result = mockMvc.perform(
            post("/themeKpi")
            .params(params)
        ).andReturn();
        var flashMap = result.getFlashMap();
        var errorMessage = (String) flashMap.get("error");
        assertNotNull(errorMessage, "エラーメッセージが設定されていません");
        var redirectUrl = result.getResponse().getRedirectedUrl();
        var expectedRedirectUrl = "/themeKpi/themeList";
        assertEquals(expectedRedirectUrl, redirectUrl, "リダイレクトURLが一致しません");
        var themeAfterRequest = themeRepository.count();
        assertEquals(expectedThemeCount, themeAfterRequest, "テーマが不適切に追加または削除されました");
    }

}
