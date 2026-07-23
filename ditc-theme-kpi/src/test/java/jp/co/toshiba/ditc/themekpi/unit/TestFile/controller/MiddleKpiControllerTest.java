package jp.co.toshiba.ditc.themekpi.unit.TestFile.controller;

import jp.co.toshiba.ditc.themekpi.controller.MiddleKpiController;
import jp.co.toshiba.ditc.themekpi.unit.TestDate.OutcomeMiddleKpiInfoDtoTestData;
import jp.co.toshiba.ditc.themekpi.unit.TestDate.EntityTestDataFactory;
import jp.co.toshiba.ditc.themekpi.unit.TestDate.KpiResultDtoTestData;
import jp.co.toshiba.ditc.themekpi.unit.TestDate.ThemeInfoDtoTestData;
import jp.co.toshiba.ditc.themekpi.dto.ThemeInfoDto;
import jp.co.toshiba.ditc.themekpi.entity.KpiDefinition;
import jp.co.toshiba.ditc.themekpi.dto.OutcomeMiddleKpiInfoDto;
import jp.co.toshiba.ditc.themekpi.dto.KpiResultDto;
import jp.co.toshiba.ditc.themekpi.service.OutcomeMiddleKpiService;
import jp.co.toshiba.ditc.themekpi.service.ThemeService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ui.Model;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.test.context.ActiveProfiles;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.spy;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.ArgumentMatchers.eq;

import java.util.List;
import java.io.IOException;
import java.math.BigDecimal;

/**
 * {@code MiddleKpiController} の単体テストクラス
 */
@ActiveProfiles("test")
@ExtendWith(MockitoExtension.class)
public class MiddleKpiControllerTest {

    OutcomeMiddleKpiInfoDtoTestData testData = new OutcomeMiddleKpiInfoDtoTestData(); 

    KpiResultDtoTestData testData2 = new KpiResultDtoTestData();

    ThemeInfoDtoTestData testData3 = new ThemeInfoDtoTestData();

    @Mock
    private ThemeService themeService;

    @Mock
    private OutcomeMiddleKpiService outcomeMiddleKpiService;

    // テスト用にモック化した Model
    @Mock
    private Model model;

    // テスト用にモック化した RedirectAttributes
    @Mock
    private RedirectAttributes redirectAttributes;

    // テスト対象のコントローラ初期化
    @InjectMocks
    private MiddleKpiController middleKpiController;

    // Mock初期化
    @BeforeEach
    void setUp() {
        
    }

    /**
     * getNewOutcomeMiddleKpiPageメソッドのテスト
     * 正しいビュー名が返されることを検証し、モデルに適切な属性が設定されることを確認
     */
    @Test
    public void testGetNewOutcomeMiddleKpiPage() throws IOException {
        // テストデータの準備
        Integer themeId = EntityTestDataFactory.createThemeTestData().get(0).getId();
        ThemeInfoDto themeInfoDto = testData3.normalData1();
        List<KpiDefinition> kpiDefinitions = EntityTestDataFactory.createKpiDefinitionTestData();
        
        // モックの設定
        when(themeService.getThemeInfo(themeId)).thenReturn(themeInfoDto);
        when(outcomeMiddleKpiService.getOutcomeKpiDefinitions(themeInfoDto.getFiscalYear())).thenReturn(kpiDefinitions);

        // メソッド実行
        String viewName = middleKpiController.getNewOutcomeMiddleKpiPage(themeId, model);
        
        // 検証
        assertEquals("outcomeMiddleKpiInput", viewName, "期待されるビュー名が返されませんでした。");
        
        // Serviceメソッド、DTOメソッドが正しい引数で呼ばれることを確認
        verify(themeService).getThemeInfo(themeId);
        verify(outcomeMiddleKpiService).getOutcomeKpiDefinitions(themeInfoDto.getFiscalYear());
        
        // モデルに適切な属性が設定されることを確認
        verify(model).addAttribute(eq("themeId"), eq(themeId));
        verify(model).addAttribute(eq("themeInfo"), eq(themeInfoDto));
        verify(model).addAttribute(eq("kpiDefinitions"), eq(kpiDefinitions));
        
        // outcomeMiddleKpiInfoのbaselineValueがBigDecimal.ZEROに設定されているかを確認
        verify(model).addAttribute(eq("outcomeMiddleKpiInfo"), argThat(dto -> 
            dto instanceof OutcomeMiddleKpiInfoDto && 
            BigDecimal.ZERO.compareTo(((OutcomeMiddleKpiInfoDto) dto).getBaselineValue()) == 0
        ));
    }

