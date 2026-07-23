package jp.co.toshiba.ditc.themekpi.unit.TestFile.controller;

import jp.co.toshiba.ditc.themekpi.controller.ThemeListController;
import jp.co.toshiba.ditc.themekpi.service.ThemeKpiService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.ui.Model;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

/**
 * {@link ThemeListController} の単体テストクラス
 * コントローラの getThemeList メソッドが正しいビュー名を返すか検証
 */
class ThemeListControllerTest {

    private MockMvc mockMvc;
    /** テスト用にモック化した ThemeKpiService */
    @Mock
    private ThemeKpiService themeKpiService;

    /** テスト用にモック化した Model */
    @Mock
    private Model model;

    /** テスト対象の ThemeListController */
    @InjectMocks
    private ThemeListController themeListController;

    /**
     * 各テストの前にモックの初期化を行います。
     */
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(themeListController).build();
    }

    /**
     * getThemeListメソッドが {@code themeList} というビュー名を返すことを検証します。
     * また、ThemeKpiServiceが呼び出されていないことも確認します。
     */
    @Test
    void testGetThemeList() throws Exception {
        // Arrange
        Integer fiscalYear = 2025;
        jp.co.toshiba.ditc.themekpi.dto.ThemeSearchDto mockDto = mock(jp.co.toshiba.ditc.themekpi.dto.ThemeSearchDto.class);
        when(themeKpiService.getThemeSearch(fiscalYear)).thenReturn(mockDto);
        when(themeKpiService.getThemeListItems(fiscalYear)).thenReturn(java.util.Collections.emptyList());
        when(mockDto.getFiscalYears()).thenReturn(java.util.Collections.emptyList());
        when(mockDto.getCategories()).thenReturn(java.util.Collections.emptyList());
        when(mockDto.getMajorThemeCategories()).thenReturn(java.util.Collections.emptyList());
        when(mockDto.getSegments()).thenReturn(java.util.Collections.emptyList());
        when(mockDto.getTechDomains()).thenReturn(java.util.Collections.emptyList());
        when(mockDto.getLifeCycles()).thenReturn(java.util.Collections.emptyList());
        when(mockDto.getThemeDivisions()).thenReturn(java.util.Collections.emptyList());
        when(mockDto.getPolicies()).thenReturn(java.util.Collections.emptyList());
        when(mockDto.getDitcMembers()).thenReturn(java.util.Collections.emptyList());
        when(mockDto.getOutcomeDefinitions()).thenReturn(java.util.Collections.emptyList());

        // Act & Assert
        mockMvc.perform(MockMvcRequestBuilders.get("/themeKpi/themeList/{fiscalYear}", fiscalYear))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.view().name("themeList"));

        // ThemeKpiService.getThemeSearch, getThemeListItemsが呼ばれたことを確認
        verify(themeKpiService).getThemeSearch(fiscalYear);
        verify(themeKpiService).getThemeListItems(fiscalYear);
    }

    /**
     * redirectToDefaultYearが現在年度にリダイレクトすることを検証
     */
    @Test
    void testRedirectToDefaultYear() {
        // FiscalYear.current().getValue() の値を2025と仮定
        Model model = mock(Model.class);
        RedirectAttributes redirectAttributes = mock(RedirectAttributes.class);
        ThemeListController controller = new ThemeListController();
        // ThemeKpiServiceは不要
        String result = controller.redirectToDefaultYear(redirectAttributes, model);
        assertTrue(result.matches("redirect:/themeKpi/themeList/\\d{4}"));
        // error属性がaddFlashAttributeで呼ばれていること
        verify(redirectAttributes).addFlashAttribute(eq("error"), any());
    }
}
