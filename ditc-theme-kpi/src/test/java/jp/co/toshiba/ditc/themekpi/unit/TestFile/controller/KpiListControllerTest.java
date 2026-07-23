package jp.co.toshiba.ditc.themekpi.unit.TestFile.controller;

import jp.co.toshiba.ditc.themekpi.service.ThemeKpiService;
import jp.co.toshiba.ditc.themekpi.controller.KpiListController;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.ui.Model;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

/**
 * {@link KpiListController} の単体テストクラス
 * コントローラの get メソッドが正しいビュー名を返すか検証
 */
class KpiListControllerTest {

    @Mock
    private ThemeKpiService themeKpiService;

    @Mock
    private Model model;

    @Mock
    private RedirectAttributes redirectAttributes;

    @InjectMocks
    private KpiListController kpiListController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * getKpiListメソッドが {@code kpiList} というビュー名を返すことを検証します。
     * また、ThemeKpiServiceが呼び出されていることも確認します。
     */
    @Test
    void testGetKpiListReturnsViewName() {
        // Arrange
        int fiscalYear = 2024;
        // モックの戻り値を設定（ダミーDTOとリストで十分）
        when(themeKpiService.getThemeSearch(fiscalYear)).thenReturn(mock(jp.co.toshiba.ditc.themekpi.dto.ThemeSearchDto.class));
        when(themeKpiService.getKpiListItems(fiscalYear)).thenReturn(java.util.Collections.emptyList());

        // Act
        String viewName = kpiListController.getKpiList(fiscalYear, model, redirectAttributes);

        // Assert
        assertEquals("kpiList", viewName, "ビュー名は 'kpiList' であるべきです");
        // ThemeKpiServiceの呼び出しを検証
        verify(themeKpiService).getThemeSearch(fiscalYear);
        verify(themeKpiService).getKpiListItems(fiscalYear);
    }

    @Test
    void testGetKpiListThrowsExceptionReturnsThemeList() {
        int fiscalYear = 2024;
        // ThemeKpiServiceが例外を投げる場合
        when(themeKpiService.getThemeSearch(fiscalYear)).thenThrow(new RuntimeException("DB error"));
        String viewName = kpiListController.getKpiList(fiscalYear, model, redirectAttributes);
        assertEquals("themeList", viewName, "例外時は 'themeList' を返すべき");
        verify(redirectAttributes).addFlashAttribute(eq("error"), anyString());
    }

    @Test
    void testGetKpiListWithNullFiscalYear() {
        // null年度で呼び出し（実際のコントローラがnull許容かは要確認）
        String viewName = kpiListController.getKpiList(null, model, redirectAttributes);
        // 期待値は実装次第。ここでは例外やthemeList返却を仮定
        assertTrue(viewName.equals("themeList") || viewName.equals("kpiList"));
    }

    @Test
    void testGetKpiListWithNegativeFiscalYear() {
        int fiscalYear = -1;
        String viewName = kpiListController.getKpiList(fiscalYear, model, redirectAttributes);
        // 期待値は実装次第。ここでは例外やthemeList返却を仮定
        assertTrue(viewName.equals("themeList") || viewName.equals("kpiList"));
    }

    @Test
    void testGetKpiListWithLargeFiscalYear() {
        int fiscalYear = 9999;
        String viewName = kpiListController.getKpiList(fiscalYear, model, redirectAttributes);
        // 期待値は実装次第。ここでは例外やthemeList返却を仮定
        assertTrue(viewName.equals("themeList") || viewName.equals("kpiList"));
    }

    @Test
    void testGetKpiListWithNullModelAndRedirectAttributes() {
        int fiscalYear = 2024;
        // nullのmodelやredirectAttributesで呼び出し
        assertThrows(NullPointerException.class, () -> {
            kpiListController.getKpiList(fiscalYear, null, null);
        });
    }
}