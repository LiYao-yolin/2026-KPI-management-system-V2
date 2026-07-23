package jp.co.toshiba.ditc.themekpi.unit.TestFile.controller;

import jp.co.toshiba.ditc.themekpi.controller.GlobalExceptionHandler;
import jp.co.toshiba.ditc.themekpi.controller.ThemeController;
import jp.co.toshiba.ditc.themekpi.dto.ThemeDropdownAttributesDto;
import jp.co.toshiba.ditc.themekpi.entity.Theme;
import jp.co.toshiba.ditc.themekpi.exception.ThemeNotFoundException;
import jp.co.toshiba.ditc.themekpi.exception.ThemeRegistrationException;
import jp.co.toshiba.ditc.themekpi.service.ThemeKpiService;
import jp.co.toshiba.ditc.themekpi.service.ThemeService;
import jp.co.toshiba.ditc.themekpi.dto.ThemeKpiDetailsDto;

import jp.co.toshiba.ditc.themekpi.unit.TestDate.ThemeDropdownAttributesDtoTestData;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.http.MediaType;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.doThrow;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.hamcrest.Matchers.hasProperty;
import static org.hamcrest.Matchers.is;

/**
 * {@link ThemeController} の単体テストクラス
 */
@ExtendWith(MockitoExtension.class)
class ThemeControllerTest {

    private MockMvc mockMvc;

    @Mock
    private ThemeService themeService;

    @Mock
    private ThemeKpiService themeKpiService;

    @InjectMocks
    private ThemeController themeController;

    @InjectMocks
    private GlobalExceptionHandler globalExceptionHandler;

    private ThemeDropdownAttributesDtoTestData themeDropdownAttributesDtoTestData = new ThemeDropdownAttributesDtoTestData();

    @Mock
    private Theme mockTheme;

    @Mock
    private ThemeKpiDetailsDto mockDetails;

    @BeforeEach
    void setUp() {
        // MockMvcを初期化
        mockMvc = MockMvcBuilders.standaloneSetup(themeController)
                .setControllerAdvice(globalExceptionHandler)
                .build();
    }

    /**
     * GET /themeKpi/new が正しくテーマ入力画面を表示することを検証
     */
    @Test
    void testGetNewThemePage() throws Exception {
        var dropdownAttributes = themeDropdownAttributesDtoTestData.normalData1();
        when(themeService.getThemeDropdownAttributes(2025))
            .thenReturn(dropdownAttributes);

        mockMvc.perform(get("/themeKpi/new"))
                .andExpect(status().isOk())
                .andExpect(view().name("themeInput"))
                .andExpect(model().attribute("theme", hasProperty("fiscalYear", is(2025))))
                .andExpect(model().attribute("dropdownAttributes", dropdownAttributes));
        
        verify(themeService, times(1)).getThemeDropdownAttributes(2025);
    }

    /**
     * GET /themeKpi/new にfiscalYearパラメータを指定した場合のテスト
     */
    @Test
    void testGetNewThemePageWithFiscalYear() throws Exception {
        var dropdownAttributes = themeDropdownAttributesDtoTestData.normalData2();
        when(themeService.getThemeDropdownAttributes(2024))
            .thenReturn(dropdownAttributes);

        mockMvc.perform(get("/themeKpi/new").param("fiscalYear", "2024"))
                .andExpect(status().isOk())
                .andExpect(view().name("themeInput"))
                .andExpect(model().attribute("theme", hasProperty("fiscalYear", is(2024))))
                .andExpect(model().attribute("dropdownAttributes", dropdownAttributes));
        
        verify(themeService, times(1)).getThemeDropdownAttributes(2024);
    }

