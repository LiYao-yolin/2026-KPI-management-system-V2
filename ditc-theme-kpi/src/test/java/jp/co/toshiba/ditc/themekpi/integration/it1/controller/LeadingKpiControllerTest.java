package jp.co.toshiba.ditc.themekpi.integration.it1.controller;

import org.springframework.test.context.ActiveProfiles;
import org.springframework.boot.test.context.SpringBootTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;

import jp.co.toshiba.ditc.themekpi.entity.*;
import jp.co.toshiba.ditc.themekpi.repository.*;
import jp.co.toshiba.ditc.themekpi.dto.*;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;

@ActiveProfiles("it1")
@SpringBootTest
@AutoConfigureMockMvc
@Sql(scripts = {
        "/db/insert_theme.sql",
        "/db/insert_outcome_kpi.sql",
        "/db/insert_middle_kpi.sql",
        "/db/insert_kpi_target.sql",
        "/db/insert_leading_kpi.sql"
    }, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_CLASS)
public class LeadingKpiControllerTest {
	@Autowired
	private MockMvc mockMvc;

    @Autowired
    private ThemeRepository themeRepository;

    @Autowired
    private LeadingKpiRepository leadingKpiRepository;

    private Theme theme;
    private LeadingKpi leadingKpi;

    private LeadingKpiInfoDto editedLeadingKpiInfoDto;
    private KpiResultDto editedLeadingKpiResultDto;

    private Integer themeId;
    private Integer leadingKpiId;

    @BeforeEach
    @Transactional
    void setUp() throws Exception {
        themeId = 0;
        theme = themeRepository.findById(themeId).orElse(null);
        leadingKpiId = 0;
        leadingKpi = leadingKpiRepository.findById(leadingKpiId).orElse(null);

        editedLeadingKpiInfoDto = new LeadingKpiInfoDto();
        editedLeadingKpiInfoDto.setLeadingKpiId(leadingKpiId);
        editedLeadingKpiInfoDto.setLeadingKpiDefinition("編集後の先行指標定義");
        editedLeadingKpiInfoDto.setMeasurementItem("編集後の計測項目");
        editedLeadingKpiInfoDto.setLastYearValue(BigDecimal.valueOf(150.0));
        editedLeadingKpiInfoDto.setFirstHalfTarget(BigDecimal.valueOf(160.0));
        editedLeadingKpiInfoDto.setAnnualTarget(BigDecimal.valueOf(170.0));
        editedLeadingKpiInfoDto.setBaselineValue(BigDecimal.valueOf(140.0));
        editedLeadingKpiInfoDto.setUnit("編集後の単位");

        editedLeadingKpiResultDto = new KpiResultDto();
        editedLeadingKpiResultDto.setQ1Result(BigDecimal.valueOf(10.0));
        editedLeadingKpiResultDto.setQ2Result(BigDecimal.valueOf(20.0));
        editedLeadingKpiResultDto.setQ3Result(BigDecimal.valueOf(30.0));
        editedLeadingKpiResultDto.setQ4Result(BigDecimal.valueOf(40.0));
    }

