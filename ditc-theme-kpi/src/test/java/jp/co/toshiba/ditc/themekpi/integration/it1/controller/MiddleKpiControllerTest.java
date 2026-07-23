package jp.co.toshiba.ditc.themekpi.integration.it1.controller;

import org.springframework.test.context.ActiveProfiles;
import org.springframework.boot.test.context.SpringBootTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;

import jp.co.toshiba.ditc.themekpi.unit.TestDate.EntityTestDataFactory;
import jp.co.toshiba.ditc.themekpi.entity.*;
import jp.co.toshiba.ditc.themekpi.repository.*;
import jp.co.toshiba.ditc.themekpi.dto.*;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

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
public class MiddleKpiControllerTest {
	@Autowired
	private MockMvc mockMvc;

    @Autowired
    private ThemeRepository themeRepository;

    @Autowired
    private MiddleKpiRepository middleKpiRepository;

    @Autowired
    private OutcomeKpiRepository outcomeKpiRepository;

    @Autowired
    private KpiTargetRepository kpiTargetRepository;

    private Theme theme;
    private MiddleKpi middleKpi;
    private OutcomeKpi outcomeKpi;
    private KpiDefinition kpiDefinition;

    private OutcomeMiddleKpiInfoDto editedOutcomeMiddleKpiInfoDto;
    private KpiResultDto editedMiddleKpiResultDto;

    private Integer themeId;
    private Integer middleKpiId;
    private Integer outcomeKpiId;
    private Integer kpiDefinitionId;

    @BeforeEach
    @Transactional
    void setUp() throws Exception {
        themeId = 0;
        theme = themeRepository.findById(themeId).orElse(null);
        middleKpiId = 0;
        middleKpi = middleKpiRepository.findById(middleKpiId).orElse(null);
        outcomeKpi = middleKpi.getOutcomeKpi();
        outcomeKpiId = outcomeKpi.getId();
        kpiDefinition = outcomeKpi.getKpiDefinition();
        kpiDefinitionId = kpiDefinition.getId();

        editedOutcomeMiddleKpiInfoDto = new OutcomeMiddleKpiInfoDto();
        editedOutcomeMiddleKpiInfoDto.setMiddleKpiId(middleKpiId);
        editedOutcomeMiddleKpiInfoDto.setOutcomeKpiDefinitionId(kpiDefinitionId);
        editedOutcomeMiddleKpiInfoDto.setMiddleKpiDefinition("編集後の中間指標定義");
        editedOutcomeMiddleKpiInfoDto.setMeasurementItem("編集後の計測項目");
        editedOutcomeMiddleKpiInfoDto.setLastYearValue(BigDecimal.valueOf(150.0));
        editedOutcomeMiddleKpiInfoDto.setFirstHalfTarget(BigDecimal.valueOf(160.0));
        editedOutcomeMiddleKpiInfoDto.setAnnualTarget(BigDecimal.valueOf(170.0));
        editedOutcomeMiddleKpiInfoDto.setBaselineValue(BigDecimal.valueOf(140.0));
        editedOutcomeMiddleKpiInfoDto.setUnit("編集後の単位");
        List<List<String>> editedMiddleBusinessProject = List.of(
            List.of("編集後の指標評価対象 1", "編集後のプロジェクト 1"),
            List.of("編集後の指標評価対象 2", "編集後のプロジェクト 2")
        );
        editedOutcomeMiddleKpiInfoDto.setMiddleBusinessProject(editedMiddleBusinessProject);

        editedMiddleKpiResultDto = new KpiResultDto();
        editedMiddleKpiResultDto.setQ1Result(BigDecimal.valueOf(10.0));
        editedMiddleKpiResultDto.setQ2Result(BigDecimal.valueOf(20.0));
        editedMiddleKpiResultDto.setQ3Result(BigDecimal.valueOf(30.0));
        editedMiddleKpiResultDto.setQ4Result(BigDecimal.valueOf(40.0));
    }