    /**
     * POST /themeKpi でテーマ登録が成功することを検証
     */
    @Test
    void testAddNewTheme() throws Exception {
        when(themeService.registerTheme(any(Theme.class)))
            .thenReturn("/themeKpi/themeList");

        mockMvc.perform(post("/themeKpi")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .param("theme.name", "テストテーマ")
                .param("theme.fiscalYear", "2024"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/themeKpi/themeList"));
        
        verify(themeService, times(1)).registerTheme(any(Theme.class));
    }

    /**
     * POST /themeKpi でテーマ登録が失敗した場合のテスト
     */
    @Test
    void testAddNewThemeWithException() throws Exception {
        when(themeService.registerTheme(any(Theme.class)))
            .thenThrow(new ThemeRegistrationException("登録エラー"));

        mockMvc.perform(post("/themeKpi")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .param("theme.name", "テストテーマ")
                .param("theme.fiscalYear", "2024"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/themeKpi/themeList"));
        
        verify(themeService, times(1)).registerTheme(any(Theme.class));
    }

    /**
     * GET /themeKpi/{themeId} でテーマ詳細が正しく表示されることを検証
     */
    @Test
    void testGetThemeKpiDetails() throws Exception {
        when(themeKpiService.getThemeKpiDetails(1))
            .thenReturn(mockDetails);

        mockMvc.perform(get("/themeKpi/1"))
                .andExpect(status().isOk())
                .andExpect(view().name("themeAndKpiDetail"))
                .andExpect(model().attributeExists("themeKpi"));
        
        verify(themeKpiService, times(1)).getThemeKpiDetails(1);
    }

    /**
     * GET /themeKpi/{themeId} でテーマが見つからない場合のテスト
     */
    @Test
    void testGetThemeKpiDetailsNotFound() throws Exception {
        when(themeKpiService.getThemeKpiDetails(999))
            .thenThrow(new ThemeNotFoundException("テーマが見つかりません"));

        mockMvc.perform(get("/themeKpi/999"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/themeKpi/themeList"));
        
        verify(themeKpiService, times(1)).getThemeKpiDetails(999);
    }

    /**
     * GET /themeKpi/{themeId}/edit でテーマ編集画面が正しく表示されることを検証
     */
    @Test
    void testGetEditThemePage() throws Exception {
        Theme mockTheme = new Theme();
        mockTheme.setFiscalYear(2024);
        when(themeService.getTheme(1)).thenReturn(mockTheme);
        when(themeService.getThemeDropdownAttributes(2024))
            .thenReturn(new ThemeDropdownAttributesDto());

        mockMvc.perform(get("/themeKpi/1/edit"))
                .andExpect(status().isOk())
                .andExpect(view().name("themeInput"))
                .andExpect(model().attributeExists("theme"))
                .andExpect(model().attributeExists("dropdownAttributes"));
        
        verify(themeService, times(1)).getTheme(1);
        verify(themeService, times(1)).getThemeDropdownAttributes(2024);
    }

    /**
     * POST /themeKpi/{themeId} でテーマ更新が成功することを検証
     */
    @Test
    void testEditTheme() throws Exception {
        when(themeService.registerTheme(any(Theme.class)))
            .thenReturn("/themeKpi/1");

        mockMvc.perform(post("/themeKpi/1")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .param("theme.name", "更新されたテーマ")
                .param("theme.fiscalYear", "2024"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/themeKpi/1"));
        
        verify(themeService, times(1)).registerTheme(any(Theme.class));
    }

    /**
     * DELETE /themeKpi/{themeId} でテーマ削除が成功することを検証
     */
    @Test
    void testDeleteTheme() throws Exception {

        mockMvc.perform(post("/themeKpi/1/delete"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/themeKpi/themeList"));
        
        verify(themeService, times(1)).deleteTheme(1);
    }

    /**
     * DELETE /themeKpi/{themeId} でテーマが見つからない場合のテスト
     */
    @Test
    void testDeleteThemeNotFound() throws Exception {
        doThrow(new ThemeNotFoundException("テーマが見つかりません"))
            .when(themeService).deleteTheme(999);

        mockMvc.perform(post("/themeKpi/999/delete"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/themeKpi/themeList"));
        
        verify(themeService, times(1)).deleteTheme(999);
    }
}