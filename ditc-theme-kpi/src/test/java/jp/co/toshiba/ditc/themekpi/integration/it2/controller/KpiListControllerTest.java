package jp.co.toshiba.ditc.themekpi.integration.it2.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;

import jp.co.toshiba.ditc.themekpi.dto.KpiListItemDto;
import jp.co.toshiba.ditc.themekpi.entity.LeadingKpi;
import jp.co.toshiba.ditc.themekpi.entity.MiddleKpi;
import jp.co.toshiba.ditc.themekpi.entity.OutcomeKpi;
import jp.co.toshiba.ditc.themekpi.entity.Theme;
import jp.co.toshiba.ditc.themekpi.repository.ThemeRepository;
import jp.co.toshiba.ditc.themekpi.unit.TestDate.EntityTestDataFactory;

@ActiveProfiles("it2")
@SpringBootTest
@AutoConfigureMockMvc
@Sql(scripts = "/db/init_it2.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_CLASS)
public class KpiListControllerTest {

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
     * {@code GET /themeKpi/kpiList/にリクエストを送り、登録済みの指標情報を含む全テーマ指標情報画面を返しているかを確認する
     * （IT103）
     */
    @Test
    @Sql(scripts = {
            "/db/insert_outcome_kpi.sql",
            "/db/insert_middle_kpi.sql",
            "/db/insert_kpi_target.sql",
            "/db/insert_leading_kpi.sql"
    }, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)

    void testGetThemeKpiList() throws Exception {
        var result = mockMvc.perform(get("/themeKpi/kpiList/2025"))
                .andExpect(status().isOk())
                .andExpect(view().name("kpiList"))
                .andReturn();
        var modelAndView = result.getModelAndView();
        var model = modelAndView.getModel();

        var expectedKpiList = themeRepository.findByFiscalYear(2025);

        var kpiList = (List<KpiListItemDto>) model.get("kpiList");
        assertNotNull(kpiList, "kpiList should not be null");

        assertEquals(expectedKpiList.size(), kpiList.size(),
                "kpiList size should match expected size. Expected: " + expectedKpiList.size() + ", Actual: "
                        + kpiList.size());

        for (int i = 0; i < Math.min(expectedKpiList.size(), kpiList.size()); i++) {
            var expectedKpi = expectedKpiList.get(i);
            var actualKpi = kpiList.get(i);

            var actualThemeId = ((KpiListItemDto) actualKpi).getThemeId();
            var actualThemeName = ((KpiListItemDto) actualKpi).getThemeName();

            assertEquals(expectedKpi.getId(), actualThemeId, "Kpi themeId should match at index " + i);
            assertEquals(expectedKpi.getName(), actualThemeName, "Kpi themeName should match at index " + i);
        }
    }

}