    /**
     * IT115：{@code /themeKpi/{themeId}/middleKpi/new}へGETリクエストを送信する。
     * テーマ内部ID{themeId}のテーマの結果指標と中間指標の情報入力画面を返しているかを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testGetNewOutcomeMiddleKpiPage() throws Exception {
        var result = mockMvc.perform(get("/themeKpi/{themeId}/middleKpi/new", themeId))
                .andExpect(status().isOk())
                .andExpect(view().name("outcomeMiddleKpiInput"))
                .andReturn();
        var modelAndView = result.getModelAndView();
        var model = modelAndView.getModel();
        var returnThemeId = (Integer) model.get("themeId");
        var themeInfoDto = (ThemeInfoDto) model.get("themeInfo");
        var outcomeMiddleKpiInfoDto = (OutcomeMiddleKpiInfoDto) model.get("outcomeMiddleKpiInfo");
        Object kpiDefinitionsObj = model.get("kpiDefinitions");
        List<KpiDefinition> kpiDefinitions = null;
        if (kpiDefinitionsObj instanceof List<?>) {
            kpiDefinitions = ((List<?>) kpiDefinitionsObj).stream()
                .filter(KpiDefinition.class::isInstance)
                .map(KpiDefinition.class::cast)
                .toList();
        }
        Integer expectedThemeId = themeId;
        ThemeInfoDto expectedThemeInfoDto = new ThemeInfoDto();
        expectedThemeInfoDto.setThemeCustomId(theme.getCustomId());
        expectedThemeInfoDto.setThemeName(theme.getName());
        expectedThemeInfoDto.setFiscalYear(theme.getFiscalYear());
        expectedThemeInfoDto.setTechDomain(theme.getTechDomain().getName());
        expectedThemeInfoDto.setThemeDivision(theme.getThemeDivision().getName());

        OutcomeMiddleKpiInfoDto expectedOutcomeMiddleKpiInfoDto = new OutcomeMiddleKpiInfoDto();
        expectedOutcomeMiddleKpiInfoDto.setBaselineValue(middleKpi.getBaselineValue());

        Integer fiscalYear = theme.getFiscalYear();
        List<KpiDefinition> allKpiDefinitions = EntityTestDataFactory.createKpiDefinitionTestData();
        List<KpiDefinition> expectedKpiDefinitions = allKpiDefinitions.stream()
                .filter(kd -> kd.getStartYear() <= fiscalYear && (kd.getEndYear() == null || fiscalYear <= kd.getEndYear()))
                .toList();


        assertEquals(expectedThemeId, returnThemeId);
        
        // ThemeInfoDtoの各フィールドを個別に比較
        assertEquals(expectedThemeInfoDto.getThemeCustomId(), themeInfoDto.getThemeCustomId());
        assertEquals(expectedThemeInfoDto.getThemeName(), themeInfoDto.getThemeName());
        assertEquals(expectedThemeInfoDto.getFiscalYear(), themeInfoDto.getFiscalYear());
        assertEquals(expectedThemeInfoDto.getTechDomain(), themeInfoDto.getTechDomain());
        assertEquals(expectedThemeInfoDto.getThemeDivision(), themeInfoDto.getThemeDivision());
        
        // OutcomeMiddleKpiInfoDtoの各フィールドを個別に比較
        assertNull(outcomeMiddleKpiInfoDto.getMiddleKpiId());
        assertNull(outcomeMiddleKpiInfoDto.getOutcomeKpiDefinitionId());
        assertNull(outcomeMiddleKpiInfoDto.getMiddleKpiDefinition());
        assertNull(outcomeMiddleKpiInfoDto.getMiddleBusinessProject());
        assertNull(outcomeMiddleKpiInfoDto.getMeasurementItem());
        assertNull(outcomeMiddleKpiInfoDto.getLastYearValue());
        assertNull(outcomeMiddleKpiInfoDto.getFirstHalfTarget());
        assertNull(outcomeMiddleKpiInfoDto.getAnnualTarget());
        assertEquals(BigDecimal.ZERO, outcomeMiddleKpiInfoDto.getBaselineValue());
        assertNull(outcomeMiddleKpiInfoDto.getUnit());

        // KpiDefinitionsリストのサイズと各要素を比較
        assertEquals(expectedKpiDefinitions.size(), kpiDefinitions.size());
        for (int i = 0; i < expectedKpiDefinitions.size(); i++) {
            KpiDefinition expected = expectedKpiDefinitions.get(i);
            KpiDefinition actual = kpiDefinitions.get(i);
            assertEquals(expected.getId(), actual.getId());
            assertEquals(expected.getName(), actual.getName());
            assertEquals(expected.getStartYear(), actual.getStartYear());
            assertEquals(expected.getEndYear(), actual.getEndYear());
        }
    }

    /**
     * IT128：{@code /themeKpi/{themeId}/middleKpi/{middleKpiId}/edit}へGETリクエストを送信する。
     * 登録済み情報が入力してある、中間指標IDが{middleKpiId}の中間指標の結果指標・中間指標入力画面を返しているかを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testGetEditOutcomeMiddleKpiInfoPage() throws Exception {
        var result = mockMvc.perform(get("/themeKpi/{themeId}/middleKpi/{middleKpiId}/edit", themeId, middleKpiId))
                .andExpect(status().isOk())
                .andExpect(view().name("outcomeMiddleKpiInput"))
                .andReturn();
        var modelAndView = result.getModelAndView();
        var model = modelAndView.getModel();
        var returnThemeId = (Integer) model.get("themeId");
        var themeInfoDto = (ThemeInfoDto) model.get("themeInfo");
        var outcomeMiddleKpiInfoDto = (OutcomeMiddleKpiInfoDto) model.get("outcomeMiddleKpiInfo");
        Object kpiDefinitionsObj = model.get("kpiDefinitions");
        List<KpiDefinition> kpiDefinitions = null;
        if (kpiDefinitionsObj instanceof List<?>) {
            kpiDefinitions = ((List<?>) kpiDefinitionsObj).stream()
                .filter(KpiDefinition.class::isInstance)
                .map(KpiDefinition.class::cast)
                .toList();
        }
        Integer expectedThemeId = themeId;
        ThemeInfoDto expectedThemeInfoDto = new ThemeInfoDto();
        expectedThemeInfoDto.setThemeCustomId(theme.getCustomId());
        expectedThemeInfoDto.setThemeName(theme.getName());
        expectedThemeInfoDto.setFiscalYear(theme.getFiscalYear());
        expectedThemeInfoDto.setTechDomain(theme.getTechDomain().getName());
        expectedThemeInfoDto.setThemeDivision(theme.getThemeDivision().getName());

        OutcomeMiddleKpiInfoDto expectedOutcomeMiddleKpiInfoDto = new OutcomeMiddleKpiInfoDto();
        expectedOutcomeMiddleKpiInfoDto.setMiddleKpiId(middleKpiId);
        expectedOutcomeMiddleKpiInfoDto.setOutcomeKpiDefinitionId(kpiDefinitionId);
        expectedOutcomeMiddleKpiInfoDto.setMiddleKpiDefinition(middleKpi.getDefinition());
        List<List<String>> middleBusinessProject = middleKpi.getKpiTargets().stream()
            .map(kpiTarget -> List.of(kpiTarget.getBusinessDivision(), kpiTarget.getProject()))
            .toList();
        expectedOutcomeMiddleKpiInfoDto.setMiddleBusinessProject(middleBusinessProject);
        expectedOutcomeMiddleKpiInfoDto.setMeasurementItem(middleKpi.getMeasurementItem());
        expectedOutcomeMiddleKpiInfoDto.setLastYearValue(middleKpi.getLastYearValue());
        expectedOutcomeMiddleKpiInfoDto.setFirstHalfTarget(middleKpi.getFirstHalfTarget());
        expectedOutcomeMiddleKpiInfoDto.setAnnualTarget(middleKpi.getAnnualTarget());
        expectedOutcomeMiddleKpiInfoDto.setBaselineValue(middleKpi.getBaselineValue());
        expectedOutcomeMiddleKpiInfoDto.setUnit(middleKpi.getUnit());

        Integer fiscalYear = theme.getFiscalYear();
        List<KpiDefinition> allKpiDefinitions = EntityTestDataFactory.createKpiDefinitionTestData();
        List<KpiDefinition> expectedKpiDefinitions = allKpiDefinitions.stream()
                .filter(kd -> kd.getStartYear() <= fiscalYear && (kd.getEndYear() == null || fiscalYear <= kd.getEndYear()))
                .toList();


        assertEquals(expectedThemeId, returnThemeId);
        
        // ThemeInfoDtoの各フィールドを個別に比較
        assertEquals(expectedThemeInfoDto.getThemeCustomId(), themeInfoDto.getThemeCustomId());
        assertEquals(expectedThemeInfoDto.getThemeName(), themeInfoDto.getThemeName());
        assertEquals(expectedThemeInfoDto.getFiscalYear(), themeInfoDto.getFiscalYear());
        assertEquals(expectedThemeInfoDto.getTechDomain(), themeInfoDto.getTechDomain());
        assertEquals(expectedThemeInfoDto.getThemeDivision(), themeInfoDto.getThemeDivision());
        
        // OutcomeMiddleKpiInfoDtoの各フィールドを個別に比較
        assertEquals(expectedOutcomeMiddleKpiInfoDto.getMiddleKpiId(), outcomeMiddleKpiInfoDto.getMiddleKpiId());
        assertEquals(expectedOutcomeMiddleKpiInfoDto.getOutcomeKpiDefinitionId(), outcomeMiddleKpiInfoDto.getOutcomeKpiDefinitionId());
        assertEquals(expectedOutcomeMiddleKpiInfoDto.getMiddleKpiDefinition(), outcomeMiddleKpiInfoDto.getMiddleKpiDefinition());
        assertEquals(expectedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject(), outcomeMiddleKpiInfoDto.getMiddleBusinessProject());
        assertEquals(expectedOutcomeMiddleKpiInfoDto.getMeasurementItem(), outcomeMiddleKpiInfoDto.getMeasurementItem());
        assertEquals(expectedOutcomeMiddleKpiInfoDto.getLastYearValue(), outcomeMiddleKpiInfoDto.getLastYearValue());
        assertEquals(expectedOutcomeMiddleKpiInfoDto.getFirstHalfTarget(), outcomeMiddleKpiInfoDto.getFirstHalfTarget());
        assertEquals(expectedOutcomeMiddleKpiInfoDto.getAnnualTarget(), outcomeMiddleKpiInfoDto.getAnnualTarget());
        assertEquals(expectedOutcomeMiddleKpiInfoDto.getBaselineValue(), outcomeMiddleKpiInfoDto.getBaselineValue());
        assertEquals(expectedOutcomeMiddleKpiInfoDto.getUnit(), outcomeMiddleKpiInfoDto.getUnit());
        
        // KpiDefinitionsリストのサイズと各要素を比較
        assertEquals(expectedKpiDefinitions.size(), kpiDefinitions.size());
        for (int i = 0; i < expectedKpiDefinitions.size(); i++) {
            KpiDefinition expected = expectedKpiDefinitions.get(i);
            KpiDefinition actual = kpiDefinitions.get(i);
            assertEquals(expected.getId(), actual.getId());
            assertEquals(expected.getName(), actual.getName());
            assertEquals(expected.getStartYear(), actual.getStartYear());
            assertEquals(expected.getEndYear(), actual.getEndYear());
        }
    }

    /**
     * IT117：{@code /themeKpi/{themeId}/middleKpi}へPOSTリクエストを送信する。
     * 結果指標・中間指標データが登録されており、{@code /themeKpi/{themeId}}もしくは{@code /themeKpi/{themeId}/middleKpi/{middleKpiId}/result}へのリダイレクトを返していることを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testAddNewOutcomeMiddleKpi() throws Exception {
        // 実績値入力画面に遷移する場合
        var requestBuilder = post("/themeKpi/{themeId}/middleKpi", themeId)
            .param("outcomeKpiDefinitionId", String.valueOf(editedOutcomeMiddleKpiInfoDto.getOutcomeKpiDefinitionId()))
            .param("middleKpiDefinition", editedOutcomeMiddleKpiInfoDto.getMiddleKpiDefinition())
            .param("measurementItem", editedOutcomeMiddleKpiInfoDto.getMeasurementItem())
            .param("lastYearValue", String.valueOf(editedOutcomeMiddleKpiInfoDto.getLastYearValue()))
            .param("firstHalfTarget", String.valueOf(editedOutcomeMiddleKpiInfoDto.getFirstHalfTarget()))
            .param("annualTarget", String.valueOf(editedOutcomeMiddleKpiInfoDto.getAnnualTarget()))
            .param("baselineValue", String.valueOf(editedOutcomeMiddleKpiInfoDto.getBaselineValue()))
            .param("unit", editedOutcomeMiddleKpiInfoDto.getUnit())
            .param("proceedResultEditPage", "true");
        
        // middleBusinessProjectの全要素をパラメータとして追加
        for (int i = 0; i < editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().size(); i++) {
            List<String> businessProject = editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().get(i);
            requestBuilder.param("middleBusinessProject[" + i + "][0]", businessProject.get(0));
            requestBuilder.param("middleBusinessProject[" + i + "][1]", businessProject.get(1));
        }
        
        var result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();

        var redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        var newMiddleKpiIdStr = redirectUrl.replaceAll(".*/themeKpi/" + themeId + "/middleKpi/", "");
        newMiddleKpiIdStr = newMiddleKpiIdStr.replaceAll("/result", "");
        var newMiddleKpiId = Integer.parseInt(newMiddleKpiIdStr);
        assertEquals("/themeKpi/" + themeId + "/middleKpi/" + newMiddleKpiId + "/result", redirectUrl);

        MiddleKpi savedMiddleKpi = middleKpiRepository.findById(newMiddleKpiId).orElse(null);
        assertNotNull(savedMiddleKpi, "IDで中間指標を見つけることができませんでした");

        OutcomeKpi savedOutcomeKpi = outcomeKpiRepository.findById(savedMiddleKpi.getOutcomeKpi().getId()).orElse(null);
        assertNotNull(savedOutcomeKpi, "IDで結果指標を見つけることができませんでした");

        List<KpiTarget> savedKpiTargets = kpiTargetRepository.findByMiddleKpiId(savedMiddleKpi.getId());
        assertNotNull(savedKpiTargets, "中間指標IDで指標評価対象を見つけることができませんでした");

