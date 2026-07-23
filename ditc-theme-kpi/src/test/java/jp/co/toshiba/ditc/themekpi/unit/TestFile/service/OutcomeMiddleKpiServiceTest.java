package jp.co.toshiba.ditc.themekpi.unit.TestFile.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.context.ActiveProfiles;

import jp.co.toshiba.ditc.themekpi.dto.OutcomeMiddleKpiInfoDto;
import jp.co.toshiba.ditc.themekpi.dto.KpiResultDto;
import jp.co.toshiba.ditc.themekpi.entity.*;
import jp.co.toshiba.ditc.themekpi.exception.ThemeRegistrationException;
import jp.co.toshiba.ditc.themekpi.repository.*;
import jp.co.toshiba.ditc.themekpi.service.OutcomeMiddleKpiService;
import jp.co.toshiba.ditc.themekpi.unit.TestDate.*;
import jp.co.toshiba.ditc.themekpi.util.*;

@ActiveProfiles("test")
@ExtendWith(MockitoExtension.class)
public class OutcomeMiddleKpiServiceTest {

    @InjectMocks
    private OutcomeMiddleKpiService outcomeMiddleKpiService;

    @Mock
    private ThemeRepository themeRepository;
    
    @Mock
    private KpiDefinitionRepository kpiDefinitionRepository;
    
    @Mock
    private KpiTargetRepository kpiTargetRepository;
    
    @Mock
    private MiddleKpiRepository middleKpiRepository;
    
    @Mock
    private OutcomeKpiRepository outcomeKpiRepository;

    private Integer themeId;
    private Integer outcomeKpiId;
    private Integer middleKpiId;
    private Integer kpiDefinitionId;
    private Theme theme;
    private KpiDefinition kpiDefinition;
    private OutcomeKpi outcomeKpi;
    private MiddleKpi middleKpi;
    private OutcomeMiddleKpiInfoDtoTestData outcomeMiddleKpiInfoDtoGenerator;
    private KpiResultDtoTestData middleKpiResultDtoGenerator;

    @BeforeEach
    void setUp() throws IOException {
        // テーマの設定
        theme = EntityTestDataFactory.createThemeTestData().get(0);
        themeId = theme.getId();
        
        // 結果指標定義の設定
        kpiDefinition = EntityTestDataFactory.createKpiDefinitionTestData().get(0);
        kpiDefinitionId = kpiDefinition.getId();

        // 結果指標の設定
        outcomeKpi = EntityTestDataFactory.createOutcomeKpiTestData().get(0);
        outcomeKpiId = outcomeKpi.getId();
        
        // 中間指標の設定
        middleKpi = EntityTestDataFactory.createMiddleKpiTestData().get(0);
        middleKpiId = middleKpi.getId();

        // outcomeMiddleKpiInfoDtoの設定
        outcomeMiddleKpiInfoDtoGenerator = new OutcomeMiddleKpiInfoDtoTestData();
        
        // middleKpiResultDtoの設定
        middleKpiResultDtoGenerator = new KpiResultDtoTestData();
    }

    /**
     * 正常系テスト: 新規登録で詳細画面に遷移
     */
    @Test
    void testRegisterOutcomeMiddleKpi_Success_NewRegistration_ToDetailPage() {
        // テストデータ
        OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = outcomeMiddleKpiInfoDtoGenerator.normalData1();
        // 新規登録の場合は中間指標IDをnullに設定
        outcomeMiddleKpiInfoDto.setMiddleKpiId(null);
        boolean proceedResultEditPage = false;

        // リポジトリのモック設定
        when(themeRepository.existsById(themeId)).thenReturn(true);
        when(themeRepository.getThemeFiscalYearById(kpiDefinitionId)).thenReturn(2025);
        when(kpiDefinitionRepository.findById(any(Integer.class))).thenReturn(Optional.of(kpiDefinition));
        when(outcomeKpiRepository.save(any(OutcomeKpi.class))).thenReturn(outcomeKpi);
        when(middleKpiRepository.save(any(MiddleKpi.class))).thenReturn(middleKpi);
        when(kpiTargetRepository.saveAll(anyList())).thenReturn(middleKpi.getKpiTargets());
        
        // OutcomeMiddleKpiServiceのメソッドをモック化
        var serviceSpy = spy(outcomeMiddleKpiService);
        // バリデーションで使用されるメソッドをモック化してテスト対象外にする
        doReturn(kpiDefinition).when(serviceSpy).getOutcomeKpiDefinitionById(any(Integer.class));
        doReturn(new YearRange(kpiDefinition.getStartYear(), kpiDefinition.getEndYear())).when(serviceSpy).getOutcomeKpiYearRangeByThemeId(any(Integer.class));

        // When
        String result = serviceSpy.registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto, proceedResultEditPage);

        // Then
        assertEquals("/themeKpi/" + themeId, result);
        
        // リポジトリメソッドの呼び出し確認
        verify(themeRepository).existsById(themeId);
        verify(kpiDefinitionRepository).findById(any(Integer.class));
        verify(outcomeKpiRepository).save(any(OutcomeKpi.class));
        verify(middleKpiRepository).save(any(MiddleKpi.class));
        verify(kpiTargetRepository).saveAll(anyList());
        
        // 中間指標の情報が正しく設定されているかの確認
        verify(middleKpiRepository).save(argThat(savedMiddleKpi -> 
            savedMiddleKpi.getDefinition().equals(outcomeMiddleKpiInfoDto.getMiddleKpiDefinition()) &&
            savedMiddleKpi.getMeasurementItem().equals(outcomeMiddleKpiInfoDto.getMeasurementItem()) &&
            savedMiddleKpi.getUnit().equals(outcomeMiddleKpiInfoDto.getUnit()) &&
            savedMiddleKpi.getBaselineValue().compareTo(outcomeMiddleKpiInfoDto.getBaselineValue()) == 0 &&
            savedMiddleKpi.getLastYearValue().compareTo(outcomeMiddleKpiInfoDto.getLastYearValue()) == 0 &&
            savedMiddleKpi.getFirstHalfTarget().compareTo(outcomeMiddleKpiInfoDto.getFirstHalfTarget()) == 0 &&
            savedMiddleKpi.getAnnualTarget().compareTo(outcomeMiddleKpiInfoDto.getAnnualTarget()) == 0 &&
            savedMiddleKpi.getOutcomeKpi().getId().equals(outcomeKpi.getId())
        ));
        
        // 結果指標の情報が正しく設定されているかの確認
        verify(outcomeKpiRepository).save(argThat(savedOutcomeKpi -> 
            savedOutcomeKpi.getTheme().getId().equals(theme.getId()) &&
            savedOutcomeKpi.getKpiDefinition().getId().equals(kpiDefinition.getId())
        ));
        
        // KpiTargetの情報が正しく設定されているかの確認
        verify(kpiTargetRepository).saveAll(argThat(savedKpiTargets -> {
            List<KpiTarget> targets = (List<KpiTarget>) savedKpiTargets;
            List<List<String>> expectedBusinessProjects = outcomeMiddleKpiInfoDto.getMiddleBusinessProject();
            return targets.size() == expectedBusinessProjects.size() &&
                    targets.get(0).getBusinessDivision().equals(expectedBusinessProjects.get(0).get(0)) &&
                    targets.get(0).getProject().equals(expectedBusinessProjects.get(0).get(1)) &&
                    targets.get(1).getBusinessDivision().equals(expectedBusinessProjects.get(1).get(0)) &&
                    targets.get(1).getProject().equals(expectedBusinessProjects.get(1).get(1)) &&
                    targets.get(0).getMiddleKpi().getId().equals(middleKpi.getId()) &&
                    targets.get(1).getMiddleKpi().getId().equals(middleKpi.getId());
        }));

