package jp.co.toshiba.ditc.themekpi.integration.it1.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;

import jp.co.toshiba.ditc.themekpi.dto.KpiListItemDto;
import jp.co.toshiba.ditc.themekpi.repository.ThemeRepository;

@ActiveProfiles("it1")
@SpringBootTest
@AutoConfigureMockMvc
@Sql(scripts = "/db/insert_theme.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_CLASS)
public class KpiListControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ThemeRepository themeRepository;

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

        @SuppressWarnings("unchecked")
        var kpiList = (List<KpiListItemDto>) model.get("kpiList");
        assertNotNull(kpiList, "kpiList should not be null");

        assertEquals(expectedKpiList.size(), kpiList.size(),
                "kpiList size should match expected size. Expected: " + expectedKpiList.size() + ", Actual: "
                        + kpiList.size());

        for (int i = 0; i < Math.min(expectedKpiList.size(), kpiList.size()); i++) {
            var expectedKpi = expectedKpiList.get(i);
            var actualKpi = kpiList.get(i);

            var actualThemeId = actualKpi.getThemeId();
            var actualThemeName = actualKpi.getThemeName();

            assertEquals(expectedKpi.getId(), actualThemeId, "Kpi themeId should match at index " + i);
            assertEquals(expectedKpi.getName(), actualThemeName, "Kpi themeName should match at index " + i);
        }
    }

}