        assertEquals(editedOutcomeMiddleKpiInfoDto.getOutcomeKpiDefinitionId(), savedOutcomeKpi.getKpiDefinition().getId());
        assertEquals(editedOutcomeMiddleKpiInfoDto.getMiddleKpiDefinition(), savedMiddleKpi.getDefinition());
        assertEquals(editedOutcomeMiddleKpiInfoDto.getMeasurementItem(), savedMiddleKpi.getMeasurementItem());
        assertEquals(editedOutcomeMiddleKpiInfoDto.getLastYearValue(), savedMiddleKpi.getLastYearValue());
        assertEquals(editedOutcomeMiddleKpiInfoDto.getFirstHalfTarget(), savedMiddleKpi.getFirstHalfTarget());
        assertEquals(editedOutcomeMiddleKpiInfoDto.getAnnualTarget(), savedMiddleKpi.getAnnualTarget());
        assertEquals(editedOutcomeMiddleKpiInfoDto.getBaselineValue(), savedMiddleKpi.getBaselineValue());
        assertEquals(editedOutcomeMiddleKpiInfoDto.getUnit(), savedMiddleKpi.getUnit());
        assertEquals(editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().size(), savedKpiTargets.size());
        for(int i=0; i<editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().size(); i++) {
            List<String> expected = editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().get(i);
            KpiTarget actual = savedKpiTargets.get(i);
            assertEquals(expected.get(0), actual.getBusinessDivision());
            assertEquals(expected.get(1), actual.getProject());
        }

        // 実績値入力画面に遷移しない場合
        requestBuilder = post("/themeKpi/{themeId}/middleKpi", themeId)
            .param("outcomeKpiDefinitionId", String.valueOf(kpiDefinitionId))
            .param("middleKpiDefinition", middleKpi.getDefinition())
            .param("measurementItem", middleKpi.getMeasurementItem())
            .param("lastYearValue", String.valueOf(middleKpi.getLastYearValue()))
            .param("firstHalfTarget", String.valueOf(middleKpi.getFirstHalfTarget()))
            .param("annualTarget", String.valueOf(middleKpi.getAnnualTarget()))
            .param("baselineValue", String.valueOf(middleKpi.getBaselineValue()))
            .param("unit", middleKpi.getUnit())
            .param("proceedResultEditPage", "false");

        for (int i = 0; i < editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().size(); i++) {
            List<String> businessProject = editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().get(i);
            requestBuilder.param("middleBusinessProject[" + i + "][0]", businessProject.get(0));
            requestBuilder.param("middleBusinessProject[" + i + "][1]", businessProject.get(1));
        }
        
        result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();

        redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);

        savedMiddleKpi = middleKpiRepository.findById(newMiddleKpiId).orElse(null);
        assertNotNull(savedMiddleKpi, "IDで中間指標を見つけることができませんでした");

        savedOutcomeKpi = outcomeKpiRepository.findById(savedMiddleKpi.getOutcomeKpi().getId()).orElse(null);
        assertNotNull(savedOutcomeKpi, "IDで結果指標を見つけることができませんでした");

        savedKpiTargets = kpiTargetRepository.findByMiddleKpiId(savedMiddleKpi.getId());
        assertNotNull(savedKpiTargets, "中間指標IDで指標評価対象を見つけることができませんでした");

        assertEquals(editedOutcomeMiddleKpiInfoDto.getOutcomeKpiDefinitionId(), savedOutcomeKpi.getKpiDefinition().getId());
        assertEquals(editedOutcomeMiddleKpiInfoDto.getMiddleKpiDefinition(), savedMiddleKpi.getDefinition());
        assertEquals(editedOutcomeMiddleKpiInfoDto.getMeasurementItem(), savedMiddleKpi.getMeasurementItem());
        assertEquals(editedOutcomeMiddleKpiInfoDto.getLastYearValue(), savedMiddleKpi.getLastYearValue());
        assertEquals(editedOutcomeMiddleKpiInfoDto.getFirstHalfTarget(), savedMiddleKpi.getFirstHalfTarget());
        assertEquals(editedOutcomeMiddleKpiInfoDto.getAnnualTarget(), savedMiddleKpi.getAnnualTarget());
        assertEquals(editedOutcomeMiddleKpiInfoDto.getBaselineValue(), savedMiddleKpi.getBaselineValue());
        assertEquals(editedOutcomeMiddleKpiInfoDto.getUnit(), savedMiddleKpi.getUnit());
        assertEquals(editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().size(), savedKpiTargets.size());
        for(int i=0; i<editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().size(); i++) {
            List<String> expected = editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().get(i);
            KpiTarget actual = savedKpiTargets.get(i);
            assertEquals(expected.get(0), actual.getBusinessDivision());
            assertEquals(expected.get(1), actual.getProject());
        }
    }

    /**
     * IT132：{@code /themeKpi/{themeId}/middleKpi/{middleKpiId}}へPOSTリクエストを送信する。
     * 結果指標・中間指標データが更新されており、{@code /themeKpi/{themeId}}もしくは{@code /themeKpi/{themeId}/middleKpi/{middleKpiId}/result}へのリダイレクトを返していることを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testEditOutcomeMiddleKpiInfo() throws Exception {
        // 実績値入力画面に遷移する場合
        var requestBuilder = post("/themeKpi/{themeId}/middleKpi/{middleKpiId}", themeId, middleKpiId)
            .param("middleKpiId", String.valueOf(middleKpiId))
            .param("outcomeKpiDefinitionId", String.valueOf(kpiDefinitionId))
            .param("middleKpiDefinition", editedOutcomeMiddleKpiInfoDto.getMiddleKpiDefinition())
            .param("measurementItem", editedOutcomeMiddleKpiInfoDto.getMeasurementItem())
            .param("lastYearValue", String.valueOf(editedOutcomeMiddleKpiInfoDto.getLastYearValue()))
            .param("firstHalfTarget", String.valueOf(editedOutcomeMiddleKpiInfoDto.getFirstHalfTarget()))
            .param("annualTarget", String.valueOf(editedOutcomeMiddleKpiInfoDto.getAnnualTarget()))
            .param("baselineValue", String.valueOf(editedOutcomeMiddleKpiInfoDto.getBaselineValue()))
            .param("unit", editedOutcomeMiddleKpiInfoDto.getUnit())
            .param("proceedResultEditPage", "true");
        
        // middleBusinessProjectの全要素をパラメータとして追加
        for (int i = 0; i < editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().size(); i++) {
            List<String> businessProject = editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().get(i);
            requestBuilder.param("middleBusinessProject[" + i + "][0]", businessProject.get(0));
            requestBuilder.param("middleBusinessProject[" + i + "][1]", businessProject.get(1));
        }
        
        var result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();

        var redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId + "/middleKpi/" + middleKpiId + "/result", redirectUrl);

        MiddleKpi savedMiddleKpi = middleKpiRepository.findById(middleKpiId).orElse(null);
        assertNotNull(savedMiddleKpi, "IDで中間指標を見つけることができませんでした");

        OutcomeKpi savedOutcomeKpi = outcomeKpiRepository.findById(outcomeKpiId).orElse(null);
        assertNotNull(savedOutcomeKpi, "IDで結果指標を見つけることができませんでした");

        List<KpiTarget> savedKpiTargets = kpiTargetRepository.findByMiddleKpiId(savedMiddleKpi.getId());
        assertNotNull(savedKpiTargets, "中間指標IDで指標評価対象を見つけることができませんでした");

        assertEquals(editedOutcomeMiddleKpiInfoDto.getOutcomeKpiDefinitionId(), savedOutcomeKpi.getKpiDefinition().getId());
        assertEquals(editedOutcomeMiddleKpiInfoDto.getMiddleKpiDefinition(), savedMiddleKpi.getDefinition());
        assertEquals(editedOutcomeMiddleKpiInfoDto.getMeasurementItem(), savedMiddleKpi.getMeasurementItem());
        assertEquals(editedOutcomeMiddleKpiInfoDto.getLastYearValue(), savedMiddleKpi.getLastYearValue());
        assertEquals(editedOutcomeMiddleKpiInfoDto.getFirstHalfTarget(), savedMiddleKpi.getFirstHalfTarget());
        assertEquals(editedOutcomeMiddleKpiInfoDto.getAnnualTarget(), savedMiddleKpi.getAnnualTarget());
        assertEquals(editedOutcomeMiddleKpiInfoDto.getBaselineValue(), savedMiddleKpi.getBaselineValue());
        assertEquals(editedOutcomeMiddleKpiInfoDto.getUnit(), savedMiddleKpi.getUnit());
        assertEquals(editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().size(), savedKpiTargets.size());
        for(int i=0; i<editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().size(); i++) {
            List<String> businessProject = editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().get(i);
            KpiTarget actual = savedKpiTargets.get(i);
            assertEquals(businessProject.get(0), actual.getBusinessDivision());
            assertEquals(businessProject.get(1), actual.getProject());
        }


        // 実績値入力画面に遷移しない場合
        requestBuilder = post("/themeKpi/{themeId}/middleKpi/{middleKpiId}", themeId, middleKpiId)
            .param("middleKpiId", String.valueOf(middleKpiId))
            .param("outcomeKpiDefinitionId", String.valueOf(kpiDefinitionId))
            .param("middleKpiDefinition", editedOutcomeMiddleKpiInfoDto.getMiddleKpiDefinition())
            .param("measurementItem", editedOutcomeMiddleKpiInfoDto.getMeasurementItem())
            .param("lastYearValue", String.valueOf(editedOutcomeMiddleKpiInfoDto.getLastYearValue()))
            .param("firstHalfTarget", String.valueOf(editedOutcomeMiddleKpiInfoDto.getFirstHalfTarget()))
            .param("annualTarget", String.valueOf(editedOutcomeMiddleKpiInfoDto.getAnnualTarget()))
            .param("baselineValue", String.valueOf(editedOutcomeMiddleKpiInfoDto.getBaselineValue()))
            .param("unit", editedOutcomeMiddleKpiInfoDto.getUnit())
            .param("proceedResultEditPage", "false");
        
        // middleBusinessProjectの全要素をパラメータとして追加
        for (int i = 0; i < editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().size(); i++) {
            List<String> businessProject = editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().get(i);
            requestBuilder.param("middleBusinessProject[" + i + "][0]", businessProject.get(0));
            requestBuilder.param("middleBusinessProject[" + i + "][1]", businessProject.get(1));
        }
        
        result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();

        redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);

        savedMiddleKpi = middleKpiRepository.findById(middleKpiId).orElse(null);
        assertNotNull(savedMiddleKpi, "IDで中間指標を見つけることができませんでした");

        savedOutcomeKpi = outcomeKpiRepository.findById(outcomeKpiId).orElse(null);
        assertNotNull(savedOutcomeKpi, "IDで結果指標を見つけることができませんでした");

        savedKpiTargets = kpiTargetRepository.findByMiddleKpiId(savedMiddleKpi.getId());
        assertNotNull(savedKpiTargets, "中間指標IDで指標評価対象を見つけることができませんでした");

        assertEquals(editedOutcomeMiddleKpiInfoDto.getOutcomeKpiDefinitionId(), savedOutcomeKpi.getKpiDefinition().getId());
        assertEquals(editedOutcomeMiddleKpiInfoDto.getMiddleKpiDefinition(), savedMiddleKpi.getDefinition());
        assertEquals(editedOutcomeMiddleKpiInfoDto.getMeasurementItem(), savedMiddleKpi.getMeasurementItem());
        assertEquals(editedOutcomeMiddleKpiInfoDto.getLastYearValue(), savedMiddleKpi.getLastYearValue());
        assertEquals(editedOutcomeMiddleKpiInfoDto.getFirstHalfTarget(), savedMiddleKpi.getFirstHalfTarget());
        assertEquals(editedOutcomeMiddleKpiInfoDto.getAnnualTarget(), savedMiddleKpi.getAnnualTarget());
        assertEquals(editedOutcomeMiddleKpiInfoDto.getBaselineValue(), savedMiddleKpi.getBaselineValue());
        assertEquals(editedOutcomeMiddleKpiInfoDto.getUnit(), savedMiddleKpi.getUnit());
        assertEquals(editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().size(), savedKpiTargets.size());
        for(int i=0; i<editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().size(); i++) {
            List<String> businessProject = editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().get(i);
            KpiTarget actual = savedKpiTargets.get(i);
            assertEquals(businessProject.get(0), actual.getBusinessDivision());
            assertEquals(businessProject.get(1), actual.getProject());
        }
    }

    /**
     * IT137、138：{@code /themeKpi/{themeId}/middleKpi/{middleKpiId}/delete}へPOSTリクエストを送信する。
     * IDが{outcomeKpiId}の結果指標、{middleKpiId}の中間指標が削除されており、{@code /themeKpi/{themeId}}へのリダイレクトを返していることを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testDeleteMiddleKpi() throws Exception {
        var requestBuilder = post("/themeKpi/{themeId}/middleKpi/{middleKpiId}/delete", themeId, middleKpiId);

        var result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();

        var redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);

        MiddleKpi deletedMiddleKpi = middleKpiRepository.findById(middleKpiId).orElse(null);
        OutcomeKpi deletedOutcomeKpi = outcomeKpiRepository.findById(outcomeKpiId).orElse(null);
        assertNull(deletedMiddleKpi, "中間指標が削除されていません");
        assertNull(deletedOutcomeKpi, "結果指標が削除されていません");
    }

    /**
     * IT129：{@code /themeKpi/{themeId}/middleKpi/{middleKpiId}/result}へGETリクエストを送信する。
     * 中間指標IDが{middleKpiId}の中間指標の実績値入力画面を返しているかを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testGetEditMiddleKpiResultPage() throws Exception {
        var result = mockMvc.perform(get("/themeKpi/{themeId}/middleKpi/{middleKpiId}/result", themeId, middleKpiId))
                .andExpect(status().isOk())
                .andExpect(view().name("kpiResult"))
                .andReturn();
        var modelAndView = result.getModelAndView();
        var model = modelAndView.getModel();
        var returnThemeId = (Integer) model.get("themeId");
        var themeInfoDto = (ThemeInfoDto) model.get("themeInfo");
        var returnMiddleKpiId = (Integer) model.get("kpiId");
        var middleKpiResultDto = (KpiResultDto) model.get("kpiResult");
        var from = (String) model.get("from");

        Integer expectedThemeId = themeId;
        ThemeInfoDto expectedThemeInfoDto = new ThemeInfoDto();
        expectedThemeInfoDto.setThemeCustomId(theme.getCustomId());
        expectedThemeInfoDto.setThemeName(theme.getName());
        expectedThemeInfoDto.setFiscalYear(theme.getFiscalYear());
        expectedThemeInfoDto.setTechDomain(theme.getTechDomain().getName());
        expectedThemeInfoDto.setThemeDivision(theme.getThemeDivision().getName());

        Integer expectedMiddleKpiId = middleKpiId;
        KpiResultDto expectedMiddleKpiResultDto = new KpiResultDto();
        expectedMiddleKpiResultDto.setQ1Result(middleKpi.getQ1Result());
        expectedMiddleKpiResultDto.setQ2Result(middleKpi.getQ2Result());
        expectedMiddleKpiResultDto.setQ3Result(middleKpi.getQ3Result());
        expectedMiddleKpiResultDto.setQ4Result(middleKpi.getQ4Result());

        String expectedFrom = "middle";

        assertEquals(expectedThemeId, returnThemeId);
        assertEquals(expectedThemeInfoDto.getThemeCustomId(), themeInfoDto.getThemeCustomId());
        assertEquals(expectedThemeInfoDto.getThemeName(), themeInfoDto.getThemeName());
        assertEquals(expectedThemeInfoDto.getFiscalYear(), themeInfoDto.getFiscalYear());
        assertEquals(expectedThemeInfoDto.getTechDomain(), themeInfoDto.getTechDomain());
        assertEquals(expectedThemeInfoDto.getThemeDivision(), themeInfoDto.getThemeDivision());
        assertEquals(expectedMiddleKpiId, returnMiddleKpiId);
        assertEquals(expectedMiddleKpiResultDto.getQ1Result(), middleKpiResultDto.getQ1Result());
        assertEquals(expectedMiddleKpiResultDto.getQ2Result(), middleKpiResultDto.getQ2Result());
        assertEquals(expectedMiddleKpiResultDto.getQ3Result(), middleKpiResultDto.getQ3Result());
        assertEquals(expectedMiddleKpiResultDto.getQ4Result(), middleKpiResultDto.getQ4Result());
        assertEquals(expectedFrom, from);
    }

    /**
     * IT133：{@code /themeKpi/{themeId}/middleKpi/{middleKpiId}/result}へPOSTリクエストを送信する。
     * 中間指標の実績値データが更新されており、{@code /themeKpi/{themeId}/middleKpi/{middleKpiId}/edit}へのリダイレクトを返していることを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testEditMiddleKpiResult() throws Exception {
        var requestBuilder = post("/themeKpi/{themeId}/middleKpi/{middleKpiId}/result", themeId, middleKpiId)
            .param("q1Result", String.valueOf(editedMiddleKpiResultDto.getQ1Result()))
            .param("q2Result", String.valueOf(editedMiddleKpiResultDto.getQ2Result()))
            .param("q3Result", String.valueOf(editedMiddleKpiResultDto.getQ3Result()))
            .param("q4Result", String.valueOf(editedMiddleKpiResultDto.getQ4Result()));

        var result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();

        var redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId + "/middleKpi/" + middleKpiId + "/edit", redirectUrl);

        MiddleKpi savedMiddleKpi = middleKpiRepository.findById(middleKpiId).orElse(null);
        assertNotNull(savedMiddleKpi, "IDで中間指標を見つけることができませんでした");
        assertEquals(editedMiddleKpiResultDto.getQ1Result(), savedMiddleKpi.getQ1Result());
        assertEquals(editedMiddleKpiResultDto.getQ2Result(), savedMiddleKpi.getQ2Result());
        assertEquals(editedMiddleKpiResultDto.getQ3Result(), savedMiddleKpi.getQ3Result());
        assertEquals(editedMiddleKpiResultDto.getQ4Result(), savedMiddleKpi.getQ4Result());
    }

    /**
     * IT119：適用年度外の結果指標定義のIDを指定した結果指標データで{@code /themeKpi/{themeId}/middleKpi}へPOSTリクエストを送信する。
     * DBが更新されず、{@code /themeKpi/{themeId}}へのリダイレクトを返していることを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testAddNewOutcomeMiddleKpiErrorFiscalYear() throws Exception {
        List<MiddleKpi> beforeMiddleKpis = middleKpiRepository.findAll();
        List<OutcomeKpi> beforeOutcomeKpis = outcomeKpiRepository.findAll();
        int beforeMiddleKpiCount = beforeMiddleKpis.size();
        int beforeOutcomeKpiCount = beforeOutcomeKpis.size();

        var requestBuilder = post("/themeKpi/{themeId}/middleKpi", themeId)
            .param("outcomeKpiDefinitionId", String.valueOf(3))   // 適用年度外のIDを指定
            .param("middleKpiDefinition", editedOutcomeMiddleKpiInfoDto.getMiddleKpiDefinition())
            .param("measurementItem", editedOutcomeMiddleKpiInfoDto.getMeasurementItem())
            .param("lastYearValue", String.valueOf(editedOutcomeMiddleKpiInfoDto.getLastYearValue()))
            .param("firstHalfTarget", String.valueOf(editedOutcomeMiddleKpiInfoDto.getFirstHalfTarget()))
            .param("annualTarget", String.valueOf(editedOutcomeMiddleKpiInfoDto.getAnnualTarget()))
            .param("baselineValue", String.valueOf(editedOutcomeMiddleKpiInfoDto.getBaselineValue()))
            .param("unit", editedOutcomeMiddleKpiInfoDto.getUnit())
            .param("proceedResultEditPage", "true");
        
        // middleBusinessProjectの全要素をパラメータとして追加
        for (int i = 0; i < editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().size(); i++) {
            List<String> businessProject = editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().get(i);
            if (businessProject.size() >= 2) {
                requestBuilder.param("middleBusinessProject[" + i + "][0]", businessProject.get(0));
                requestBuilder.param("middleBusinessProject[" + i + "][1]", businessProject.get(1));
            }
        }
        
        var result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();

        var redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);

        List<MiddleKpi> afterMiddleKpis = middleKpiRepository.findAll();
        List<OutcomeKpi> afterOutcomeKpis = outcomeKpiRepository.findAll();
        int afterMiddleKpiCount = afterMiddleKpis.size();
        int afterOutcomeKpiCount = afterOutcomeKpis.size();

        // DBが更新されていないことを確認
        assertEquals(beforeMiddleKpiCount, afterMiddleKpiCount, "中間指標の数が変更されました");
        assertEquals(beforeOutcomeKpiCount, afterOutcomeKpiCount, "結果指標の数が変更されました");
    }

    /**
     * IT120：存在しない結果指標定義のIDを指定した結果指標データで{@code /themeKpi/{themeId}/middleKpi}へPOSTリクエストを送信する。
     * DBが更新されず、{@code /themeKpi/{themeId}}へのリダイレクトを返していることを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testAddNewOutcomeMiddleKpiErrorKpiDefinitionId() throws Exception {
        List<MiddleKpi> beforeMiddleKpis = middleKpiRepository.findAll();
        List<OutcomeKpi> beforeOutcomeKpis = outcomeKpiRepository.findAll();
        int beforeMiddleKpiCount = beforeMiddleKpis.size();
        int beforeOutcomeKpiCount = beforeOutcomeKpis.size();

        var requestBuilder = post("/themeKpi/{themeId}/middleKpi", themeId)
            .param("outcomeKpiDefinitionId", String.valueOf(999))   // 存在しないIDを指定
            .param("middleKpiDefinition", editedOutcomeMiddleKpiInfoDto.getMiddleKpiDefinition())
            .param("measurementItem", editedOutcomeMiddleKpiInfoDto.getMeasurementItem())
            .param("lastYearValue", String.valueOf(editedOutcomeMiddleKpiInfoDto.getLastYearValue()))
            .param("firstHalfTarget", String.valueOf(editedOutcomeMiddleKpiInfoDto.getFirstHalfTarget()))
            .param("annualTarget", String.valueOf(editedOutcomeMiddleKpiInfoDto.getAnnualTarget()))
            .param("baselineValue", String.valueOf(editedOutcomeMiddleKpiInfoDto.getBaselineValue()))
            .param("unit", editedOutcomeMiddleKpiInfoDto.getUnit())
            .param("proceedResultEditPage", "true");
        
        // middleBusinessProjectの全要素をパラメータとして追加
        for (int i = 0; i < editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().size(); i++) {
            List<String> businessProject = editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().get(i);
            if (businessProject.size() >= 2) {
                requestBuilder.param("middleBusinessProject[" + i + "][0]", businessProject.get(0));
                requestBuilder.param("middleBusinessProject[" + i + "][1]", businessProject.get(1));
            }
        }
        
        var result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();

        var redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);

        List<MiddleKpi> afterMiddleKpis = middleKpiRepository.findAll();
        List<OutcomeKpi> afterOutcomeKpis = outcomeKpiRepository.findAll();
        int afterMiddleKpiCount = afterMiddleKpis.size();
        int afterOutcomeKpiCount = afterOutcomeKpis.size();

        // DBが更新されていないことを確認
        assertEquals(beforeMiddleKpiCount, afterMiddleKpiCount, "中間指標の数が変更されました");
        assertEquals(beforeOutcomeKpiCount, afterOutcomeKpiCount, "結果指標の数が変更されました");
    }

    /**
     * IT121：中間指標定義が入力されていない中間指標データで{@code /themeKpi/{themeId}/middleKpi}へのPOSTリクエストを送信する。
     * DBが更新されず、{@code /themeKpi/{themeId}}へのリダイレクトを返していることを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testAddNewOutcomeMiddleKpiErrorMiddleKpiDefinitionNull() throws Exception {
        List<MiddleKpi> beforeMiddleKpis = middleKpiRepository.findAll();
        List<OutcomeKpi> beforeOutcomeKpis = outcomeKpiRepository.findAll();
        int beforeMiddleKpiCount = beforeMiddleKpis.size();
        int beforeOutcomeKpiCount = beforeOutcomeKpis.size();

        var requestBuilder = post("/themeKpi/{themeId}/middleKpi", themeId)
            .param("outcomeKpiDefinitionId", String.valueOf(editedOutcomeMiddleKpiInfoDto.getOutcomeKpiDefinitionId()))
            .param("middleKpiDefinition", "")   // 中間指標定義がnull
            .param("measurementItem", editedOutcomeMiddleKpiInfoDto.getMeasurementItem())
            .param("lastYearValue", String.valueOf(editedOutcomeMiddleKpiInfoDto.getLastYearValue()))
            .param("firstHalfTarget", String.valueOf(editedOutcomeMiddleKpiInfoDto.getFirstHalfTarget()))
            .param("annualTarget", String.valueOf(editedOutcomeMiddleKpiInfoDto.getAnnualTarget()))
            .param("baselineValue", String.valueOf(editedOutcomeMiddleKpiInfoDto.getBaselineValue()))
            .param("unit", editedOutcomeMiddleKpiInfoDto.getUnit())
            .param("proceedResultEditPage", "true");
        
        // middleBusinessProjectの全要素をパラメータとして追加
        for (int i = 0; i < editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().size(); i++) {
            List<String> businessProject = editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().get(i);
            if (businessProject.size() >= 2) {
                requestBuilder.param("middleBusinessProject[" + i + "][0]", businessProject.get(0));
                requestBuilder.param("middleBusinessProject[" + i + "][1]", businessProject.get(1));
            }
        }
        
        var result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();

        var redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);

        List<MiddleKpi> afterMiddleKpis = middleKpiRepository.findAll();
        List<OutcomeKpi> afterOutcomeKpis = outcomeKpiRepository.findAll();
        int afterMiddleKpiCount = afterMiddleKpis.size();
        int afterOutcomeKpiCount = afterOutcomeKpis.size();

        // DBが更新されていないことを確認
        assertEquals(beforeMiddleKpiCount, afterMiddleKpiCount, "中間指標の数が変更されました");
        assertEquals(beforeOutcomeKpiCount, afterOutcomeKpiCount, "結果指標の数が変更されました");
    }

    /**
     * IT122：目標値に文字列を指定した中間指標定義で{@code /themeKpi/{themeId}/middleKpi}へのPOSTリクエストを送信する。
     * DBが更新されず、{@code /themeKpi/{themeId}}へのリダイレクトを返していることを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testAddNewOutcomeMiddleKpiErrorStringTargetValue() throws Exception {
        List<MiddleKpi> beforeMiddleKpis = middleKpiRepository.findAll();
        List<OutcomeKpi> beforeOutcomeKpis = outcomeKpiRepository.findAll();
        int beforeMiddleKpiCount = beforeMiddleKpis.size();
        int beforeOutcomeKpiCount = beforeOutcomeKpis.size();

        // 上期目標値を文字列で指定
        var requestBuilder = post("/themeKpi/{themeId}/middleKpi", themeId)
            .param("outcomeKpiDefinitionId", String.valueOf(editedOutcomeMiddleKpiInfoDto.getOutcomeKpiDefinitionId()))
            .param("middleKpiDefinition", editedOutcomeMiddleKpiInfoDto.getMiddleKpiDefinition())
            .param("measurementItem", editedOutcomeMiddleKpiInfoDto.getMeasurementItem())
            .param("lastYearValue", String.valueOf(editedOutcomeMiddleKpiInfoDto.getLastYearValue()))
            .param("firstHalfTarget", "文字列")   // 文字列を指定
            .param("annualTarget", String.valueOf(editedOutcomeMiddleKpiInfoDto.getAnnualTarget()))
            .param("baselineValue", String.valueOf(editedOutcomeMiddleKpiInfoDto.getBaselineValue()))
            .param("unit", editedOutcomeMiddleKpiInfoDto.getUnit())
            .param("proceedResultEditPage", "true");
        
        // middleBusinessProjectの全要素をパラメータとして追加
        for (int i = 0; i < editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().size(); i++) {
            List<String> businessProject = editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().get(i);
            if (businessProject.size() >= 2) {
                requestBuilder.param("middleBusinessProject[" + i + "][0]", businessProject.get(0));
                requestBuilder.param("middleBusinessProject[" + i + "][1]", businessProject.get(1));
            }
        }
        
        var result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();

        var redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);

        List<MiddleKpi> afterMiddleKpis = middleKpiRepository.findAll();
        List<OutcomeKpi> afterOutcomeKpis = outcomeKpiRepository.findAll();
        int afterMiddleKpiCount = afterMiddleKpis.size();
        int afterOutcomeKpiCount = afterOutcomeKpis.size();

        // DBが更新されていないことを確認
        assertEquals(beforeMiddleKpiCount, afterMiddleKpiCount, "中間指標の数が変更されました");
        assertEquals(beforeOutcomeKpiCount, afterOutcomeKpiCount, "結果指標の数が変更されました");

        // 年度末目標値を文字列で指定
        requestBuilder = post("/themeKpi/{themeId}/middleKpi", themeId)
            .param("outcomeKpiDefinitionId", String.valueOf(editedOutcomeMiddleKpiInfoDto.getOutcomeKpiDefinitionId()))
            .param("middleKpiDefinition", editedOutcomeMiddleKpiInfoDto.getMiddleKpiDefinition())
            .param("measurementItem", editedOutcomeMiddleKpiInfoDto.getMeasurementItem())
            .param("lastYearValue", String.valueOf(editedOutcomeMiddleKpiInfoDto.getLastYearValue()))
            .param("firstHalfTarget", String.valueOf(editedOutcomeMiddleKpiInfoDto.getFirstHalfTarget()))
            .param("annualTarget", "文字列")
            .param("baselineValue", String.valueOf(editedOutcomeMiddleKpiInfoDto.getBaselineValue()))
            .param("unit", editedOutcomeMiddleKpiInfoDto.getUnit())
            .param("proceedResultEditPage", "true");
        
        // middleBusinessProjectの全要素をパラメータとして追加
        for (int i = 0; i < editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().size(); i++) {
            List<String> businessProject = editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().get(i);
            if (businessProject.size() >= 2) {
                requestBuilder.param("middleBusinessProject[" + i + "][0]", businessProject.get(0));
                requestBuilder.param("middleBusinessProject[" + i + "][1]", businessProject.get(1));
            }
        }
        
        result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();

        redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);

        afterMiddleKpis = middleKpiRepository.findAll();
        afterOutcomeKpis = outcomeKpiRepository.findAll();
        afterMiddleKpiCount = afterMiddleKpis.size();
        afterOutcomeKpiCount = afterOutcomeKpis.size();

        // DBが更新されていないことを確認
        assertEquals(beforeMiddleKpiCount, afterMiddleKpiCount, "中間指標の数が変更されました");
        assertEquals(beforeOutcomeKpiCount, afterOutcomeKpiCount, "結果指標の数が変更されました");
    }

    /**
     * IT125：中間指標定義を201文字以上にした中間指標データで{@code /themeKpi/{themeId}/middleKpi}へのPOSTリクエストを送信する。
     * DBが更新されず、{@code /themeKpi/{themeId}}へのリダイレクトを返していることを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testAddNewOutcomeMiddleKpiErrorMiddleKpiDefinitionBoundary() throws Exception {
        List<MiddleKpi> beforeMiddleKpis = middleKpiRepository.findAll();
        List<OutcomeKpi> beforeOutcomeKpis = outcomeKpiRepository.findAll();
        int beforeMiddleKpiCount = beforeMiddleKpis.size();
        int beforeOutcomeKpiCount = beforeOutcomeKpis.size();

        // 中間指標定義が201文字
        String middleKpiDefinition201 = "A".repeat(201);
        var requestBuilder = post("/themeKpi/{themeId}/middleKpi", themeId)
            .param("outcomeKpiDefinitionId", String.valueOf(editedOutcomeMiddleKpiInfoDto.getOutcomeKpiDefinitionId()))
            .param("middleKpiDefinition", middleKpiDefinition201)   // 201文字
            .param("measurementItem", editedOutcomeMiddleKpiInfoDto.getMeasurementItem())
            .param("lastYearValue", String.valueOf(editedOutcomeMiddleKpiInfoDto.getLastYearValue()))
            .param("firstHalfTarget", String.valueOf(editedOutcomeMiddleKpiInfoDto.getFirstHalfTarget()))
            .param("annualTarget", String.valueOf(editedOutcomeMiddleKpiInfoDto.getAnnualTarget()))
            .param("baselineValue", String.valueOf(editedOutcomeMiddleKpiInfoDto.getBaselineValue()))
            .param("unit", editedOutcomeMiddleKpiInfoDto.getUnit())
            .param("proceedResultEditPage", "true");
        
        // middleBusinessProjectの全要素をパラメータとして追加
        for (int i = 0; i < editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().size(); i++) {
            List<String> businessProject = editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().get(i);
            if (businessProject.size() >= 2) {
                requestBuilder.param("middleBusinessProject[" + i + "][0]", businessProject.get(0));
                requestBuilder.param("middleBusinessProject[" + i + "][1]", businessProject.get(1));
            }
        }
        
        var result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();

        var redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);

        List<MiddleKpi> afterMiddleKpis = middleKpiRepository.findAll();
        List<OutcomeKpi> afterOutcomeKpis = outcomeKpiRepository.findAll();
        int afterMiddleKpiCount = afterMiddleKpis.size();
        int afterOutcomeKpiCount = afterOutcomeKpis.size();
        // DBが更新されていないことを確認
        assertEquals(beforeMiddleKpiCount, afterMiddleKpiCount, "中間指標の数が変更されました");
        assertEquals(beforeOutcomeKpiCount, afterOutcomeKpiCount, "結果指標の数が変更されました");
    }

    /**
     * IT126：評価対象の事業部・プロジェクトのどちらもnullにした中間指標定義で{@code /themeKpi/{themeId}/middleKpi}にPOSTリクエストを送信する。
     * DBが更新され、{@code /themeKpi/{themeId}}へのリダイレクトを返していることを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testAddNewOutcomeMiddleKpiErrorBusinessProjectBoundary() throws Exception {
        List<MiddleKpi> beforeMiddleKpis = middleKpiRepository.findAll();
        List<OutcomeKpi> beforeOutcomeKpis = outcomeKpiRepository.findAll();
        int beforeMiddleKpiCount = beforeMiddleKpis.size();
        int beforeOutcomeKpiCount = beforeOutcomeKpis.size();

        var requestBuilder = post("/themeKpi/{themeId}/middleKpi", themeId)
            .param("outcomeKpiDefinitionId", String.valueOf(editedOutcomeMiddleKpiInfoDto.getOutcomeKpiDefinitionId()))
            .param("middleKpiDefinition", editedOutcomeMiddleKpiInfoDto.getMiddleKpiDefinition())
            .param("measurementItem", editedOutcomeMiddleKpiInfoDto.getMeasurementItem())
            .param("lastYearValue", String.valueOf(editedOutcomeMiddleKpiInfoDto.getLastYearValue()))
            .param("firstHalfTarget", String.valueOf(editedOutcomeMiddleKpiInfoDto.getFirstHalfTarget()))
            .param("annualTarget", String.valueOf(editedOutcomeMiddleKpiInfoDto.getAnnualTarget()))
            .param("baselineValue", String.valueOf(editedOutcomeMiddleKpiInfoDto.getBaselineValue()))
            .param("unit", editedOutcomeMiddleKpiInfoDto.getUnit())
            .param("proceedResultEditPage", "true");
        
        // middleBusinessProjectの全要素をnullとして追加
        for (int i = 0; i < 1; i++) {
            requestBuilder.param("middleBusinessProject[" + i + "][0]", "");
            requestBuilder.param("middleBusinessProject[" + i + "][1]", "");
        }
        
        var result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();

        var redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);

        List<MiddleKpi> afterMiddleKpis = middleKpiRepository.findAll();
        List<OutcomeKpi> afterOutcomeKpis = outcomeKpiRepository.findAll();
        int afterMiddleKpiCount = afterMiddleKpis.size();
        int afterOutcomeKpiCount = afterOutcomeKpis.size();
        // DBが更新されていないことを確認
        assertEquals(beforeMiddleKpiCount, afterMiddleKpiCount, "中間指標の数が変更されました");
        assertEquals(beforeOutcomeKpiCount, afterOutcomeKpiCount, "結果指標の数が変更されました");
    }

    /**
     * IT127：目標値に0.00000000001など、小数点以下が11桁以上のデータを目標値に指定して{@code /themeKpi/{themeId}/middleKpi}へのPOSTリクエストを送信する。
     * DBが更新されず、{@code /themeKpi/{themeId}}へのリダイレクトを返していることを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testAddNewOutcomeMiddleKpiErrorTargetDigitsBoundary() throws Exception {
        List<MiddleKpi> beforeMiddleKpis = middleKpiRepository.findAll();
        List<OutcomeKpi> beforeOutcomeKpis = outcomeKpiRepository.findAll();
        int beforeMiddleKpiCount = beforeMiddleKpis.size();
        int beforeOutcomeKpiCount = beforeOutcomeKpis.size();

        // 上期目標値を小数点以下11桁で指定
        var requestBuilder = post("/themeKpi/{themeId}/middleKpi", themeId)
            .param("outcomeKpiDefinitionId", String.valueOf(editedOutcomeMiddleKpiInfoDto.getOutcomeKpiDefinitionId()))
            .param("middleKpiDefinition", editedOutcomeMiddleKpiInfoDto.getMiddleKpiDefinition())
            .param("measurementItem", editedOutcomeMiddleKpiInfoDto.getMeasurementItem())
            .param("lastYearValue", String.valueOf(editedOutcomeMiddleKpiInfoDto.getLastYearValue()))
            .param("firstHalfTarget", "0.00000000001")   // 小数点以下11桁
            .param("annualTarget", String.valueOf(editedOutcomeMiddleKpiInfoDto.getAnnualTarget()))
            .param("baselineValue", String.valueOf(editedOutcomeMiddleKpiInfoDto.getBaselineValue()))
            .param("unit", editedOutcomeMiddleKpiInfoDto.getUnit())
            .param("proceedResultEditPage", "true");
        
        // middleBusinessProjectの全要素をパラメータとして追加
        for (int i = 0; i < editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().size(); i++) {
            List<String> businessProject = editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().get(i);
            if (businessProject.size() >= 2) {
                requestBuilder.param("middleBusinessProject[" + i + "][0]", businessProject.get(0));
                requestBuilder.param("middleBusinessProject[" + i + "][1]", businessProject.get(1));
            }
        }
        
        var result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();

        var redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);

        List<MiddleKpi> afterMiddleKpis = middleKpiRepository.findAll();
        List<OutcomeKpi> afterOutcomeKpis = outcomeKpiRepository.findAll();
        int afterMiddleKpiCount = afterMiddleKpis.size();
        int afterOutcomeKpiCount = afterOutcomeKpis.size();
        // DBが更新されていないことを確認
        assertEquals(beforeMiddleKpiCount, afterMiddleKpiCount, "中間指標の数が変更されました");
        assertEquals(beforeOutcomeKpiCount, afterOutcomeKpiCount, "結果指標の数が変更されました");

        // 年度末目標値を小数点以下11桁で指定
        requestBuilder = post("/themeKpi/{themeId}/middleKpi", themeId)
            .param("outcomeKpiDefinitionId", String.valueOf(editedOutcomeMiddleKpiInfoDto.getOutcomeKpiDefinitionId()))
            .param("middleKpiDefinition", editedOutcomeMiddleKpiInfoDto.getMiddleKpiDefinition())
            .param("measurementItem", editedOutcomeMiddleKpiInfoDto.getMeasurementItem())
            .param("lastYearValue", String.valueOf(editedOutcomeMiddleKpiInfoDto.getLastYearValue()))
            .param("firstHalfTarget", String.valueOf(editedOutcomeMiddleKpiInfoDto.getFirstHalfTarget()))
            .param("annualTarget", "0.00000000001")   // 小数点以下11桁
            .param("baselineValue", String.valueOf(editedOutcomeMiddleKpiInfoDto.getBaselineValue()))
            .param("unit", editedOutcomeMiddleKpiInfoDto.getUnit())
            .param("proceedResultEditPage", "true");
        
        // middleBusinessProjectの全要素をパラメータとして追加
        for (int i = 0; i < editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().size(); i++) {
            List<String> businessProject = editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().get(i);
            if (businessProject.size() >= 2) {
                requestBuilder.param("middleBusinessProject[" + i + "][0]", businessProject.get(0));
                requestBuilder.param("middleBusinessProject[" + i + "][1]", businessProject.get(1));
            }
        }
        
        result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();

        redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);

        afterMiddleKpis = middleKpiRepository.findAll();
        afterOutcomeKpis = outcomeKpiRepository.findAll();
        afterMiddleKpiCount = afterMiddleKpis.size();
        afterOutcomeKpiCount = afterOutcomeKpis.size();
        // DBが更新されていないことを確認
        assertEquals(beforeMiddleKpiCount, afterMiddleKpiCount, "中間指標の数が変更されました");
        assertEquals(beforeOutcomeKpiCount, afterOutcomeKpiCount, "結果指標の数が変更されました");
    }

    /**
     * IT141：存在しない中間指標ID{middleKpiId}を用いて{@code /themeKpi/{themeId}/middleKpi/{middleKpiId}/edit}へGETリクエストを送信する。
     * {@code /themeKpi/{themeId}}へのリダイレクトを返していることを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testGetEditOutcomeMiddleKpiInfoPageErrorMiddleKpiId() throws Exception {
        int nonExistentMiddleKpiId = 9999; // 存在しない中間指標IDを指定

        var result = mockMvc.perform(get("/themeKpi/{themeId}/middleKpi/{middleKpiId}/edit", themeId, nonExistentMiddleKpiId))
                .andExpect(status().is3xxRedirection())
                .andReturn();
        var redirectUrl = result.getResponse().getRedirectedUrl();

        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);
    }

    /**
     * IT142：存在しない中間指標ID{middleKpiId}を用いて{@code /themeKpi/{themeId}/middleKpi/{middleKpiId}/result}へGETリクエストを送信する。
     * {@code /themeKpi/{themeId}}へのリダイレクトを返していることを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testGetEditMiddleKpiResultPageErrorMiddleKpiId() throws Exception {
        int nonExistentMiddleKpiId = 9999; // 存在しない中間指標IDを指定

        var result = mockMvc.perform(get("/themeKpi/{themeId}/middleKpi/{middleKpiId}/result", themeId, nonExistentMiddleKpiId))
                .andExpect(status().is3xxRedirection())
                .andReturn();
        var redirectUrl = result.getResponse().getRedirectedUrl();

        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);
    }

    /**
     * IT146：存在しないテーマID{themeId}を用いて{@code /themeKpi/{themeId}/middleKpi/}へPOSTリクエストを送信する。
     * {@code /themeKpi/themeList}へのリダイレクトを返していることを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testAddNewOutcomeMiddleKpiErrorThemeId() throws Exception {
        int nonExistentThemeId = 9999; // 存在しないテーマIDを指定

        var requestBuilder = post("/themeKpi/{themeId}/middleKpi", nonExistentThemeId)
            .param("outcomeKpiDefinitionId", String.valueOf(editedOutcomeMiddleKpiInfoDto.getOutcomeKpiDefinitionId()))
            .param("middleKpiDefinition", editedOutcomeMiddleKpiInfoDto.getMiddleKpiDefinition())
            .param("measurementItem", editedOutcomeMiddleKpiInfoDto.getMeasurementItem())
            .param("lastYearValue", String.valueOf(editedOutcomeMiddleKpiInfoDto.getLastYearValue()))
            .param("firstHalfTarget", String.valueOf(editedOutcomeMiddleKpiInfoDto.getFirstHalfTarget()))
            .param("annualTarget", String.valueOf(editedOutcomeMiddleKpiInfoDto.getAnnualTarget()))
            .param("baselineValue", String.valueOf(editedOutcomeMiddleKpiInfoDto.getBaselineValue()))
            .param("unit", editedOutcomeMiddleKpiInfoDto.getUnit())
            .param("proceedResultEditPage", "true");
        
        // middleBusinessProjectの全要素をパラメータとして追加
        for (int i = 0; i < editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().size(); i++) {
            List<String> businessProject = editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().get(i);
            if (businessProject.size() >= 2) {
                requestBuilder.param("middleBusinessProject[" + i + "][0]", businessProject.get(0));
                requestBuilder.param("middleBusinessProject[" + i + "][1]", businessProject.get(1));
            }
        }
        
        var result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();

        var redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/themeList", redirectUrl);
    }

    /**
     * IT147：DBに存在しない中間指標IDを指定した中間指標定義データを{@code /theme/{themeId}/middleKpis/{middleKpiId}}へのPOSTリクエストする。
     * DBが更新されず、{@code /themeKpi/{themeId}}へのリダイレクトを返していることを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testEditOutcomeMiddleKpiInfoErrorMiddleKpiId() throws Exception {
        int nonExistentMiddleKpiId = 9999; // 存在しない中間指標IDを指定

        // 実績値入力画面に遷移する場合
        var requestBuilder = post("/themeKpi/{themeId}/middleKpi/{middleKpiId}", themeId, nonExistentMiddleKpiId)
            .param("outcomeKpiDefinitionId", String.valueOf(kpiDefinitionId))
            .param("middleKpiDefinition", editedOutcomeMiddleKpiInfoDto.getMiddleKpiDefinition())
            .param("measurementItem", editedOutcomeMiddleKpiInfoDto.getMeasurementItem())
            .param("lastYearValue", String.valueOf(editedOutcomeMiddleKpiInfoDto.getLastYearValue()))
            .param("firstHalfTarget", String.valueOf(editedOutcomeMiddleKpiInfoDto.getFirstHalfTarget()))
            .param("annualTarget", String.valueOf(editedOutcomeMiddleKpiInfoDto.getAnnualTarget()))
            .param("baselineValue", String.valueOf(editedOutcomeMiddleKpiInfoDto.getBaselineValue()))
            .param("unit", editedOutcomeMiddleKpiInfoDto.getUnit())
            .param("proceedResultEditPage", "true");
        
        // middleBusinessProjectの全要素をパラメータとして追加
        for (int i = 0; i < editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().size(); i++) {
            List<String> businessProject = editedOutcomeMiddleKpiInfoDto.getMiddleBusinessProject().get(i);
            requestBuilder.param("middleBusinessProject[" + i + "][0]", businessProject.get(0));
            requestBuilder.param("middleBusinessProject[" + i + "][1]", businessProject.get(1));
        }
        
        var result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();

        var redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);
    }

    /**
     * IT148：実績値に0.00000000001など、小数点以下が11桁以上のデータを目標値に指定して{@code /themeKpi/{themeId}/middleKpi/{middleKpiId}/result}にPOSTリクエストを送信する。
     * DBが更新されず、{@code /themeKpi/{themeId}}へのリダイレクトを返していることを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testEditMiddleKpiResultErrorDigitsBoundary() throws Exception {
        // Q1実績値を小数点以下11桁で指定
        var requestBuilder = post("/themeKpi/{themeId}/middleKpi/{middleKpiId}/result", themeId, middleKpiId)
            .param("q1Result", String.valueOf("0.00000000001"))   // 小数点以下11桁
            .param("q2Result", String.valueOf(editedMiddleKpiResultDto.getQ2Result()))
            .param("q3Result", String.valueOf(editedMiddleKpiResultDto.getQ3Result()))
            .param("q4Result", String.valueOf(editedMiddleKpiResultDto.getQ4Result()));

        var result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();

        var redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);

        MiddleKpi afterMiddleKpi = middleKpiRepository.findById(middleKpiId).orElse(null);
        assertNotNull(afterMiddleKpi, "中間指標が見つかりません");
        // DBが更新されていないことを確認
        assertEquals(middleKpi.getQ1Result(), afterMiddleKpi.getQ1Result(), "Q1実績値が変更されました");

        // Q2実績値を小数点以下11桁で指定
        requestBuilder = post("/themeKpi/{themeId}/middleKpi/{middleKpiId}/result", themeId, middleKpiId)
            .param("q1Result", String.valueOf(editedMiddleKpiResultDto.getQ1Result()))
            .param("q2Result", String.valueOf("0.00000000001"))   // 小数点以下11桁
            .param("q3Result", String.valueOf(editedMiddleKpiResultDto.getQ3Result()))
            .param("q4Result", String.valueOf(editedMiddleKpiResultDto.getQ4Result()));

        result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();

        redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);

        afterMiddleKpi = middleKpiRepository.findById(middleKpiId).orElse(null);
        assertNotNull(afterMiddleKpi, "中間指標が見つかりません");
        // DBが更新されていないことを確認
        assertEquals(middleKpi.getQ2Result(), afterMiddleKpi.getQ2Result(), "Q2実績値が変更されました");

        // Q3実績値を小数点以下11桁で指定
        requestBuilder = post("/themeKpi/{themeId}/middleKpi/{middleKpiId}/result", themeId, middleKpiId)
            .param("q1Result", String.valueOf(editedMiddleKpiResultDto.getQ1Result()))
            .param("q2Result", String.valueOf(editedMiddleKpiResultDto.getQ2Result()))
            .param("q3Result", String.valueOf("0.00000000001"))   // 小数点以下11桁
            .param("q4Result", String.valueOf(editedMiddleKpiResultDto.getQ4Result()));

        result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();

        redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);

        afterMiddleKpi = middleKpiRepository.findById(middleKpiId).orElse(null);
        assertNotNull(afterMiddleKpi, "中間指標が見つかりません");
        // DBが更新されていないことを確認
        assertEquals(middleKpi.getQ3Result(), afterMiddleKpi.getQ3Result(), "Q3実績値が変更されました");

        // Q4実績値を小数点以下11桁で指定
        requestBuilder = post("/themeKpi/{themeId}/middleKpi/{middleKpiId}/result", themeId, middleKpiId)
            .param("q1Result", String.valueOf(editedMiddleKpiResultDto.getQ1Result()))
            .param("q2Result", String.valueOf(editedMiddleKpiResultDto.getQ2Result()))
            .param("q3Result", String.valueOf(editedMiddleKpiResultDto.getQ3Result()))
            .param("q4Result", String.valueOf("0.00000000001"));   // 小数点以下11桁

        result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();

        redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);

        afterMiddleKpi = middleKpiRepository.findById(middleKpiId).orElse(null);
        assertNotNull(afterMiddleKpi, "中間指標が見つかりません");
        // DBが更新されていないことを確認
        assertEquals(middleKpi.getQ4Result(), afterMiddleKpi.getQ4Result(), "Q4実績値が変更されました");
    }

    /**
     * IT149：実績値に文字列を指定して{@code /themeKpi/{themeId}/middleKpi/{middleKpiId}/result}へのPOSTリクエストを送信する。
     * DBが更新されず、{@code /themeKpi/{themeId}}へのリダイレクトを返していることを確認する。
     * @throws Exception
     */
    @Test
    @Transactional
    void testEditMiddleKpiResultErrorStringValue() throws Exception {
        // Q1実績値を文字列で指定
        var requestBuilder = post("/themeKpi/{themeId}/middleKpi/{middleKpiId}/result", themeId, middleKpiId)
            .param("q1Result", "文字列")   // 文字列を指定
            .param("q2Result", String.valueOf(editedMiddleKpiResultDto.getQ2Result()))
            .param("q3Result", String.valueOf(editedMiddleKpiResultDto.getQ3Result()))
            .param("q4Result", String.valueOf(editedMiddleKpiResultDto.getQ4Result()));

        var result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();

        var redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);

        MiddleKpi afterMiddleKpi = middleKpiRepository.findById(middleKpiId).orElse(null);
        assertNotNull(afterMiddleKpi, "中間指標が見つかりません");
        // DBが更新されていないことを確認
        assertEquals(middleKpi.getQ1Result(), afterMiddleKpi.getQ1Result(), "Q1実績値が変更されました");

        // Q2実績値を文字列で指定
        requestBuilder = post("/themeKpi/{themeId}/middleKpi/{middleKpiId}/result", themeId, middleKpiId)
            .param("q1Result", String.valueOf(editedMiddleKpiResultDto.getQ1Result()))
            .param("q2Result", "文字列")   // 文字列を指定
            .param("q3Result", String.valueOf(editedMiddleKpiResultDto.getQ3Result()))
            .param("q4Result", String.valueOf(editedMiddleKpiResultDto.getQ4Result()));

        result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();
        
        redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);

        afterMiddleKpi = middleKpiRepository.findById(middleKpiId).orElse(null);
        assertNotNull(afterMiddleKpi, "中間指標が見つかりません");
        // DBが更新されていないことを確認
        assertEquals(middleKpi.getQ2Result(), afterMiddleKpi.getQ2Result(), "Q2実績値が変更されました");

        // Q3実績値を文字列で指定
        requestBuilder = post("/themeKpi/{themeId}/middleKpi/{middleKpiId}/result", themeId, middleKpiId)
            .param("q1Result", String.valueOf(editedMiddleKpiResultDto.getQ1Result()))
            .param("q2Result", String.valueOf(editedMiddleKpiResultDto.getQ2Result()))
            .param("q3Result", "文字列")   // 文字列を指定
            .param("q4Result", String.valueOf(editedMiddleKpiResultDto.getQ4Result()));
        
        result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();
        
        redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);

        afterMiddleKpi = middleKpiRepository.findById(middleKpiId).orElse(null);
        assertNotNull(afterMiddleKpi, "中間指標が見つかりません");
        // DBが更新されていないことを確認
        assertEquals(middleKpi.getQ3Result(), afterMiddleKpi.getQ3Result(), "Q3実績値が変更されました");

        // Q4実績値を文字列で指定
        requestBuilder = post("/themeKpi/{themeId}/middleKpi/{middleKpiId}/result", themeId, middleKpiId)
            .param("q1Result", String.valueOf(editedMiddleKpiResultDto.getQ1Result()))
            .param("q2Result", String.valueOf(editedMiddleKpiResultDto.getQ2Result()))
            .param("q3Result", String.valueOf(editedMiddleKpiResultDto.getQ3Result()))
            .param("q4Result", "文字列");   // 文字列を指定
        
        result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();
        
        redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);

        afterMiddleKpi = middleKpiRepository.findById(middleKpiId).orElse(null);
        assertNotNull(afterMiddleKpi, "中間指標が見つかりません");
        // DBが更新されていないことを確認
        assertEquals(middleKpi.getQ4Result(), afterMiddleKpi.getQ4Result(), "Q4実績値が変更されました");
    }

    /**
     * IT153：存在しない中間指標のID{middlekpiId}に対し、{@code /themeKpi/{themeId}/middleKpi/{middleKpiId}}へのDELETEリクエストを送信する。
     */
    @Test
    @Transactional
    void testDeleteMiddleKpiErrorMiddleKpiId() throws Exception {
        List<MiddleKpi> beforeMiddleKpis = middleKpiRepository.findAll();
        List<OutcomeKpi> beforeOutcomeKpis = outcomeKpiRepository.findAll();
        int beforeMiddleKpiCount = beforeMiddleKpis.size();
        int beforeOutcomeKpiCount = beforeOutcomeKpis.size();
        int nonExistentMiddleKpiId = 9999; // 存在しない中間指標IDを指定

        var requestBuilder = post("/themeKpi/{themeId}/middleKpi/{middleKpiId}/delete", themeId, nonExistentMiddleKpiId);

        var result = mockMvc.perform(requestBuilder)
            .andExpect(status().is3xxRedirection())
            .andReturn();

        var redirectUrl = result.getResponse().getRedirectedUrl();
        assertNotNull(redirectUrl, "リダイレクトURLがnullです");
        assertEquals("/themeKpi/" + themeId, redirectUrl);

        List<MiddleKpi> afterMiddleKpis = middleKpiRepository.findAll();
        List<OutcomeKpi> afterOutcomeKpis = outcomeKpiRepository.findAll();
        int afterMiddleKpiCount = afterMiddleKpis.size();
        int afterOutcomeKpiCount = afterOutcomeKpis.size();
        // DBが更新されていないことを確認
        assertEquals(beforeMiddleKpiCount, afterMiddleKpiCount, "中間指標の数が変更されました");
        assertEquals(beforeOutcomeKpiCount, afterOutcomeKpiCount, "結果指標の数が変更されました");
    }
}