    /**
     * getEditOutcomeMiddleKpiInfoPageメソッドのテスト
     * 正しいビュー名が返されることを検証
     */
    @Test
    public void testGetEditOutcomeMiddleKpiInfoPage() throws IOException {
        // テストデータの準備
        Integer themeId = EntityTestDataFactory.createThemeTestData().get(0).getId();
        Integer middleKpiId = EntityTestDataFactory.createMiddleKpiTestData().get(0).getId();
        ThemeInfoDto themeInfoDto = testData3.normalData1();
        OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = testData.normalData1();
        List<KpiDefinition> kpiDefinitions = EntityTestDataFactory.createKpiDefinitionTestData();

        // モックの設定
        when(themeService.getThemeInfo(themeId)).thenReturn(themeInfoDto);
        when(outcomeMiddleKpiService.getOutcomeMiddleKpiInfo(middleKpiId)).thenReturn(outcomeMiddleKpiInfoDto);
        when(outcomeMiddleKpiService.getOutcomeKpiDefinitions(themeInfoDto.getFiscalYear())).thenReturn(kpiDefinitions);

        // メソッド実行
        String viewName = middleKpiController.getEditOutcomeMiddleKpiInfoPage(themeId, middleKpiId, model);

        // 検証
        assertEquals("outcomeMiddleKpiInput", viewName, "期待されるビュー名が返されませんでした。");

        // Serviceメソッドが正しい引数で呼ばれることを確認
        verify(themeService).getThemeInfo(themeId);
        verify(outcomeMiddleKpiService).getOutcomeMiddleKpiInfo(middleKpiId);
        verify(outcomeMiddleKpiService).getOutcomeKpiDefinitions(themeInfoDto.getFiscalYear());

        // モデルに適切な属性が設定されることを確認
        verify(model).addAttribute(eq("themeId"), eq(themeId));
        verify(model).addAttribute(eq("themeInfo"), eq(themeInfoDto));
        verify(model).addAttribute(eq("kpiDefinitions"), eq(kpiDefinitions));
        verify(model).addAttribute(eq("outcomeMiddleKpiInfo"), eq(outcomeMiddleKpiInfoDto));
    }

    /**
     * addNewOutcomeMiddleKpiメソッドのテスト
     */
    @Test
    public void testAddNewOutcomeMiddleKpi() throws IOException {
        // テストデータの準備
        Integer themeId = EntityTestDataFactory.createThemeTestData().get(0).getId();
        Integer middleKpiId = EntityTestDataFactory.createMiddleKpiTestData().get(0).getId();
        OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = testData.normalData1();
        outcomeMiddleKpiInfoDto.setMiddleKpiId(null); // フォームから渡されるDTOなのでIDはnull
        outcomeMiddleKpiInfoDto.setOutcomeKpiDefinitionId(null);  // フォームから渡されるDTOなのでIDはnull
        boolean proceedResultEditPage = true;
        String expectedPath = "/themeKpi/" + themeId + "/middleKpi/" + middleKpiId + "/result";

        // モックの設定
        when(outcomeMiddleKpiService.registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto, proceedResultEditPage))
                .thenReturn(expectedPath);

