
package jp.co.toshiba.ditc.themekpi.unit.TestFile.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.ui.Model;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jp.co.toshiba.ditc.themekpi.controller.LeadingKpiController;
import jp.co.toshiba.ditc.themekpi.dto.LeadingKpiInfoDto;
import jp.co.toshiba.ditc.themekpi.dto.ThemeInfoDto;
import jp.co.toshiba.ditc.themekpi.service.LeadingKpiService;
import jp.co.toshiba.ditc.themekpi.service.ThemeService;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class LeadingKpiControllerTest {

	@Mock
	private ThemeService themeService;
	@Mock
	private LeadingKpiService leadingKpiService;
	@Mock
	private Model model;
	@Mock
	private RedirectAttributes redirectAttributes;

	@InjectMocks
	private LeadingKpiController controller;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	/**
	 * GET /themeKpi/{themeId}/leadingKpi/new の画面表示テスト（MockMvc不使用）
	 */
	@Test
	void testGetNewLeadingKpiPage() {
		int themeId = 1;
		ThemeInfoDto themeInfoDto = new ThemeInfoDto();
		when(themeService.getThemeInfo(themeId)).thenReturn(themeInfoDto);

		String viewName = controller.getNewLeadingKpiPage(themeId, model);

		assertEquals("leadingKpiInput", viewName);
		verify(model).addAttribute("themeId", themeId);
		verify(model).addAttribute("themeInfo", themeInfoDto);
		verify(model).addAttribute(eq("leadingKpiInfo"), any(LeadingKpiInfoDto.class));
	}

	/**
	 * POST /themeKpi/{themeId}/leadingKpi の登録処理テスト（MockMvc不使用）
	 */
	@Test
	void testAddNewLeadingKpi() {
		int themeId = 1;
		LeadingKpiInfoDto dto = new LeadingKpiInfoDto();
		boolean proceedResultEditPage = false;
		String expectedPath = "/redirect/path";
		when(leadingKpiService.registerLeadingKpi(themeId, dto, proceedResultEditPage)).thenReturn(expectedPath);

		String result = controller.addNewLeadingKpi(themeId, dto, proceedResultEditPage, model, redirectAttributes);

		assertEquals("redirect:" + expectedPath, result);
		verify(redirectAttributes).addFlashAttribute(eq("successMessage"), anyString());
	}

	/**
	 * GET /themeKpi/{themeId}/leadingKpi/{leadingKpiId}/edit の画面表示テスト（MockMvc不使用）
	 */
	@Test
	void testGetEditLeadingKpiInfoPage() {
		int themeId = 1;
		int leadingKpiId = 10;
		ThemeInfoDto themeInfoDto = new ThemeInfoDto();
		LeadingKpiInfoDto leadingKpiInfoDto = new LeadingKpiInfoDto();
		when(themeService.getThemeInfo(themeId)).thenReturn(themeInfoDto);
		when(leadingKpiService.getLeadingKpiInfo(leadingKpiId)).thenReturn(leadingKpiInfoDto);

		String viewName = controller.getEditLeadingKpiInfoPage(themeId, leadingKpiId, model);

		assertEquals("leadingKpiInput", viewName);
		verify(model).addAttribute("themeId", themeId);
		verify(model).addAttribute("themeInfo", themeInfoDto);
		verify(model).addAttribute("leadingKpiInfo", leadingKpiInfoDto);
    }
    /**
     * POST /themeKpi/{themeId}/leadingKpi/{leadingKpiId} の編集処理テスト（MockMvc不使用）
     */
    @Test
    void testEditLeadingKpiInfo() {
        int themeId = 1;
        int leadingKpiId = 10;
        LeadingKpiInfoDto dto = new LeadingKpiInfoDto();
        boolean proceedResultEditPage = false;
        String expectedPath = "/redirect/edit/path";
        when(leadingKpiService.registerLeadingKpi(themeId, dto, proceedResultEditPage)).thenReturn(expectedPath);

        String result = controller.editLeadingKpiInfo(themeId, leadingKpiId, dto, proceedResultEditPage, model, redirectAttributes);

        assertEquals("redirect:" + expectedPath, result);
        verify(redirectAttributes).addFlashAttribute(eq("successMessage"), anyString());
    }
    /**
     * POST /themeKpi/{themeId}/leadingKpi/{leadingKpiId}/delete の削除処理テスト（MockMvc不使用）
     */
    @Test
    void testDeleteLeadingKpi() {
        int themeId = 1;
        int leadingKpiId = 10;
        // 正常系: サービスが例外を投げない場合
        doNothing().when(leadingKpiService).deleteLeadingKpi(leadingKpiId);

        String result = controller.deleteLeadingKpi(themeId, leadingKpiId, redirectAttributes, model);

        assertEquals("redirect:/themeKpi/" + themeId, result);
        verify(leadingKpiService).deleteLeadingKpi(leadingKpiId);
        verify(redirectAttributes).addFlashAttribute(eq("successMessage"), anyString());
    }
    /**
     * GET /themeKpi/{themeId}/leadingKpi/{leadingKpiId}/result の画面表示テスト（MockMvc不使用）
     */
    @Test
    void testGetEditLeadingKpiResultPage() {
        int themeId = 1;
        int leadingKpiId = 10;
		ThemeInfoDto themeInfoDto = new ThemeInfoDto();
		jp.co.toshiba.ditc.themekpi.dto.KpiResultDto kpiResultDto = new jp.co.toshiba.ditc.themekpi.dto.KpiResultDto(); // 実際はKpiResultDto型を使う
		when(themeService.getThemeInfo(themeId)).thenReturn(themeInfoDto);
		when(leadingKpiService.getLeadingKpiResult(leadingKpiId)).thenReturn(kpiResultDto);

        String viewName = controller.getEditLeadingKpiResultPage(themeId, leadingKpiId, model);

        assertEquals("kpiResult", viewName);
        verify(model).addAttribute("themeId", themeId);
        verify(model).addAttribute("themeInfo", themeInfoDto);
        verify(model).addAttribute("kpiId", leadingKpiId);
        verify(model).addAttribute("kpiResult", kpiResultDto);
        verify(model).addAttribute("from", "leading");
    }
	/**
	 * POST /themeKpi/{themeId}/leadingKpi/{leadingKpiId}/result の編集処理テスト（MockMvc不使用）
	 */
	@Test
	void testEditLeadingKpiResult() {
		int themeId = 1;
		int leadingKpiId = 10;
		jp.co.toshiba.ditc.themekpi.dto.KpiResultDto kpiResultDto = new jp.co.toshiba.ditc.themekpi.dto.KpiResultDto(); // 実際はKpiResultDto型を使う
		String expectedPath = "/redirect/result/path";
		when(leadingKpiService.updateLeadingKpiResult(themeId, leadingKpiId, kpiResultDto)).thenReturn(expectedPath);

		String result = controller.editLeadingKpiResult(themeId, leadingKpiId, kpiResultDto, model, redirectAttributes);

		assertEquals("redirect:" + expectedPath, result);
		verify(leadingKpiService).updateLeadingKpiResult(themeId, leadingKpiId, kpiResultDto);
		verify(redirectAttributes).addFlashAttribute(eq("successMessage"), anyString());
	}
}