        // サービスメソッドの呼び出し確認
        verify(serviceSpy).getOutcomeKpiDefinitionById(any(Integer.class));
        verify(serviceSpy).getOutcomeKpiYearRangeByThemeId(any(Integer.class));
    }

    /**
     * 正常系テスト: 新規登録で実績値入力画面に遷移
     */
    @Test
    void testRegisterOutcomeMiddleKpi_Success_NewRegistration_ToResultEditPage() {
        // テストデータ
        OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = outcomeMiddleKpiInfoDtoGenerator.normalData1();
        // 新規登録の場合は中間指標IDをnullに設定
        outcomeMiddleKpiInfoDto.setMiddleKpiId(null);
        boolean proceedResultEditPage = true;

        // リポジトリのモック設定
        when(themeRepository.existsById(themeId)).thenReturn(true);
        when(themeRepository.getThemeFiscalYearById(kpiDefinitionId)).thenReturn(2025);
        when(kpiDefinitionRepository.findById(any(Integer.class))).thenReturn(Optional.of(kpiDefinition));
        when(outcomeKpiRepository.save(any(OutcomeKpi.class))).thenReturn(outcomeKpi);
        when(middleKpiRepository.save(any(MiddleKpi.class))).thenReturn(middleKpi);
        when(kpiTargetRepository.saveAll(anyList())).thenReturn(middleKpi.getKpiTargets());
        
        // OutcomeMiddleKpiServiceのメソッドをモック化
        var serviceSpy = spy(outcomeMiddleKpiService);
        // バリデーションで使用されるメソッドをモック化してテスト対象外にする
        doReturn(kpiDefinition).when(serviceSpy).getOutcomeKpiDefinitionById(any(Integer.class));
        doReturn(new YearRange(kpiDefinition.getStartYear(), kpiDefinition.getEndYear())).when(serviceSpy).getOutcomeKpiYearRangeByThemeId(any(Integer.class));

        // When
        String result = serviceSpy.registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto, proceedResultEditPage);

        // Then
        assertEquals("/themeKpi/" + themeId + "/middleKpi/" + middleKpiId + "/result", result);
        
        // リポジトリメソッドの呼び出し確認
        verify(themeRepository).existsById(themeId);
        verify(kpiDefinitionRepository).findById(any(Integer.class));
        verify(outcomeKpiRepository).save(any(OutcomeKpi.class));
        verify(middleKpiRepository).save(any(MiddleKpi.class));
        verify(kpiTargetRepository).saveAll(anyList());
        
        // 中間指標の情報が正しく設定されているかの確認
        verify(middleKpiRepository).save(argThat(savedMiddleKpi -> 
            savedMiddleKpi.getDefinition().equals(outcomeMiddleKpiInfoDto.getMiddleKpiDefinition()) &&
            savedMiddleKpi.getMeasurementItem().equals(outcomeMiddleKpiInfoDto.getMeasurementItem()) &&
            savedMiddleKpi.getUnit().equals(outcomeMiddleKpiInfoDto.getUnit()) &&
            savedMiddleKpi.getBaselineValue().compareTo(outcomeMiddleKpiInfoDto.getBaselineValue()) == 0 &&
            savedMiddleKpi.getLastYearValue().compareTo(outcomeMiddleKpiInfoDto.getLastYearValue()) == 0 &&
            savedMiddleKpi.getFirstHalfTarget().compareTo(outcomeMiddleKpiInfoDto.getFirstHalfTarget()) == 0 &&
            savedMiddleKpi.getAnnualTarget().compareTo(outcomeMiddleKpiInfoDto.getAnnualTarget()) == 0 &&
            savedMiddleKpi.getOutcomeKpi().getId().equals(outcomeKpi.getId())
        ));
        
        // 結果指標の情報が正しく設定されているかの確認
        verify(outcomeKpiRepository).save(argThat(savedOutcomeKpi -> 
            savedOutcomeKpi.getTheme().getId().equals(theme.getId()) &&
            savedOutcomeKpi.getKpiDefinition().getId().equals(kpiDefinition.getId())
        ));
        
        // KpiTargetの情報が正しく設定されているかの確認
        verify(kpiTargetRepository).saveAll(argThat(savedKpiTargets -> {
            List<KpiTarget> targets = (List<KpiTarget>) savedKpiTargets;
            List<List<String>> expectedBusinessProjects = outcomeMiddleKpiInfoDto.getMiddleBusinessProject();
            return targets.size() == expectedBusinessProjects.size() &&
                    targets.get(0).getBusinessDivision().equals(expectedBusinessProjects.get(0).get(0)) &&
                    targets.get(0).getProject().equals(expectedBusinessProjects.get(0).get(1)) &&
                    targets.get(1).getBusinessDivision().equals(expectedBusinessProjects.get(1).get(0)) &&
                    targets.get(1).getProject().equals(expectedBusinessProjects.get(1).get(1)) &&
                    targets.get(0).getMiddleKpi().getId().equals(middleKpi.getId()) &&
                    targets.get(1).getMiddleKpi().getId().equals(middleKpi.getId());
        }));

        // サービスメソッドの呼び出し確認
        verify(serviceSpy).getOutcomeKpiDefinitionById(any(Integer.class));
        verify(serviceSpy).getOutcomeKpiYearRangeByThemeId(any(Integer.class));
    }

    /**
     * 異常系テスト（上限）: 新規登録
     */
    @Test
    void testRegisterOutcomeMiddleKpiNegativeUpperLimit() {
        Exception ex;

        var serviceSpy = spy(outcomeMiddleKpiService);
        // サービスメソッドをモック化してテスト対象外にする
        doReturn(kpiDefinition).when(serviceSpy).getOutcomeKpiDefinitionById(any(Integer.class));

        // middleKpiDefinitionの上限
        ex = assertThrows(ThemeRegistrationException.class, () -> {
            OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = outcomeMiddleKpiInfoDtoGenerator.normalData1();
            outcomeMiddleKpiInfoDto.setMiddleKpiDefinition(outcomeMiddleKpiInfoDtoGenerator.makeErrorUpperData(0, 0).getMiddleKpiDefinition());
            outcomeMiddleKpiInfoDto.setMiddleKpiId(middleKpiId);
            outcomeMiddleKpiInfoDto.setOutcomeKpiDefinitionId(kpiDefinitionId);
            serviceSpy.registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto, false);
        });
        assertEquals(outcomeMiddleKpiInfoDtoGenerator.makeErrorUpperData(0, 0).getMiddleKpiDefinition() + ": 中間指標定義は200文字以内で入力してください。", ex.getMessage());
        // middleBusinessProjectの上限
        ex = assertThrows(ThemeRegistrationException.class, () -> {
            OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = outcomeMiddleKpiInfoDtoGenerator.normalData1();
            outcomeMiddleKpiInfoDto.setMiddleBusinessProject(outcomeMiddleKpiInfoDtoGenerator.makeErrorUpperData(1, 0).getMiddleBusinessProject());
            outcomeMiddleKpiInfoDto.setMiddleKpiId(middleKpiId);
            outcomeMiddleKpiInfoDto.setOutcomeKpiDefinitionId(kpiDefinitionId);
            serviceSpy.registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto, false);
        });
        assertEquals("売上高の変化を測定する中間指標: 評価対象事業部名称・またはプロジェクト名称20文字以内で入力してください。", ex.getMessage());
        // measurementItemの上限
        ex = assertThrows(ThemeRegistrationException.class, () -> {
            OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = outcomeMiddleKpiInfoDtoGenerator.normalData1();
            outcomeMiddleKpiInfoDto.setMeasurementItem(outcomeMiddleKpiInfoDtoGenerator.makeErrorUpperData(2, 0).getMeasurementItem());
            outcomeMiddleKpiInfoDto.setMiddleKpiId(middleKpiId);
            outcomeMiddleKpiInfoDto.setOutcomeKpiDefinitionId(kpiDefinitionId);
            serviceSpy.registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto, false);
        });
        assertEquals("売上高の変化を測定する中間指標: 計測項目は100文字以内で入力してください。", ex.getMessage());
        // lastYearValueの上限（整数21桁）
        ex = assertThrows(ThemeRegistrationException.class, () -> {
            OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = outcomeMiddleKpiInfoDtoGenerator.normalData1();
            outcomeMiddleKpiInfoDto.setLastYearValue(ErrorUpperData.ErrorNumber1);
            outcomeMiddleKpiInfoDto.setMiddleKpiId(middleKpiId);
            outcomeMiddleKpiInfoDto.setOutcomeKpiDefinitionId(kpiDefinitionId);
            serviceSpy.registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto, false);
        });
        assertEquals("売上高の変化を測定する中間指標: 前年度末現状値は整数が10桁以内で入力してください。", ex.getMessage());

        // lastYearValueの上限（小数11桁）
        ex = assertThrows(ThemeRegistrationException.class, () -> {
            OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = outcomeMiddleKpiInfoDtoGenerator.normalData1();
            outcomeMiddleKpiInfoDto.setLastYearValue(ErrorUpperData.ErrorNumber2);
            outcomeMiddleKpiInfoDto.setMiddleKpiId(middleKpiId);
            outcomeMiddleKpiInfoDto.setOutcomeKpiDefinitionId(kpiDefinitionId);
            serviceSpy.registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto, false);
        });
        assertEquals("売上高の変化を測定する中間指標: 前年度末現状値は小数が10桁以内で入力してください。", ex.getMessage());

        // firstHalfTargetの上限（整数21桁）
        ex = assertThrows(ThemeRegistrationException.class, () -> {
            OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = outcomeMiddleKpiInfoDtoGenerator.normalData1();
            outcomeMiddleKpiInfoDto.setFirstHalfTarget(ErrorUpperData.ErrorNumber1);
            outcomeMiddleKpiInfoDto.setMiddleKpiId(middleKpiId);
            outcomeMiddleKpiInfoDto.setOutcomeKpiDefinitionId(kpiDefinitionId);
            serviceSpy.registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto, false);
        });
        assertEquals("売上高の変化を測定する中間指標: 上期目標値は整数が10桁以内で入力してください。", ex.getMessage());

        // firstHalfTargetの上限（小数11桁）
        ex = assertThrows(ThemeRegistrationException.class, () -> {
            OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = outcomeMiddleKpiInfoDtoGenerator.normalData1();
            outcomeMiddleKpiInfoDto.setFirstHalfTarget(ErrorUpperData.ErrorNumber2);
            outcomeMiddleKpiInfoDto.setMiddleKpiId(middleKpiId);
            outcomeMiddleKpiInfoDto.setOutcomeKpiDefinitionId(kpiDefinitionId);
            serviceSpy.registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto, false);
        });
        assertEquals("売上高の変化を測定する中間指標: 上期目標値は小数が10桁以内で入力してください。", ex.getMessage());

        // annualTargetの上限（整数21桁）
        ex = assertThrows(ThemeRegistrationException.class, () -> {
            OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = outcomeMiddleKpiInfoDtoGenerator.normalData1();
            outcomeMiddleKpiInfoDto.setAnnualTarget(ErrorUpperData.ErrorNumber1);
            outcomeMiddleKpiInfoDto.setMiddleKpiId(middleKpiId);
            outcomeMiddleKpiInfoDto.setOutcomeKpiDefinitionId(kpiDefinitionId);
            serviceSpy.registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto, false);
        });
        assertEquals("売上高の変化を測定する中間指標: 年度末目標値は整数が10桁以内で入力してください。", ex.getMessage());

        // annualTargetの上限（小数11桁）
        ex = assertThrows(ThemeRegistrationException.class, () -> {
            OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = outcomeMiddleKpiInfoDtoGenerator.normalData1();
            outcomeMiddleKpiInfoDto.setAnnualTarget(ErrorUpperData.ErrorNumber2);
            outcomeMiddleKpiInfoDto.setMiddleKpiId(middleKpiId);
            outcomeMiddleKpiInfoDto.setOutcomeKpiDefinitionId(kpiDefinitionId);
            serviceSpy.registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto, false);
        });
        assertEquals("売上高の変化を測定する中間指標: 年度末目標値は小数が10桁以内で入力してください。", ex.getMessage());

        // 基準値の上限（整数21桁）
        ex = assertThrows(ThemeRegistrationException.class, () -> {
            OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = outcomeMiddleKpiInfoDtoGenerator.normalData1();
            outcomeMiddleKpiInfoDto.setBaselineValue(ErrorUpperData.ErrorNumber1);
            outcomeMiddleKpiInfoDto.setMiddleKpiId(middleKpiId);
            outcomeMiddleKpiInfoDto.setOutcomeKpiDefinitionId(kpiDefinitionId);
            serviceSpy.registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto, false);
        });
        assertEquals("売上高の変化を測定する中間指標: 基準値は整数が10桁以内で入力してください。", ex.getMessage());

        // 基準値の上限（小数11桁）
        ex = assertThrows(ThemeRegistrationException.class, () -> {
            OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = outcomeMiddleKpiInfoDtoGenerator.normalData1();
            outcomeMiddleKpiInfoDto.setBaselineValue(ErrorUpperData.ErrorNumber2);
            outcomeMiddleKpiInfoDto.setMiddleKpiId(middleKpiId);
            outcomeMiddleKpiInfoDto.setOutcomeKpiDefinitionId(kpiDefinitionId);
            serviceSpy.registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto, false);
        });
        assertEquals("売上高の変化を測定する中間指標: 基準値は小数が10桁以内で入力してください。", ex.getMessage());

        // 単位の上限
        ex = assertThrows(ThemeRegistrationException.class, () -> {
            OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = outcomeMiddleKpiInfoDtoGenerator.normalData1();
            outcomeMiddleKpiInfoDto.setUnit(outcomeMiddleKpiInfoDtoGenerator.makeErrorUpperData(7, 0).getUnit());
            outcomeMiddleKpiInfoDto.setMiddleKpiId(middleKpiId);
            outcomeMiddleKpiInfoDto.setOutcomeKpiDefinitionId(kpiDefinitionId);
            serviceSpy.registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto, false);
        });
        assertEquals("売上高の変化を測定する中間指標: 測定単位は10文字以内で入力してください。", ex.getMessage());
    }

    /**
     * 異常系テスト（下限）: 新規登録
     */
    @Test
    void testRegisterOutcomeMiddleKpiNegativeLowerLimit() {
        Exception ex;
        lenient().when(themeRepository.getThemeFiscalYearById(any(Integer.class))).thenReturn(2025);

        var serviceSpy = spy(outcomeMiddleKpiService);
        // サービスメソッドをモック化してテスト対象外にする
        lenient().doReturn(kpiDefinition).when(serviceSpy).getOutcomeKpiDefinitionById(any(Integer.class));
        lenient().doReturn(new YearRange(2000, 2040)).when(serviceSpy).getOutcomeKpiYearRangeByThemeId(any(Integer.class));

        // middleKpiDefinitionの下限
        ex = assertThrows(ThemeRegistrationException.class, () -> {
            OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = outcomeMiddleKpiInfoDtoGenerator.normalData1();
            outcomeMiddleKpiInfoDto.setMiddleKpiDefinition(outcomeMiddleKpiInfoDtoGenerator.makeErrorLowerData(0, 0).getMiddleKpiDefinition());
            outcomeMiddleKpiInfoDto.setMiddleKpiId(middleKpiId);
            outcomeMiddleKpiInfoDto.setOutcomeKpiDefinitionId(kpiDefinitionId);
            serviceSpy.registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto, false);
        });
        assertEquals("中間指標定義は必須項目です。", ex.getMessage());
        // middleBusinessProjectの下限
        ex = assertThrows(ThemeRegistrationException.class, () -> {
            OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = outcomeMiddleKpiInfoDtoGenerator.normalData1();
            outcomeMiddleKpiInfoDto.setMiddleBusinessProject(outcomeMiddleKpiInfoDtoGenerator.makeErrorLowerData(1, 0).getMiddleBusinessProject());
            outcomeMiddleKpiInfoDto.setMiddleKpiId(middleKpiId);
            outcomeMiddleKpiInfoDto.setOutcomeKpiDefinitionId(kpiDefinitionId);
            serviceSpy.registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto, false);
        });
        assertEquals("売上高の変化を測定する中間指標: 評価対象事業部名称・またはプロジェクト名称20文字以内で入力してください。", ex.getMessage());
        // measurementItemの下限
        ex = assertThrows(ThemeRegistrationException.class, () -> {
            OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = outcomeMiddleKpiInfoDtoGenerator.normalData1();
            outcomeMiddleKpiInfoDto.setMeasurementItem(outcomeMiddleKpiInfoDtoGenerator.makeErrorLowerData(2, 0).getMeasurementItem());
            outcomeMiddleKpiInfoDto.setMiddleKpiId(middleKpiId);
            outcomeMiddleKpiInfoDto.setOutcomeKpiDefinitionId(kpiDefinitionId);
            serviceSpy.registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto, false);
        });
        assertEquals("売上高の変化を測定する中間指標: 計測項目は必須項目です。", ex.getMessage());
        // lastYearValueの下限（整数21桁）
        ex = assertThrows(ThemeRegistrationException.class, () -> {
            OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = outcomeMiddleKpiInfoDtoGenerator.normalData1();
            outcomeMiddleKpiInfoDto.setLastYearValue(ErrorLowerData.ErrorLowerNumber2);
            outcomeMiddleKpiInfoDto.setMiddleKpiId(middleKpiId);
            outcomeMiddleKpiInfoDto.setOutcomeKpiDefinitionId(kpiDefinitionId);
            serviceSpy.registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto, false);
        });
        assertEquals("売上高の変化を測定する中間指標: 前年度末現状値は小数が10桁以内で入力してください。", ex.getMessage());

        // lastYearValueの下限（少数11桁）
        ex = assertThrows(ThemeRegistrationException.class, () -> {
            OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = outcomeMiddleKpiInfoDtoGenerator.normalData1();
            outcomeMiddleKpiInfoDto.setLastYearValue(ErrorLowerData.ErrorLowerNumber2);
            outcomeMiddleKpiInfoDto.setMiddleKpiId(middleKpiId);
            outcomeMiddleKpiInfoDto.setOutcomeKpiDefinitionId(kpiDefinitionId);
            serviceSpy.registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto, false);
        });
        assertEquals("売上高の変化を測定する中間指標: 前年度末現状値は小数が10桁以内で入力してください。", ex.getMessage());

        // firstHalfTargetの下限（整数21桁）
        ex = assertThrows(ThemeRegistrationException.class, () -> {
            OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = outcomeMiddleKpiInfoDtoGenerator.normalData1();
            outcomeMiddleKpiInfoDto.setFirstHalfTarget(ErrorLowerData.ErrorLowerNumber1);
            outcomeMiddleKpiInfoDto.setMiddleKpiId(middleKpiId);
            outcomeMiddleKpiInfoDto.setOutcomeKpiDefinitionId(kpiDefinitionId);
            serviceSpy.registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto, false);
        });
        assertEquals("売上高の変化を測定する中間指標: 上期目標値は整数が10桁以内で入力してください。", ex.getMessage());

        // firstHalfTargetの下限（少数11桁）
        ex = assertThrows(ThemeRegistrationException.class, () -> {
            OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = outcomeMiddleKpiInfoDtoGenerator.normalData1();
            outcomeMiddleKpiInfoDto.setFirstHalfTarget(ErrorLowerData.ErrorLowerNumber2);
            outcomeMiddleKpiInfoDto.setMiddleKpiId(middleKpiId);
            outcomeMiddleKpiInfoDto.setOutcomeKpiDefinitionId(kpiDefinitionId);
            serviceSpy.registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto, false);
        });
        assertEquals("売上高の変化を測定する中間指標: 上期目標値は小数が10桁以内で入力してください。", ex.getMessage());

        // annualTargetの下限（整数21桁）
        ex = assertThrows(ThemeRegistrationException.class, () -> {
            OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = outcomeMiddleKpiInfoDtoGenerator.normalData1();
            outcomeMiddleKpiInfoDto.setAnnualTarget(ErrorLowerData.ErrorLowerNumber1);
            outcomeMiddleKpiInfoDto.setMiddleKpiId(middleKpiId);
            outcomeMiddleKpiInfoDto.setOutcomeKpiDefinitionId(kpiDefinitionId);
            serviceSpy.registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto, false);
        });
        assertEquals("売上高の変化を測定する中間指標: 年度末目標値は整数が10桁以内で入力してください。", ex.getMessage());

        // annualTargetの下限（少数11桁）
        ex = assertThrows(ThemeRegistrationException.class, () -> {
            OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = outcomeMiddleKpiInfoDtoGenerator.normalData1();
            outcomeMiddleKpiInfoDto.setAnnualTarget(ErrorLowerData.ErrorLowerNumber2);
            outcomeMiddleKpiInfoDto.setMiddleKpiId(middleKpiId);
            outcomeMiddleKpiInfoDto.setOutcomeKpiDefinitionId(kpiDefinitionId);
            serviceSpy.registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto, false);
        });
        assertEquals("売上高の変化を測定する中間指標: 年度末目標値は小数が10桁以内で入力してください。", ex.getMessage());

        // 基準値の下限（整数21桁）
        ex = assertThrows(ThemeRegistrationException.class, () -> {
            OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = outcomeMiddleKpiInfoDtoGenerator.normalData1();
            outcomeMiddleKpiInfoDto.setBaselineValue(ErrorLowerData.ErrorLowerNumber1);
            outcomeMiddleKpiInfoDto.setMiddleKpiId(middleKpiId);
            outcomeMiddleKpiInfoDto.setOutcomeKpiDefinitionId(kpiDefinitionId);
            serviceSpy.registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto, false);
        });
        assertEquals("売上高の変化を測定する中間指標: 基準値は整数が10桁以内で入力してください。", ex.getMessage());

        // 基準値の下限（少数11桁）
        ex = assertThrows(ThemeRegistrationException.class, () -> {
            OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = outcomeMiddleKpiInfoDtoGenerator.normalData1();
            outcomeMiddleKpiInfoDto.setBaselineValue(ErrorLowerData.ErrorLowerNumber2);
            outcomeMiddleKpiInfoDto.setMiddleKpiId(middleKpiId);
            outcomeMiddleKpiInfoDto.setOutcomeKpiDefinitionId(kpiDefinitionId);
            serviceSpy.registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto, false);
        });
        assertEquals("売上高の変化を測定する中間指標: 基準値は小数が10桁以内で入力してください。", ex.getMessage());

        // 単位の下限
        ex = assertThrows(ThemeRegistrationException.class, () -> {
            OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = outcomeMiddleKpiInfoDtoGenerator.normalData1();
            outcomeMiddleKpiInfoDto.setUnit(outcomeMiddleKpiInfoDtoGenerator.makeErrorLowerData(7, 0).getUnit());
            outcomeMiddleKpiInfoDto.setMiddleKpiId(middleKpiId);
            outcomeMiddleKpiInfoDto.setOutcomeKpiDefinitionId(kpiDefinitionId);
            serviceSpy.registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto, false);
        });
        assertEquals("売上高の変化を測定する中間指標: 測定単位は必須項目です。", ex.getMessage());
    }


    /**
     * 正常系テスト: 新規登録（ぎりぎり上限値）で詳細画面に遷移
     */
    @Test
    void testRegisterOutcomeMiddleKpi_Success_NewRegistrationUpper_ToDetailPage() {
        // テストデータ
        OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = outcomeMiddleKpiInfoDtoGenerator.LimitUpper();
        // 新規登録の場合は中間指標IDをnullに設定
        outcomeMiddleKpiInfoDto.setMiddleKpiId(null);
        boolean proceedResultEditPage = false;

        // リポジトリのモック設定
        when(themeRepository.existsById(themeId)).thenReturn(true);
        when(themeRepository.getThemeFiscalYearById(kpiDefinitionId)).thenReturn(2025);
        when(kpiDefinitionRepository.findById(any(Integer.class))).thenReturn(Optional.of(kpiDefinition));
        when(outcomeKpiRepository.save(any(OutcomeKpi.class))).thenReturn(outcomeKpi);
        when(middleKpiRepository.save(any(MiddleKpi.class))).thenReturn(middleKpi);
        when(kpiTargetRepository.saveAll(anyList())).thenReturn(middleKpi.getKpiTargets());
        
        // OutcomeMiddleKpiServiceのメソッドをモック化
        var serviceSpy = spy(outcomeMiddleKpiService);
        // バリデーションで使用されるメソッドをモック化してテスト対象外にする
        doReturn(kpiDefinition).when(serviceSpy).getOutcomeKpiDefinitionById(any(Integer.class));
        doReturn(new YearRange(kpiDefinition.getStartYear(), kpiDefinition.getEndYear())).when(serviceSpy).getOutcomeKpiYearRangeByThemeId(any(Integer.class));

        // When
        String result = serviceSpy.registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto, proceedResultEditPage);

        // Then
        assertEquals("/themeKpi/" + themeId, result);
        
        // リポジトリメソッドの呼び出し確認
        verify(themeRepository).existsById(themeId);
        verify(kpiDefinitionRepository).findById(any(Integer.class));
        verify(outcomeKpiRepository).save(any(OutcomeKpi.class));
        verify(middleKpiRepository).save(any(MiddleKpi.class));
        verify(kpiTargetRepository).saveAll(anyList());
        
        // 中間指標の情報が正しく設定されているかの確認
        verify(middleKpiRepository).save(argThat(savedMiddleKpi -> 
            savedMiddleKpi.getDefinition().equals(outcomeMiddleKpiInfoDto.getMiddleKpiDefinition()) &&
            savedMiddleKpi.getMeasurementItem().equals(outcomeMiddleKpiInfoDto.getMeasurementItem()) &&
            savedMiddleKpi.getUnit().equals(outcomeMiddleKpiInfoDto.getUnit()) &&
            savedMiddleKpi.getBaselineValue().compareTo(outcomeMiddleKpiInfoDto.getBaselineValue()) == 0 &&
            savedMiddleKpi.getLastYearValue().compareTo(outcomeMiddleKpiInfoDto.getLastYearValue()) == 0 &&
            savedMiddleKpi.getFirstHalfTarget().compareTo(outcomeMiddleKpiInfoDto.getFirstHalfTarget()) == 0 &&
            savedMiddleKpi.getAnnualTarget().compareTo(outcomeMiddleKpiInfoDto.getAnnualTarget()) == 0 &&
            savedMiddleKpi.getOutcomeKpi().getId().equals(outcomeKpi.getId())
        ));
        
        // 結果指標の情報が正しく設定されているかの確認
        verify(outcomeKpiRepository).save(argThat(savedOutcomeKpi -> 
            savedOutcomeKpi.getTheme().getId().equals(theme.getId()) &&
            savedOutcomeKpi.getKpiDefinition().getId().equals(kpiDefinition.getId())
        ));
        
        // KpiTargetの情報が正しく設定されているかの確認
        verify(kpiTargetRepository).saveAll(argThat(savedKpiTargets -> {
            List<KpiTarget> targets = (List<KpiTarget>) savedKpiTargets;
            List<List<String>> expectedBusinessProjects = outcomeMiddleKpiInfoDto.getMiddleBusinessProject();
            return targets.size() == expectedBusinessProjects.size() &&
                    targets.get(0).getBusinessDivision().equals(expectedBusinessProjects.get(0).get(0)) &&
                    targets.get(0).getProject().equals(expectedBusinessProjects.get(0).get(1)) &&
                    targets.get(1).getBusinessDivision().equals(expectedBusinessProjects.get(1).get(0)) &&
                    targets.get(1).getProject().equals(expectedBusinessProjects.get(1).get(1)) &&
                    targets.get(0).getMiddleKpi().getId().equals(middleKpi.getId()) &&
                    targets.get(1).getMiddleKpi().getId().equals(middleKpi.getId());
        }));

        // サービスメソッドの呼び出し確認
        verify(serviceSpy).getOutcomeKpiDefinitionById(any(Integer.class));
        verify(serviceSpy).getOutcomeKpiYearRangeByThemeId(any(Integer.class));
    }

    /**
     * 正常系テスト: 新規登録（ぎりぎり下限値）で詳細画面に遷移
     */
    @Test
    void testRegisterOutcomeMiddleKpi_Success_NewRegistrationLower_ToDetailPage() {
        // テストデータ
        OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = outcomeMiddleKpiInfoDtoGenerator.LimitLower();
        // 新規登録の場合は中間指標IDをnullに設定
        outcomeMiddleKpiInfoDto.setMiddleKpiId(null);
        boolean proceedResultEditPage = false;
        
        // リポジトリのモック設定
        when(themeRepository.existsById(themeId)).thenReturn(true);
        when(themeRepository.getThemeFiscalYearById(kpiDefinitionId)).thenReturn(2025);
        when(kpiDefinitionRepository.findById(any(Integer.class))).thenReturn(Optional.of(kpiDefinition));
        when(outcomeKpiRepository.save(any(OutcomeKpi.class))).thenReturn(outcomeKpi);
        when(middleKpiRepository.save(any(MiddleKpi.class))).thenReturn(middleKpi);
        when(kpiTargetRepository.saveAll(anyList())).thenReturn(middleKpi.getKpiTargets());
        
        // OutcomeMiddleKpiServiceのメソッドをモック化
        var serviceSpy = spy(outcomeMiddleKpiService);
        // バリデーションで使用されるメソッドをモック化してテスト対象外にする
        doReturn(kpiDefinition).when(serviceSpy).getOutcomeKpiDefinitionById(any(Integer.class));
        doReturn(new YearRange(kpiDefinition.getStartYear(), kpiDefinition.getEndYear())).when(serviceSpy).getOutcomeKpiYearRangeByThemeId(any(Integer.class));

        // When
        String result = serviceSpy.registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto, proceedResultEditPage);

        // Then
        assertEquals("/themeKpi/" + themeId, result);
        
        // リポジトリメソッドの呼び出し確認
        verify(themeRepository).existsById(themeId);
        verify(kpiDefinitionRepository).findById(any(Integer.class));
        verify(outcomeKpiRepository).save(any(OutcomeKpi.class));
        verify(middleKpiRepository).save(any(MiddleKpi.class));
        verify(kpiTargetRepository).saveAll(anyList());
        
        // 中間指標の情報が正しく設定されているかの確認
        verify(middleKpiRepository).save(argThat(savedMiddleKpi -> 
            savedMiddleKpi.getDefinition().equals(outcomeMiddleKpiInfoDto.getMiddleKpiDefinition()) &&
            savedMiddleKpi.getMeasurementItem().equals(outcomeMiddleKpiInfoDto.getMeasurementItem()) &&
            savedMiddleKpi.getUnit().equals(outcomeMiddleKpiInfoDto.getUnit()) &&
            savedMiddleKpi.getBaselineValue().compareTo(outcomeMiddleKpiInfoDto.getBaselineValue()) == 0 &&
            savedMiddleKpi.getLastYearValue().compareTo(outcomeMiddleKpiInfoDto.getLastYearValue()) == 0 &&
            savedMiddleKpi.getFirstHalfTarget().compareTo(outcomeMiddleKpiInfoDto.getFirstHalfTarget()) == 0 &&
            savedMiddleKpi.getAnnualTarget().compareTo(outcomeMiddleKpiInfoDto.getAnnualTarget()) == 0 &&
            savedMiddleKpi.getOutcomeKpi().getId().equals(outcomeKpi.getId())
        ));
        
        // 結果指標の情報が正しく設定されているかの確認
        verify(outcomeKpiRepository).save(argThat(savedOutcomeKpi -> 
            savedOutcomeKpi.getTheme().getId().equals(theme.getId()) &&
            savedOutcomeKpi.getKpiDefinition().getId().equals(kpiDefinition.getId())
        ));
        
        // KpiTargetの情報が正しく設定されているかの確認
        verify(kpiTargetRepository).saveAll(argThat(savedKpiTargets -> {
            List<KpiTarget> targets = (List<KpiTarget>) savedKpiTargets;
            List<List<String>> expectedBusinessProjects = outcomeMiddleKpiInfoDto.getMiddleBusinessProject();
            return targets.size() == expectedBusinessProjects.size() &&
                    targets.get(0).getBusinessDivision().equals(expectedBusinessProjects.get(0).get(0)) &&
                    targets.get(0).getProject().equals(expectedBusinessProjects.get(0).get(1)) &&
                    targets.get(1).getBusinessDivision().equals(expectedBusinessProjects.get(1).get(0)) &&
                    targets.get(1).getProject().equals(expectedBusinessProjects.get(1).get(1)) &&
                    targets.get(0).getMiddleKpi().getId().equals(middleKpi.getId()) &&
                    targets.get(1).getMiddleKpi().getId().equals(middleKpi.getId());
        }));

        // サービスメソッドの呼び出し確認
        verify(serviceSpy).getOutcomeKpiDefinitionById(any(Integer.class));
        verify(serviceSpy).getOutcomeKpiYearRangeByThemeId(any(Integer.class));
    }
    
    /**
     * 正常系テスト: 中間指標実績値の更新
     */
    @Test
    void testUpdateMiddleKpiResult() {
        // Given
        KpiResultDto middleKpiResultDto = middleKpiResultDtoGenerator.normalData1();
        
        // リポジトリのモック設定
        when(middleKpiRepository.findById(middleKpiId)).thenReturn(Optional.of(middleKpi));
        when(middleKpiRepository.save(any(MiddleKpi.class))).thenReturn(middleKpi);
        
        // When
        String result = outcomeMiddleKpiService.updateMiddleKpiResult(themeId, middleKpiId, middleKpiResultDto);

        // Then
        assertEquals("/themeKpi/" + themeId + "/middleKpi/" + middleKpiId + "/edit", result);
        
        // リポジトリメソッドの呼び出し確認
        verify(middleKpiRepository).findById(middleKpiId);
        verify(middleKpiRepository).save(any(MiddleKpi.class));
        
        // 実績値が正しく設定されているかの確認
        verify(middleKpiRepository).save(argThat(savedMiddleKpi -> 
            savedMiddleKpi.getQ1Result().compareTo(middleKpiResultDto.getQ1Result()) == 0 &&
            savedMiddleKpi.getQ2Result().compareTo(middleKpiResultDto.getQ2Result()) == 0 &&
            savedMiddleKpi.getQ3Result().compareTo(middleKpiResultDto.getQ3Result()) == 0 &&
            savedMiddleKpi.getQ4Result().compareTo(middleKpiResultDto.getQ4Result()) == 0
        ));
    }
    
    /**
     * 異常系テスト: 中間指標実績値の更新（上限）
     */
    @Test
    void testUpdateMiddleKpiResult_Error_UpperLimit() {

        for (int i = 0; i < 4; i++) {
            // Given
            KpiResultDto middleKpiResultDto = middleKpiResultDtoGenerator.normalData1();
            if (i == 0)
                middleKpiResultDto.setQ1Result(ErrorUpperData.ErrorNumber1); // 上限を超える値を設定
            else if (i == 1)
                middleKpiResultDto.setQ2Result(ErrorUpperData.ErrorNumber1);
            else if (i == 2)
                middleKpiResultDto.setQ3Result(ErrorUpperData.ErrorNumber1);
            else if (i == 3)
                middleKpiResultDto.setQ4Result(ErrorUpperData.ErrorNumber1);

            // When
            Exception ex = assertThrows(ThemeRegistrationException.class, () -> {
                outcomeMiddleKpiService.updateMiddleKpiResult(themeId, middleKpiId, middleKpiResultDto);
            });

            // Then
            if (i % 2 == 0)
                assertEquals((i+1) + "Q実績値は整数が10桁以内で入力してください。", ex.getMessage());
            else {
                if (i == 1)
                    assertEquals("上期実績値は整数が10桁以内で入力してください。", ex.getMessage());
                else if (i == 3)
                    assertEquals("下期実績値は整数が10桁以内で入力してください。", ex.getMessage());
            }

        }

        for (int i = 0; i < 4; i++) {
            // Given
            KpiResultDto middleKpiResultDto = middleKpiResultDtoGenerator.normalData1();
            if (i == 0)
                middleKpiResultDto.setQ1Result(ErrorUpperData.ErrorNumber2); // 上限を超える値を設定
            else if (i == 1)
                middleKpiResultDto.setQ2Result(ErrorUpperData.ErrorNumber2);
            else if (i == 2)
                middleKpiResultDto.setQ3Result(ErrorUpperData.ErrorNumber2);
            else if (i == 3)
                middleKpiResultDto.setQ4Result(ErrorUpperData.ErrorNumber2);

            // When
            Exception ex = assertThrows(ThemeRegistrationException.class, () -> {
                outcomeMiddleKpiService.updateMiddleKpiResult(themeId, middleKpiId, middleKpiResultDto);
            });

            // Then
            if (i % 2 == 0)
                assertEquals((i+1) + "Q実績値は小数が10桁以内で入力してください。", ex.getMessage());
            else {
                if (i == 1)
                    assertEquals("上期実績値は小数が10桁以内で入力してください。", ex.getMessage());
                else if (i == 3)
                    assertEquals("下期実績値は小数が10桁以内で入力してください。", ex.getMessage());
            }

        }
    }

    /**
     * 異常系テスト: 中間指標実績値の更新（下限）
     */
    @Test
    void testUpdateMiddleKpiResult_Error_LowerLimit() {

        for (int i = 0; i < 4; i++) {
            // Given
            KpiResultDto middleKpiResultDto = middleKpiResultDtoGenerator.normalData1();
            if (i == 0)
                middleKpiResultDto.setQ1Result(ErrorLowerData.ErrorLowerNumber1); // 下限を超える値を設定
            else if (i == 1)
                middleKpiResultDto.setQ2Result(ErrorLowerData.ErrorLowerNumber1);
            else if (i == 2)
                middleKpiResultDto.setQ3Result(ErrorLowerData.ErrorLowerNumber1);
            else if (i == 3)
                middleKpiResultDto.setQ4Result(ErrorLowerData.ErrorLowerNumber1);

            // When
            Exception ex = assertThrows(ThemeRegistrationException.class, () -> {
                outcomeMiddleKpiService.updateMiddleKpiResult(themeId, middleKpiId, middleKpiResultDto);
            });

            // Then
            if (i % 2 == 0)
                assertEquals((i+1) + "Q実績値は整数が10桁以内で入力してください。", ex.getMessage());
            else {
                if (i == 1)
                    assertEquals("上期実績値は整数が10桁以内で入力してください。", ex.getMessage());
                else if (i == 3)
                    assertEquals("下期実績値は整数が10桁以内で入力してください。", ex.getMessage());
            }

        }

        for (int i = 0; i < 4; i++) {
            // Given
            KpiResultDto middleKpiResultDto = middleKpiResultDtoGenerator.normalData1();
            if (i == 0)
                middleKpiResultDto.setQ1Result(ErrorLowerData.ErrorLowerNumber2); // 下限を超える値を設定
            else if (i == 1)
                middleKpiResultDto.setQ2Result(ErrorLowerData.ErrorLowerNumber2);
            else if (i == 2)
                middleKpiResultDto.setQ3Result(ErrorLowerData.ErrorLowerNumber2);
            else if (i == 3)
                middleKpiResultDto.setQ4Result(ErrorLowerData.ErrorLowerNumber2);

            // When
            Exception ex = assertThrows(ThemeRegistrationException.class, () -> {
                outcomeMiddleKpiService.updateMiddleKpiResult(themeId, middleKpiId, middleKpiResultDto);
            });

            // Then
            if (i % 2 == 0)
                assertEquals((i+1) + "Q実績値は小数が10桁以内で入力してください。", ex.getMessage());
            else {
                if (i == 1)
                    assertEquals("上期実績値は小数が10桁以内で入力してください。", ex.getMessage());
                else if (i == 3)
                    assertEquals("下期実績値は小数が10桁以内で入力してください。", ex.getMessage());
            }

        }
    }
    
    /**
     * 正常系テスト: 中間指標実績値の更新（上限）
     */
    @Test
    void testUpdateMiddleKpiResult_UpperLimit() {
        // Given
        KpiResultDto middleKpiResultDto = middleKpiResultDtoGenerator.normalData1();
        middleKpiResultDto.setQ1Result(LimitUpperData.LimitNumber1);
        middleKpiResultDto.setQ2Result(LimitUpperData.LimitNumber1);
        middleKpiResultDto.setQ3Result(LimitUpperData.LimitNumber1);
        middleKpiResultDto.setQ4Result(LimitUpperData.LimitNumber1);

        // リポジトリのモック設定
        when(middleKpiRepository.findById(middleKpiId)).thenReturn(Optional.of(middleKpi));
        when(middleKpiRepository.save(any(MiddleKpi.class))).thenReturn(middleKpi);
        
        // When
        String result = outcomeMiddleKpiService.updateMiddleKpiResult(themeId, middleKpiId, middleKpiResultDto);

        // Then
        assertEquals("/themeKpi/" + themeId + "/middleKpi/" + middleKpiId + "/edit", result);
        
        // リポジトリメソッドの呼び出し確認
        verify(middleKpiRepository).findById(middleKpiId);
        verify(middleKpiRepository).save(any(MiddleKpi.class));
        
        // 実績値が正しく設定されているかの確認
        verify(middleKpiRepository).save(argThat(savedMiddleKpi -> 
            savedMiddleKpi.getQ1Result().compareTo(middleKpiResultDto.getQ1Result()) == 0 &&
            savedMiddleKpi.getQ2Result().compareTo(middleKpiResultDto.getQ2Result()) == 0 &&
            savedMiddleKpi.getQ3Result().compareTo(middleKpiResultDto.getQ3Result()) == 0 &&
            savedMiddleKpi.getQ4Result().compareTo(middleKpiResultDto.getQ4Result()) == 0
        ));
    }
    
    /**
     * 正常系テスト: 中間指標実績値の更新（下限）
     */
    @Test
    void testUpdateMiddleKpiResult_LowerLimit() {
        // Given
        KpiResultDto middleKpiResultDto = middleKpiResultDtoGenerator.normalData1();
        middleKpiResultDto.setQ1Result(LimitLowerData.LowerNumber1);
        middleKpiResultDto.setQ2Result(LimitLowerData.LowerNumber1);
        middleKpiResultDto.setQ3Result(LimitLowerData.LowerNumber1);
        middleKpiResultDto.setQ4Result(LimitLowerData.LowerNumber1);

        // リポジトリのモック設定
        when(middleKpiRepository.findById(middleKpiId)).thenReturn(Optional.of(middleKpi));
        when(middleKpiRepository.save(any(MiddleKpi.class))).thenReturn(middleKpi);
        
        // When
        String result = outcomeMiddleKpiService.updateMiddleKpiResult(themeId, middleKpiId, middleKpiResultDto);

        // Then
        assertEquals("/themeKpi/" + themeId + "/middleKpi/" + middleKpiId + "/edit", result);
        
        // リポジトリメソッドの呼び出し確認
        verify(middleKpiRepository).findById(middleKpiId);
        verify(middleKpiRepository).save(any(MiddleKpi.class));
        
        // 実績値が正しく設定されているかの確認
        verify(middleKpiRepository).save(argThat(savedMiddleKpi -> 
            savedMiddleKpi.getQ1Result().compareTo(middleKpiResultDto.getQ1Result()) == 0 &&
            savedMiddleKpi.getQ2Result().compareTo(middleKpiResultDto.getQ2Result()) == 0 &&
            savedMiddleKpi.getQ3Result().compareTo(middleKpiResultDto.getQ3Result()) == 0 &&
            savedMiddleKpi.getQ4Result().compareTo(middleKpiResultDto.getQ4Result()) == 0
        ));
    }

    /**
     * 正常系テスト: 結果指標の削除
     */
    @Test
    void testDeleteOutcomeKpi() {
        when(outcomeKpiRepository.findById(outcomeKpiId)).thenReturn(Optional.of(outcomeKpi));
        doNothing().when(outcomeKpiRepository).deleteById(outcomeKpiId);
        outcomeMiddleKpiService.deleteOutcomeKpi(outcomeKpiId);
        verify(outcomeKpiRepository).findById(outcomeKpiId);   // リポジトリメソッドの呼び出し確認
        verify(outcomeKpiRepository).deleteById(outcomeKpiId);   // リポジトリメソッドの呼び出し確認
    }

    /**
     * 正常系テスト: 中間指標の削除
     */
    @Test
    void testDeleteMiddleKpi() {
        when(middleKpiRepository.findById(middleKpiId)).thenReturn(Optional.of(middleKpi));
        doNothing().when(middleKpiRepository).deleteById(middleKpiId);
        var serviceSpy = spy(outcomeMiddleKpiService);
        doNothing().when(serviceSpy).deleteOutcomeKpi(outcomeKpiId);
        serviceSpy.deleteMiddleKpi(middleKpiId);
        verify(middleKpiRepository).deleteById(middleKpiId);   // リポジトリメソッドの呼び出し確認
        verify(serviceSpy).deleteOutcomeKpi(outcomeKpiId);   // サービスメソッドの呼び出し確認
    }

    /**
     * 正常系テスト: 適用年度に該当する結果指標定義の取得
     */
    @Test
    void testGetOutcomeKpiDefinitions() throws IOException {
        // Given
        int fiscalYear = (int) theme.getFiscalYear();
        List<KpiDefinition> allKpiDefinitions = EntityTestDataFactory.createKpiDefinitionTestData();
        List<KpiDefinition> kpiDefinitions = allKpiDefinitions.stream()
                .filter(kd -> kd.getStartYear() <= fiscalYear && (kd.getEndYear() == null || fiscalYear <= kd.getEndYear()))
                .toList();
        when(kpiDefinitionRepository.findByYearRange(fiscalYear)).thenReturn(kpiDefinitions);
        
        // When
        List<KpiDefinition> result = outcomeMiddleKpiService.getOutcomeKpiDefinitions(fiscalYear);
        
        // Then
        assertNotNull(result);
        assertEquals(kpiDefinitions.size(), result.size());

        for(int i=0; i<result.size(); i++) {
            assertEquals(kpiDefinitions.get(i).getId(), result.get(i).getId());
            assertEquals(kpiDefinitions.get(i).getName(), result.get(i).getName());
            assertEquals(kpiDefinitions.get(i).getStartYear(), result.get(i).getStartYear());
            assertEquals(kpiDefinitions.get(i).getEndYear(), result.get(i).getEndYear());
        }
        
        // リポジトリメソッドの呼び出し確認
        verify(kpiDefinitionRepository).findByYearRange(fiscalYear);
    }

    /**
     * 正常系テスト: 結果指標定義IDから結果指標定義の取得
     */
    @Test
    void testGetOutcomeKpiDefinitionById(){
        when(kpiDefinitionRepository.findById(kpiDefinitionId)).thenReturn(Optional.of(kpiDefinition));
        KpiDefinition result = outcomeMiddleKpiService.getOutcomeKpiDefinitionById(kpiDefinitionId);
        assertNotNull(result);   // nullでないことを確認
        // 期待するオブジェクトが返却されることを確認
        assertEquals(kpiDefinition.getId(), result.getId()); 
        assertEquals(kpiDefinition.getName(), result.getName());
        verify(kpiDefinitionRepository).findById(kpiDefinitionId);   // リポジトリメソッドの呼び出し確認
    }

    /**
     * 正常系テスト: テーマIDから結果指標の適用年度範囲を取得
     */
    @Test
    void testGetOutcomeKpiYearRangeByThemeId(){
        when(kpiDefinitionRepository.findById(kpiDefinitionId)).thenReturn(Optional.of(kpiDefinition));
        YearRange yearRange = outcomeMiddleKpiService.getOutcomeKpiYearRangeByThemeId(themeId);
        assertNotNull(yearRange);   // nullでないことを確認
        assertEquals(kpiDefinition.getStartYear(), yearRange.startYear());   // 適用開始年度が同じことの確認
        assertEquals(kpiDefinition.getEndYear(), yearRange.endYear());   // 適用終了年度が同じことの確認
        verify(kpiDefinitionRepository).findById(kpiDefinitionId);   // リポジトリメソッドの呼び出し確認
    }

    /**
     * 正常系テスト: 結果指標・中間指標部分情報の取得
     */
    @Test
    void testGetOutcomeMiddleKpiInfo() throws IOException {
        // // Given
        List<KpiTarget> allKpiTargets = EntityTestDataFactory.createKpiTargetTestData();
        List<KpiTarget> kpiTargets = allKpiTargets.stream()
                .filter(kt -> kt.getMiddleKpi().getId().equals(middleKpiId))
                .toList();

        // リポジトリのモック設定
        when(middleKpiRepository.findById(middleKpiId)).thenReturn(Optional.of(middleKpi));
        when(kpiTargetRepository.findByMiddleKpiId(middleKpiId)).thenReturn(kpiTargets);
        
        // When
        OutcomeMiddleKpiInfoDto result = outcomeMiddleKpiService.getOutcomeMiddleKpiInfo(middleKpiId);
        
        // Then
        assertNotNull(result);
        assertEquals(kpiDefinitionId, result.getOutcomeKpiDefinitionId());
        assertEquals(middleKpiId, result.getMiddleKpiId());
        assertEquals(middleKpi.getDefinition(), result.getMiddleKpiDefinition());
        assertEquals(middleKpi.getMeasurementItem(), result.getMeasurementItem());
        assertEquals(middleKpi.getUnit(), result.getUnit());
        assertEquals(middleKpi.getBaselineValue(), result.getBaselineValue());
        assertEquals(middleKpi.getLastYearValue(), result.getLastYearValue());
        assertEquals(middleKpi.getFirstHalfTarget(), result.getFirstHalfTarget());
        assertEquals(middleKpi.getAnnualTarget(), result.getAnnualTarget());

        // 事業部・プロジェクトリストの確認
        List<List<String>> businessProjects = result.getMiddleBusinessProject();
        assertNotNull(businessProjects);
        assertEquals(kpiTargets.size(), businessProjects.size());
        for(int i=0; i<businessProjects.size(); i++) {
            assertEquals(kpiTargets.get(i).getBusinessDivision(), businessProjects.get(i).get(0));
            assertEquals(kpiTargets.get(i).getProject(), businessProjects.get(i).get(1));
        }
        
        // リポジトリメソッドの呼び出し確認
        verify(middleKpiRepository).findById(middleKpiId);
        verify(kpiTargetRepository).findByMiddleKpiId(middleKpiId);
    }

    /**
     * 正常系テスト: 中間指標実績値の取得
     */
    @Test
    void testGetMiddleKpiResult() {
        // リポジトリのモック設定
        when(middleKpiRepository.findById(middleKpiId)).thenReturn(Optional.of(middleKpi));
        
        // When
        KpiResultDto result = outcomeMiddleKpiService.getMiddleKpiResult(middleKpiId);
        
        // Then
        assertNotNull(result);
        assertEquals(middleKpi.getQ1Result(), result.getQ1Result());
        assertEquals(middleKpi.getQ2Result(), result.getQ2Result());
        assertEquals(middleKpi.getQ3Result(), result.getQ3Result());
        assertEquals(middleKpi.getQ4Result(), result.getQ4Result());

        // リポジトリメソッドの呼び出し確認
        verify(middleKpiRepository).findById(middleKpiId);
    }
}