        // メソッド実行
        String path = middleKpiController.addNewOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto, proceedResultEditPage, model, redirectAttributes);

        // 検証
        assertEquals("redirect:" + expectedPath, path, "期待されるパスが返されませんでした。");

        // Serviceメソッドが正しい引数で呼ばれることを確認
        verify(outcomeMiddleKpiService).registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto, proceedResultEditPage);
        
        // 成功メッセージが設定されることを確認
        verify(redirectAttributes).addFlashAttribute("successMessage", "中間指標を登録しました。");
    }

    /**
     * editOutcomeMiddleKpiInfoメソッドのテスト
     */
    @Test
    public void testEditOutcomeMiddleKpiInfo() throws IOException {
        // テストデータの準備
        Integer themeId = EntityTestDataFactory.createThemeTestData().get(0).getId();
        Integer middleKpiId = EntityTestDataFactory.createMiddleKpiTestData().get(0).getId();
        OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = testData.normalData1();
        outcomeMiddleKpiInfoDto.setMiddleKpiId(null); // フォームから渡されるDTOなのでIDはnull
        outcomeMiddleKpiInfoDto.setOutcomeKpiDefinitionId(null);  // フォームから渡されるDTOなのでIDはnull
        outcomeMiddleKpiInfoDto = spy(outcomeMiddleKpiInfoDto); // DTOをスパイ化してsetMiddleKpiIdの呼び出しを検証
        boolean proceedResultEditPage = true;
        String expectedPath = "/themeKpi/" + themeId + "/middleKpi/" + middleKpiId + "/result";

        // モックの設定
        when(outcomeMiddleKpiService.registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto, proceedResultEditPage))
                .thenReturn(expectedPath);

        // メソッド実行
        String path = middleKpiController.editOutcomeMiddleKpiInfo(themeId, middleKpiId, outcomeMiddleKpiInfoDto, proceedResultEditPage, model, redirectAttributes);
        
        // 検証
        assertEquals("redirect:" + expectedPath, path, "期待されるパスが返されませんでした。");

        // Serviceメソッド、DTOメソッドが正しい引数で呼ばれることを確認
        verify(outcomeMiddleKpiInfoDto).setMiddleKpiId(middleKpiId);
        verify(outcomeMiddleKpiService).registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto, proceedResultEditPage);

        // 成功メッセージが設定されることを確認
        verify(redirectAttributes).addFlashAttribute("successMessage", "中間指標を更新しました。");
    }

    /**
     * deleteMiddleKpiメソッドのテスト
     */
    @Test
    public void testDeleteMiddleKpi() throws IOException {
        // テストデータの準備
        Integer themeId = EntityTestDataFactory.createThemeTestData().get(0).getId();
        Integer middleKpiId = EntityTestDataFactory.createMiddleKpiTestData().get(0).getId();
        String expectedPath = "/themeKpi/" + themeId;

        // メソッド実行
        String path = middleKpiController.deleteMiddleKpi(themeId, middleKpiId, model, redirectAttributes);

        // 検証
        assertEquals("redirect:" + expectedPath, path, "期待されるパスが返されませんでした。");

        // Serviceメソッドが正しい引数で呼ばれることを確認
        verify(outcomeMiddleKpiService).deleteMiddleKpi(middleKpiId);

        // 成功メッセージが設定されることを確認
        verify(redirectAttributes).addFlashAttribute("successMessage", "中間指標を削除しました。");
    }

    /**
     * getEditMiddleKpiResultPageメソッドのテスト
     */
    @Test
    public void testGetEditMiddleKpiResultPage() throws IOException {
        // テストデータの準備
        Integer themeId = EntityTestDataFactory.createThemeTestData().get(0).getId();
        Integer middleKpiId = EntityTestDataFactory.createMiddleKpiTestData().get(0).getId();
        ThemeInfoDto themeInfoDto = testData3.normalData1();
        KpiResultDto middleKpiResultDto = testData2.normalData1();

        // モックの設定
        when(themeService.getThemeInfo(themeId)).thenReturn(themeInfoDto);
        when(outcomeMiddleKpiService.getMiddleKpiResult(middleKpiId)).thenReturn(middleKpiResultDto);

        // メソッド実行
        String viewName = middleKpiController.getEditMiddleKpiResultPage(themeId, middleKpiId, model);

        // 検証
        assertEquals("kpiResult", viewName, "期待されるビュー名が返されませんでした。");

        // Serviceメソッドが正しい引数で呼ばれることを確認
        verify(themeService).getThemeInfo(themeId);
        verify(outcomeMiddleKpiService).getMiddleKpiResult(middleKpiId);

        // モデルに適切な属性が設定されることを確認
        verify(model).addAttribute(eq("themeId"), eq(themeId));
        verify(model).addAttribute(eq("themeInfo"), eq(themeInfoDto));
        verify(model).addAttribute(eq("kpiResult"), eq(middleKpiResultDto));
        verify(model).addAttribute(eq("kpiId"), eq(middleKpiId));
        verify(model).addAttribute("from", "middle");
    }

    /**
     * editMiddleKpiResultメソッドのテスト
     */
    @Test
    public void testEditMiddleKpiResult() throws IOException {
        // テストデータの準備
        Integer themeId = EntityTestDataFactory.createThemeTestData().get(0).getId();
        Integer middleKpiId = EntityTestDataFactory.createMiddleKpiTestData().get(0).getId();
        KpiResultDto middleKpiResultDto = testData2.normalData1();
        String expectedPath = "/themeKpi/" + themeId + "/middleKpi/" + middleKpiId + "/edit";

        // モックの設定
        when(outcomeMiddleKpiService.updateMiddleKpiResult(themeId, middleKpiId, middleKpiResultDto))
                .thenReturn(expectedPath);
        
        // メソッド実行
        String path = middleKpiController.editMiddleKpiResult(themeId, middleKpiId, middleKpiResultDto, model, redirectAttributes);

        // 検証
        assertEquals("redirect:" + expectedPath, path, "期待されるパスが返されませんでした。");

        // Serviceメソッドが正しい引数で呼ばれることを確認
        verify(outcomeMiddleKpiService).updateMiddleKpiResult(themeId, middleKpiId, middleKpiResultDto);

        // 成功メッセージが設定されることを確認
        verify(redirectAttributes).addFlashAttribute("successMessage", "中間指標の実績値を更新しました。");
    }
}