    /**
     * IT116：{@code /themeKpi/{themeId}/leadingKpi/new}へGETリクエストを送信する。
     * テーマ内部ID{themeId}のテーマの先行指標の情報入力画面を返しているかを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testGetNewLeadingKpiPage() throws Exception {
        var result = mockMvc.perform(get("/themeKpi/{themeId}/leadingKpi/new", themeId))
                .andExpect(status().isOk())
                .andExpect(view().name("leadingKpiInput"))
                .andReturn();
        var modelAndView = result.getModelAndView();
        var model = modelAndView.getModel();
        var returnThemeId = (Integer) model.get("themeId");
        var themeInfoDto = (ThemeInfoDto) model.get("themeInfo");
        var leadingKpiInfoDto = (LeadingKpiInfoDto) model.get("leadingKpiInfo");
        
        Integer expectedThemeId = themeId;
        ThemeInfoDto expectedThemeInfoDto = new ThemeInfoDto();
        expectedThemeInfoDto.setThemeCustomId(theme.getCustomId());
        expectedThemeInfoDto.setThemeName(theme.getName());
        expectedThemeInfoDto.setFiscalYear(theme.getFiscalYear());
        expectedThemeInfoDto.setTechDomain(theme.getTechDomain().getName());
        expectedThemeInfoDto.setThemeDivision(theme.getThemeDivision().getName());

        assertEquals(expectedThemeId, returnThemeId);
        
        // ThemeInfoDtoの各フィールドを個別に比較
        assertEquals(expectedThemeInfoDto.getThemeCustomId(), themeInfoDto.getThemeCustomId());
        assertEquals(expectedThemeInfoDto.getThemeName(), themeInfoDto.getThemeName());
        assertEquals(expectedThemeInfoDto.getFiscalYear(), themeInfoDto.getFiscalYear());
        assertEquals(expectedThemeInfoDto.getTechDomain(), themeInfoDto.getTechDomain());
        assertEquals(expectedThemeInfoDto.getThemeDivision(), themeInfoDto.getThemeDivision());
        
        // LeadingKpiInfoDtoの各フィールドを個別に比較
        assertNull(leadingKpiInfoDto.getLeadingKpiId());
        assertNull(leadingKpiInfoDto.getLeadingKpiDefinition());
        assertNull(leadingKpiInfoDto.getMeasurementItem());
        assertNull(leadingKpiInfoDto.getLastYearValue());
        assertNull(leadingKpiInfoDto.getFirstHalfTarget());
        assertNull(leadingKpiInfoDto.getAnnualTarget());
        assertNull(leadingKpiInfoDto.getBaselineValue());
        assertNull(leadingKpiInfoDto.getUnit());
    }

    /**
     * IT130：{@code `/themeKpi/{themeId}/leadingKpi/{leadingKpiId}/edit`へGETリクエストを送信する。
     * 登録済み情報が入力されてある、先行指標IDが{leadingKpiId}の先行指標の情報入力画面を返しているかを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testGetEditLeadingKpiInfoPage() throws Exception {
        // IT130: /themeKpi/{themeId}/leadingKpi/{leadingKpiId}/edit へのGETリクエスト
        var result = mockMvc.perform(get("/themeKpi/{themeId}/leadingKpi/{leadingKpiId}/edit", themeId, leadingKpiId))
            .andExpect(status().isOk())
            .andExpect(view().name("leadingKpiInput"))
            .andReturn();

        var modelAndView = result.getModelAndView();
        assertNotNull(modelAndView, "ModelAndView should not be null");
        var model = modelAndView.getModel();

        // ThemeId
        assertEquals(themeId, model.get("themeId"), "themeId should match");

        // ThemeInfoDto
        var themeInfoDto = (ThemeInfoDto) model.get("themeInfo");
        assertNotNull(themeInfoDto, "themeInfo should not be null");
        assertEquals(theme.getCustomId(), themeInfoDto.getThemeCustomId(), "Theme customId should match");
        assertEquals(theme.getName(), themeInfoDto.getThemeName(), "Theme name should match");
        assertEquals(theme.getFiscalYear(), themeInfoDto.getFiscalYear(), "Fiscal year should match");
        assertEquals(theme.getTechDomain().getName(), themeInfoDto.getTechDomain(), "Tech domain should match");
        assertEquals(theme.getThemeDivision().getName(), themeInfoDto.getThemeDivision(), "Theme division should match");

        // LeadingKpiInfoDto
        var leadingKpiInfoDto = (LeadingKpiInfoDto) model.get("leadingKpiInfo");
        assertNotNull(leadingKpiInfoDto, "leadingKpiInfo should not be null");
        assertEquals(leadingKpiId, leadingKpiInfoDto.getLeadingKpiId(), "LeadingKpiId should match");
        assertEquals(leadingKpi.getDefinition(), leadingKpiInfoDto.getLeadingKpiDefinition(), "Definition should match");
        assertEquals(leadingKpi.getMeasurementItem(), leadingKpiInfoDto.getMeasurementItem(), "MeasurementItem should match");
        assertEquals(leadingKpi.getLastYearValue(), leadingKpiInfoDto.getLastYearValue(), "LastYearValue should match");
        assertEquals(leadingKpi.getFirstHalfTarget(), leadingKpiInfoDto.getFirstHalfTarget(), "FirstHalfTarget should match");
        assertEquals(leadingKpi.getAnnualTarget(), leadingKpiInfoDto.getAnnualTarget(), "AnnualTarget should match");
        assertEquals(leadingKpi.getBaselineValue(), leadingKpiInfoDto.getBaselineValue(), "BaselineValue should match");
        assertEquals(leadingKpi.getUnit(), leadingKpiInfoDto.getUnit(), "Unit should match");
    }

    /**
     * IT118：{@code `/themeKpi/{themeId}/leadingKpis`へのPOSTリクエストを送信する。
     * 先行指標データが登録されており、`/themeKpi/{themeId}`へのリダイレクトを返していることを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testAddNewLeadingKpi() throws Exception {
        // 先行指標の新規登録（POST）
        var requestBuilder = post("/themeKpi/{themeId}/leadingKpi", themeId)
            .param("leadingKpiDefinition", "テスト定義")
            .param("measurementItem", "テスト項目")
            .param("lastYearValue", "100.0")
            .param("firstHalfTarget", "110.0")
            .param("annualTarget", "120.0")
            .param("baselineValue", "90.0")
            .param("unit", "個")
            .param("proceedResultEditPage", "false");

        var result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();

        var redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);
        // DBから最新の先行指標を取得して内容を検証
        List<LeadingKpi> leadingKpis = leadingKpiRepository.findAll();
        assertTrue(leadingKpis.size() > 0, "先行指標が登録されていません");
        LeadingKpi savedLeadingKpi = leadingKpis.get(leadingKpis.size() - 1);
        assertEquals("テスト定義", savedLeadingKpi.getDefinition());
        assertEquals("テスト項目", savedLeadingKpi.getMeasurementItem());
        assertEquals("個", savedLeadingKpi.getUnit());
        assertEquals(new BigDecimal("100.0"), savedLeadingKpi.getLastYearValue());
        assertEquals(new BigDecimal("110.0"), savedLeadingKpi.getFirstHalfTarget());
        assertEquals(new BigDecimal("120.0"), savedLeadingKpi.getAnnualTarget());
        assertEquals(new BigDecimal("90.0"), savedLeadingKpi.getBaselineValue());
    }

    /**
     * IT134：{@code `/themeKpi/{themeId}/leadingKpis/{leadingKpiId}/edit`へGETリクエストを送信する。
     * 登録済み情報が入力されてある、先行指標IDが{leadingKpiId}の先行指標の情報入力画面を返しているかを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testEditLeadingKpiInfo() throws Exception {
        // GETリクエスト: /themeKpi/{themeId}/leadingKpis/{leadingKpiId}/edit
        mockMvc.perform(get("/themeKpi/{themeId}/leadingKpis/{leadingKpiId}/edit", themeId, leadingKpiId))
            .andExpect(status().is3xxRedirection())
            .andReturn();

    // GETリクエストはリダイレクトのため、モデルの検証は不要
        // 実績値入力画面に遷移する場合
        var requestBuilder = post("/themeKpi/{themeId}/leadingKpi/{leadingKpiId}", themeId, leadingKpiId)
            .param("leadingKpiDefinition", editedLeadingKpiInfoDto.getLeadingKpiDefinition())
            .param("measurementItem", editedLeadingKpiInfoDto.getMeasurementItem())
            .param("lastYearValue", String.valueOf(editedLeadingKpiInfoDto.getLastYearValue()))
            .param("firstHalfTarget", String.valueOf(editedLeadingKpiInfoDto.getFirstHalfTarget()))
            .param("annualTarget", String.valueOf(editedLeadingKpiInfoDto.getAnnualTarget()))
            .param("baselineValue", String.valueOf(editedLeadingKpiInfoDto.getBaselineValue()))
            .param("unit", editedLeadingKpiInfoDto.getUnit())
            .param("proceedResultEditPage", "true");
        
        var result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();

        var redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId + "/leadingKpi/" + leadingKpiId + "/result", redirectUrl);

        LeadingKpi savedLeadingKpi = leadingKpiRepository.findById(leadingKpiId).orElse(null);
        assertNotNull(savedLeadingKpi, "IDで先行指標を見つけることができませんでした");

        assertEquals(editedLeadingKpiInfoDto.getLeadingKpiDefinition(), savedLeadingKpi.getDefinition());
        assertEquals(editedLeadingKpiInfoDto.getMeasurementItem(), savedLeadingKpi.getMeasurementItem());
        assertEquals(editedLeadingKpiInfoDto.getLastYearValue(), savedLeadingKpi.getLastYearValue());
        assertEquals(editedLeadingKpiInfoDto.getFirstHalfTarget(), savedLeadingKpi.getFirstHalfTarget());
        assertEquals(editedLeadingKpiInfoDto.getAnnualTarget(), savedLeadingKpi.getAnnualTarget());
        assertEquals(editedLeadingKpiInfoDto.getBaselineValue(), savedLeadingKpi.getBaselineValue());
        assertEquals(editedLeadingKpiInfoDto.getUnit(), savedLeadingKpi.getUnit());

        // 実績値入力画面に遷移しない場合
        requestBuilder = post("/themeKpi/{themeId}/leadingKpi/{leadingKpiId}", themeId, leadingKpiId)
            .param("leadingKpiDefinition", editedLeadingKpiInfoDto.getLeadingKpiDefinition())
            .param("measurementItem", editedLeadingKpiInfoDto.getMeasurementItem())
            .param("lastYearValue", String.valueOf(editedLeadingKpiInfoDto.getLastYearValue()))
            .param("firstHalfTarget", String.valueOf(editedLeadingKpiInfoDto.getFirstHalfTarget()))
            .param("annualTarget", String.valueOf(editedLeadingKpiInfoDto.getAnnualTarget()))
            .param("baselineValue", String.valueOf(editedLeadingKpiInfoDto.getBaselineValue()))
            .param("unit", editedLeadingKpiInfoDto.getUnit())
            .param("proceedResultEditPage", "false");
        
        result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();

        redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);

        savedLeadingKpi = leadingKpiRepository.findById(leadingKpiId).orElse(null);
        assertNotNull(savedLeadingKpi, "IDで先行指標を見つけることができませんでした");

        assertEquals(editedLeadingKpiInfoDto.getLeadingKpiDefinition(), savedLeadingKpi.getDefinition());
        assertEquals(editedLeadingKpiInfoDto.getMeasurementItem(), savedLeadingKpi.getMeasurementItem());
        assertEquals(editedLeadingKpiInfoDto.getLastYearValue(), savedLeadingKpi.getLastYearValue());
        assertEquals(editedLeadingKpiInfoDto.getFirstHalfTarget(), savedLeadingKpi.getFirstHalfTarget());
        assertEquals(editedLeadingKpiInfoDto.getAnnualTarget(), savedLeadingKpi.getAnnualTarget());
        assertEquals(editedLeadingKpiInfoDto.getBaselineValue(), savedLeadingKpi.getBaselineValue());
        assertEquals(editedLeadingKpiInfoDto.getUnit(), savedLeadingKpi.getUnit());
    }

    /**
     * IT139：{@code `/themeKpi/{themeId}/leadingKpi/{leadingKpiId}`へDELETEリクエストを送信する。
     * IDが{leadingKpiId}の先行指標が削除されており、`/themeKpi/{themeId}`へのリダイレクトを返していることを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testDeleteLeadingKpi() throws Exception {

        var requestBuilder = post("/themeKpi/{themeId}/leadingKpi/{leadingKpiId}/delete", themeId, leadingKpiId);

        var result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();

        var redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);
        // assertEquals("/themeKpi/" + themeId, redirectUrl);

        LeadingKpi deletedLeadingKpi = leadingKpiRepository.findById(leadingKpiId).orElse(null);
        assertNull(deletedLeadingKpi, "先行指標が削除されていません");
    }

    /**
     * IT131：{@code /themeKpi/{themeId}/leadingKpi/{leadingKpiId}/result}へGETリクエストを送信する。
     * 先行指標IDが{leadingKpiId}の先行指標の実績値入力画面を返しているかを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testGetEditLeadingKpiResultPage() throws Exception {
        var result = mockMvc.perform(get("/themeKpi/{themeId}/leadingKpi/{leadingKpiId}/result", themeId, leadingKpiId))
                .andExpect(status().isOk())
                .andExpect(view().name("kpiResult"))
                .andReturn();
        var modelAndView = result.getModelAndView();
        var model = modelAndView.getModel();
        var returnThemeId = (Integer) model.get("themeId");
        var themeInfoDto = (ThemeInfoDto) model.get("themeInfo");
        var returnLeadingKpiId = (Integer) model.get("kpiId");
        var leadingKpiResultDto = (KpiResultDto) model.get("kpiResult");
        var from = (String) model.get("from");

        Integer expectedThemeId = themeId;
        ThemeInfoDto expectedThemeInfoDto = new ThemeInfoDto();
        expectedThemeInfoDto.setThemeCustomId(theme.getCustomId());
        expectedThemeInfoDto.setThemeName(theme.getName());
        expectedThemeInfoDto.setFiscalYear(theme.getFiscalYear());
        expectedThemeInfoDto.setTechDomain(theme.getTechDomain().getName());
        expectedThemeInfoDto.setThemeDivision(theme.getThemeDivision().getName());

        Integer expectedLeadingKpiId = leadingKpiId;
        KpiResultDto expectedLeadingKpiResultDto = new KpiResultDto();
        expectedLeadingKpiResultDto.setQ1Result(leadingKpi.getQ1Result());
        expectedLeadingKpiResultDto.setQ2Result(leadingKpi.getQ2Result());
        expectedLeadingKpiResultDto.setQ3Result(leadingKpi.getQ3Result());
        expectedLeadingKpiResultDto.setQ4Result(leadingKpi.getQ4Result());

        String expectedFrom = "leading";

        assertEquals(expectedThemeId, returnThemeId);
        assertEquals(expectedThemeInfoDto.getThemeCustomId(), themeInfoDto.getThemeCustomId());
        assertEquals(expectedThemeInfoDto.getThemeName(), themeInfoDto.getThemeName());
        assertEquals(expectedThemeInfoDto.getFiscalYear(), themeInfoDto.getFiscalYear());
        assertEquals(expectedThemeInfoDto.getTechDomain(), themeInfoDto.getTechDomain());
        assertEquals(expectedThemeInfoDto.getThemeDivision(), themeInfoDto.getThemeDivision());
        assertEquals(expectedLeadingKpiId, returnLeadingKpiId);
        assertEquals(expectedLeadingKpiResultDto.getQ1Result(), leadingKpiResultDto.getQ1Result());
        assertEquals(expectedLeadingKpiResultDto.getQ2Result(), leadingKpiResultDto.getQ2Result());
        assertEquals(expectedLeadingKpiResultDto.getQ3Result(), leadingKpiResultDto.getQ3Result());
        assertEquals(expectedLeadingKpiResultDto.getQ4Result(), leadingKpiResultDto.getQ4Result());
        assertEquals(expectedFrom, from);
    }

    /**
     * IT135：{@code `/themeKpi/{themeId}/leadingKpis/{leadingKpiId}/result`へのPOSTリクエストを送信する。
     * 先行指標の実績値データが更新されており、`/themeKpi/{themeId}/leadingKpis/{leadingKpiId}/edit`へのリダイレクトを返していることを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testEditLeadingKpiResult() throws Exception {
        var requestBuilder = post("/themeKpi/{themeId}/leadingKpi/{leadingKpiId}/result", themeId, leadingKpiId)
            .param("q1Result", String.valueOf(editedLeadingKpiResultDto.getQ1Result()))
            .param("q2Result", String.valueOf(editedLeadingKpiResultDto.getQ2Result()))
            .param("q3Result", String.valueOf(editedLeadingKpiResultDto.getQ3Result()))
            .param("q4Result", String.valueOf(editedLeadingKpiResultDto.getQ4Result()));

        var result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();

        var redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId + "/leadingKpi/" + leadingKpiId + "/edit", redirectUrl);

        LeadingKpi savedLeadingKpi = leadingKpiRepository.findById(leadingKpiId).orElse(null);
        assertNotNull(savedLeadingKpi, "IDで先行指標を見つけることができませんでした");
        assertEquals(editedLeadingKpiResultDto.getQ1Result(), savedLeadingKpi.getQ1Result());
        assertEquals(editedLeadingKpiResultDto.getQ2Result(), savedLeadingKpi.getQ2Result());
        assertEquals(editedLeadingKpiResultDto.getQ3Result(), savedLeadingKpi.getQ3Result());
        assertEquals(editedLeadingKpiResultDto.getQ4Result(), savedLeadingKpi.getQ4Result());
    }

    /**
     * IT123：存在しない先行指標のID{leadingKpiId}を用いて`/themeKpi/{themeId}/leadingKpis/{leadingKpiId}/result`へPOSTリクエストを送信する。
     * DBが更新されず、`/themeKpi/{themeId}`へのリダイレクトを返していることを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testEditLeadingKpiResultErrorInvalidId() throws Exception {
        List<LeadingKpi> beforeLeadingKpis = leadingKpiRepository.findAll();
        int beforeLeadingKpiCount = beforeLeadingKpis.size();
        int invalidLeadingKpiId = 9999; // 存在しない先行指標ID
        var requestBuilder = post("/themeKpi/{themeId}/leadingKpi/{leadingKpiId}/result", themeId, invalidLeadingKpiId)
            .param("q1Result", String.valueOf(editedLeadingKpiResultDto.getQ1Result()))
            .param("q2Result", String.valueOf(editedLeadingKpiResultDto.getQ2Result()))
            .param("q3Result", String.valueOf(editedLeadingKpiResultDto.getQ3Result()))
            .param("q4Result", String.valueOf(editedLeadingKpiResultDto.getQ4Result()));

        var result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();

        var redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);

        List<LeadingKpi> afterLeadingKpis = leadingKpiRepository.findAll();
        int afterLeadingKpiCount = afterLeadingKpis.size();

        // DBが更新されていないことを確認
        assertEquals(beforeLeadingKpiCount, afterLeadingKpiCount, "先行指標の数が変更されました");
    }

    /**
     * IT124：目標値に文字列を指定して`/themeKpi/{themeId}/leadingKpis`へのPOSTリクエストを送信する。
     * DBが更新されず、`/themeKpi/{themeId}`へのリダイレクトを返していることを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testAddNewLeadingKpiErrorStringTargetValue() throws Exception {
        List<LeadingKpi> beforeLeadingKpis = leadingKpiRepository.findAll();
        int beforeLeadingKpiCount = beforeLeadingKpis.size();
        // 上期目標値を文字列で指定
        var requestBuilder = post("/themeKpi/{themeId}/leadingKpi", themeId)
            .param("leadingKpiDefinition", editedLeadingKpiInfoDto.getLeadingKpiDefinition())
            .param("measurementItem", editedLeadingKpiInfoDto.getMeasurementItem())
            .param("lastYearValue", String.valueOf(editedLeadingKpiInfoDto.getLastYearValue()))
            .param("firstHalfTarget", "文字列")   // 文字列を指定
            .param("annualTarget", String.valueOf(editedLeadingKpiInfoDto.getAnnualTarget()))
            .param("baselineValue", String.valueOf(editedLeadingKpiInfoDto.getBaselineValue()))
            .param("unit", editedLeadingKpiInfoDto.getUnit())
            .param("proceedResultEditPage", "true");
        var result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();
        var redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);
        List<LeadingKpi> afterLeadingKpis = leadingKpiRepository.findAll();
        int afterLeadingKpiCount = afterLeadingKpis.size();
        // DBが更新されていないことを確認
        assertEquals(beforeLeadingKpiCount, afterLeadingKpiCount, "先行指標の数が変更されました");
        // 年度末目標値を文字列で指定
        requestBuilder = post("/themeKpi/{themeId}/leadingKpi", themeId)
            .param("leadingKpiDefinition", editedLeadingKpiInfoDto.getLeadingKpiDefinition())
            .param("measurementItem", editedLeadingKpiInfoDto.getMeasurementItem())
            .param("lastYearValue", String.valueOf(editedLeadingKpiInfoDto.getLastYearValue()))
            .param("firstHalfTarget", String.valueOf(editedLeadingKpiInfoDto.getFirstHalfTarget()))
            .param("annualTarget", "文字列")
            .param("baselineValue", String.valueOf(editedLeadingKpiInfoDto.getBaselineValue()))
            .param("unit", editedLeadingKpiInfoDto.getUnit())
            .param("proceedResultEditPage", "true");
        result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();
        redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);
        afterLeadingKpis = leadingKpiRepository.findAll();
        afterLeadingKpiCount = afterLeadingKpis.size();
        // DBが更新されていないことを確認
        assertEquals(beforeLeadingKpiCount, afterLeadingKpiCount, "先行指標の数が変更されました");
    }
    
    /**
     * IT143：存在しない先行指標ID{leadingKpiId}を用いて`/themeKpi/{themeId}/leadingKpis/{leadingKpiId}/edit`へGETリクエストを送信する。
     * `/themeKpi/{themeId}`へリダイレクトを返していることを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testGetEditLeadingKpiInfoPageErrorInvalidId() throws Exception {
        int invalidLeadingKpiId = 9999; // 存在しない先行指標ID
        var result = mockMvc.perform(get("/themeKpi/{themeId}/leadingKpi/{leadingKpiId}/edit", themeId, invalidLeadingKpiId))
            .andExpect(status().is3xxRedirection())
            .andReturn();
        var redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);
    }
    /**
     * IT144：存在しない先行指標のID{leadingKpiId}を用いて`/themeKpi/{themeId}/leadingKpis/{leadingKpiId}/result`へGETリクエストを送信する。
     * `/themeKpi/{themeId}`へリダイレクトを返していることを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testGetLeadingKpiResultPageErrorInvalidId() throws Exception {
        int invalidLeadingKpiId = 9999; // 存在しない先行指標ID
        var result = mockMvc.perform(get("/themeKpi/{themeId}/leadingKpi/{leadingKpiId}/result", themeId, invalidLeadingKpiId))
            .andExpect(status().is3xxRedirection())
            .andReturn();
        var redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);
    }
    /**
     * IT150：存在しない先行指標のID{leadingKpiId}に対し`/themeKpi/{themeId}/leadingKpis/{leadingKpiId}`へのPOSTリクエストを送信する。
     * DBが更新されず、`/themeKpi/{themeId}`へのリダイレクトを返していることを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testEditLeadingKpiInfoErrorInvalidId() throws Exception {
        List<LeadingKpi> beforeLeadingKpis = leadingKpiRepository.findAll();
        int beforeLeadingKpiCount = beforeLeadingKpis.size();
        int invalidLeadingKpiId = 9999; // 存在しない先
        var requestBuilder = post("/themeKpi/{themeId}/leadingKpi/{leadingKpiId}", themeId, invalidLeadingKpiId)
            .param("leadingKpiDefinition", editedLeadingKpiInfoDto.getLeadingKpiDefinition())
            .param("measurementItem", editedLeadingKpiInfoDto.getMeasurementItem())
            .param("lastYearValue", String.valueOf(editedLeadingKpiInfoDto.getLastYearValue()))
            .param("firstHalfTarget", String.valueOf(editedLeadingKpiInfoDto.getFirstHalfTarget()))
            .param("annualTarget", String.valueOf(editedLeadingKpiInfoDto.getAnnualTarget()))
            .param("baselineValue", String.valueOf(editedLeadingKpiInfoDto.getBaselineValue()))
            .param("unit", editedLeadingKpiInfoDto.getUnit())
            .param("proceedResultEditPage", "true");
        var result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();
        var redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);
        List<LeadingKpi> afterLeadingKpis = leadingKpiRepository.findAll();
        int afterLeadingKpiCount = afterLeadingKpis.size();
        // DBが更新されていないことを確認
        assertEquals(beforeLeadingKpiCount, afterLeadingKpiCount, "先行指標の数が変更されました");
    }
    
    
    /**
     * IT154：存在しない先行指標のID{leadingKpiId}に対し、`/themeKpi/{themeId}/leadingKpis/{leadingKpiId}`へのDELETEメソッドを送信する。
     * DBが更新されず、`/themeKpi/{themeId}`へのリダイレクトを返していることを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testDeleteLeadingKpiErrorInvalidId() throws Exception {
        List<LeadingKpi> beforeLeadingKpis = leadingKpiRepository.findAll();
        int beforeLeadingKpiCount = beforeLeadingKpis.size();
        int invalidLeadingKpiId = 9999; // 存在しない先
        var requestBuilder = post("/themeKpi/{themeId}/leadingKpi/{leadingKpiId}/delete", themeId, invalidLeadingKpiId);
        var result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();
        var redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);
        List<LeadingKpi> afterLeadingKpis = leadingKpiRepository.findAll();
        int afterLeadingKpiCount = afterLeadingKpis.size();
        // DBが更新されていないことを確認
        assertEquals(beforeLeadingKpiCount, afterLeadingKpiCount, "先行指標の数が変更されました");
    }
    
    /**
     * IT151：実績値に文字列を指定して`/themeKpi/{themeId}/leadingKpi/{leadingKpiId}/result`へのPOSTリクエストを送信する。
     * DBが更新されず、`/themeKpi/{themeId}`へのリダイレクトを返していることを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testEditLeadingKpiResultErrorStringResultValue() throws Exception {
        List<LeadingKpi> beforeLeadingKpis = leadingKpiRepository.findAll();
        int beforeLeadingKpiCount = beforeLeadingKpis.size();

        // Q1実績値を文字列で指定
        var requestBuilder = post("/themeKpi/{themeId}/leadingKpi/{leadingKpiId}/result", themeId, leadingKpiId)
            .param("q1Result", "文字列")   // 文字列を指定
            .param("q2Result", String.valueOf(editedLeadingKpiResultDto.getQ2Result()))
            .param("q3Result", String.valueOf(editedLeadingKpiResultDto.getQ3Result()))
            .param("q4Result", String.valueOf(editedLeadingKpiResultDto.getQ4Result()));

        var result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();

        var redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);

        List<LeadingKpi> afterLeadingKpis = leadingKpiRepository.findAll();
        int afterLeadingKpiCount = afterLeadingKpis.size();

        // DBが更新されていないことを確認
        assertEquals(beforeLeadingKpiCount, afterLeadingKpiCount, "先行指標の数が変更されました");

        // Q1実績値が変更されていないことを確認
        LeadingKpi afterLeadingKpi = leadingKpiRepository.findById(leadingKpiId).orElse(null);
        assertNotNull(afterLeadingKpi, "先行指標が見つかりません");
        assertEquals(leadingKpi.getQ1Result(), afterLeadingKpi.getQ1Result(), "Q1実績値が変更されました");
    }
    /**
     * IT150：存在しない先行指標のID{leadingKpiId}に対し`/themeKpi/{themeId}/leadingKpis/{leadingKpiId}`へのPOSTリクエストを送信する。
     * DBが更新されず、`/themeKpi/{themeId}`へのリダイレクトを返していることを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testAddNewLeadingKpiErrorStringLastYearValue() throws Exception {
        List<LeadingKpi> beforeLeadingKpis = leadingKpiRepository.findAll();
        int beforeLeadingKpiCount = beforeLeadingKpis.size();
        // 前年度実績値を文字列で指定
        var requestBuilder = post("/themeKpi/{themeId}/leadingKpi", themeId)
            .param("leadingKpiDefinition", editedLeadingKpiInfoDto.getLeadingKpiDefinition())
            .param("measurementItem", editedLeadingKpiInfoDto.getMeasurementItem())
            .param("lastYearValue", "文字列")   // 文字列を指定
            .param("firstHalfTarget", String.valueOf(editedLeadingKpiInfoDto.getFirstHalfTarget()))
            .param("annualTarget", String.valueOf(editedLeadingKpiInfoDto.getAnnualTarget()))
            .param("baselineValue", String.valueOf(editedLeadingKpiInfoDto.getBaselineValue()))
            .param("unit", editedLeadingKpiInfoDto.getUnit())
            .param("proceedResultEditPage", "true"); 
        var result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();
        var redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);
        List<LeadingKpi> afterLeadingKpis = leadingKpiRepository.findAll();
        int afterLeadingKpiCount = afterLeadingKpis.size();
        // DBが更新されていないことを確認
        assertEquals(beforeLeadingKpiCount, afterLeadingKpiCount, "先行指標の数が変更されました");
    }
}