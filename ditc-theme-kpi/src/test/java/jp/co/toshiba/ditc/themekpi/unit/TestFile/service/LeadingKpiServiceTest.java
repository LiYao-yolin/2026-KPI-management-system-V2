package jp.co.toshiba.ditc.themekpi.unit.TestFile.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

import jp.co.toshiba.ditc.themekpi.dto.LeadingKpiInfoDto;
import jp.co.toshiba.ditc.themekpi.entity.LeadingKpi;
import jp.co.toshiba.ditc.themekpi.repository.LeadingKpiRepository;
import jp.co.toshiba.ditc.themekpi.service.LeadingKpiService;
import jp.co.toshiba.ditc.themekpi.unit.TestDate.ErrorLowerData;
import jp.co.toshiba.ditc.themekpi.unit.TestDate.ErrorUpperData;
import jp.co.toshiba.ditc.themekpi.unit.TestDate.LimitLowerData;
import jp.co.toshiba.ditc.themekpi.unit.TestDate.LimitUpperData;
import jp.co.toshiba.ditc.themekpi.entity.Theme;
import jp.co.toshiba.ditc.themekpi.exception.ThemeRegistrationException;
import jp.co.toshiba.ditc.themekpi.repository.ThemeRepository;
import jp.co.toshiba.ditc.themekpi.dto.KpiResultDto;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

@ExtendWith(MockitoExtension.class)
public class LeadingKpiServiceTest {
    @Mock
    private LeadingKpiRepository leadingKpiRepository;
    @Mock
    private ThemeRepository themeRepository;
    @InjectMocks
    private LeadingKpiService leadingKpiService;

    private LeadingKpiInfoDto validDto;
    private LeadingKpi leadingKpi;

    @BeforeEach
    void setUp() {
        // Set up a valid LeadingKpiInfoDto and LeadingKpi entity
        validDto = new LeadingKpiInfoDto();
        validDto.setLeadingKpiId(10);
        validDto.setLeadingKpiDefinition("定義");
        validDto.setMeasurementItem("測定項目");
        validDto.setUnit("個");
        validDto.setBaselineValue(BigDecimal.ZERO);
        validDto.setLastYearValue(BigDecimal.ONE);
        validDto.setFirstHalfTarget(BigDecimal.TEN);
        validDto.setAnnualTarget(BigDecimal.TEN);
        // ...set other fields as needed for boundary/normal test...

        leadingKpi = new LeadingKpi();
        leadingKpi.setId(10);
        // ...set other fields as needed...
    }

    @Test
    void testRegisterLeadingKpi_returnsThemeKpiPath() {
        Integer themeId = 1;
        LeadingKpiInfoDto dto = new LeadingKpiInfoDto();
        dto.setLeadingKpiDefinition("定義");
        dto.setMeasurementItem("測定項目");
        dto.setUnit("個");
        dto.setBaselineValue(BigDecimal.ZERO);
        dto.setLastYearValue(BigDecimal.ONE);
        dto.setFirstHalfTarget(BigDecimal.TEN);
        dto.setAnnualTarget(BigDecimal.TEN);
        // No leadingKpiId (new)

        Theme theme = new Theme();
        theme.setId(themeId);
        when(leadingKpiRepository.save(any(LeadingKpi.class))).thenAnswer(inv -> {
            LeadingKpi kpi = inv.getArgument(0);
            kpi.setId(10);
            return kpi;
        });
        when(themeRepository.findById(themeId)).thenReturn(java.util.Optional.of(theme));

        String result = leadingKpiService.registerLeadingKpi(themeId, dto, false);

        assertEquals("/themeKpi/1", result);
        verify(leadingKpiRepository, times(1)).save(any(LeadingKpi.class));
        verify(themeRepository, times(1)).findById(themeId);
    }

    @Test
    void testRegisterLeadingKpi_returnsLeadingKpiResultPath() {
        Integer themeId = 1;
        LeadingKpiInfoDto dto = new LeadingKpiInfoDto();
        dto.setLeadingKpiDefinition("定義");
        dto.setMeasurementItem("測定項目");
        dto.setUnit("個");
        dto.setBaselineValue(BigDecimal.ZERO);
        dto.setLastYearValue(BigDecimal.ONE);
        dto.setFirstHalfTarget(BigDecimal.TEN);
        dto.setAnnualTarget(BigDecimal.TEN);
        // No leadingKpiId (new)

        Theme theme = new Theme();
        theme.setId(themeId);
        when(leadingKpiRepository.save(any(LeadingKpi.class))).thenAnswer(inv -> {
            LeadingKpi kpi = inv.getArgument(0);
            kpi.setId(10);
            return kpi;
        });
        when(themeRepository.findById(themeId)).thenReturn(java.util.Optional.of(theme));

        String result = leadingKpiService.registerLeadingKpi(themeId, dto, true);

        assertEquals("/themeKpi/1/leadingKpi/10/result", result);
        verify(leadingKpiRepository, times(1)).save(any(LeadingKpi.class));
        verify(themeRepository, times(1)).findById(themeId);
    }

    @Test
    void testRegisterLeadingKpi_withOverLimit_throwsException() {
        Integer themeId = 1;
        Theme theme = new Theme();
        theme.setId(themeId);
        for (int i = 0; i < 7; i++) {
            LeadingKpiInfoDto dto = new LeadingKpiInfoDto();
            dto.setLeadingKpiDefinition("定義");
            dto.setMeasurementItem("測定項目");
            dto.setUnit("個");
            dto.setBaselineValue(BigDecimal.ONE);
            dto.setLastYearValue(BigDecimal.ONE);
            dto.setFirstHalfTarget(BigDecimal.TEN);
            dto.setAnnualTarget(BigDecimal.TEN);
            if (i == 0)
                dto.setLeadingKpiDefinition(ErrorUpperData.ErrorString200_1);
            else if (i == 1)
                dto.setMeasurementItem(ErrorUpperData.ErrorString100_1);
            else if (i == 2)
                dto.setUnit(ErrorUpperData.ErrorString10_1);
            else if (i == 3)
                dto.setBaselineValue(ErrorUpperData.ErrorNumber1);
            else if (i == 4)
                dto.setLastYearValue(ErrorUpperData.ErrorNumber1);
            else if (i == 5)
                dto.setFirstHalfTarget(ErrorUpperData.ErrorNumber1);
            else if (i == 6)
                dto.setAnnualTarget(ErrorUpperData.ErrorNumber1);
            Exception ex = assertThrows(
                jp.co.toshiba.ditc.themekpi.exception.ThemeRegistrationException.class,
                () -> leadingKpiService.registerLeadingKpi(themeId, dto, false)
            );
            if (i == 0)
                assertTrue(ex.getMessage().contains("先行指標定義は200文字以内で入力してください。"));
            else if (i == 1)
                assertEquals("定義: 計測項目は100文字以内で入力してください。", ex.getMessage());
            else if (i == 2)
                assertEquals("定義: 測定単位は10文字以内で入力してください。", ex.getMessage());
            else if (i == 3)
                assertEquals("定義: 基準値は整数が10桁以内で入力してください。", ex.getMessage());
            else if (i == 4)
                assertEquals("定義: 前年度末現状値は整数が10桁以内で入力してください。", ex.getMessage());
            else if (i == 5)
                assertEquals("定義: 上期目標値は整数が10桁以内で入力してください。", ex.getMessage());
            else if (i == 6)
                assertEquals("定義: 年度末目標値は整数が10桁以内で入力してください。", ex.getMessage());
        }
    }

    @Test
    void testRegisterLeadingKpi_withLowerLimit_throwsException() {
        Integer themeId = 1;
        Theme theme = new Theme();
        theme.setId(themeId);
        for (int i = 0; i < 7; i++) {
            LeadingKpiInfoDto dto = new LeadingKpiInfoDto();
            dto.setLeadingKpiDefinition("定義");
            dto.setMeasurementItem("測定項目");
            dto.setUnit("個");
            dto.setBaselineValue(BigDecimal.ONE);
            dto.setLastYearValue(BigDecimal.ONE);
            dto.setFirstHalfTarget(BigDecimal.TEN);
            dto.setAnnualTarget(BigDecimal.TEN);
            if (i == 0)
                dto.setLeadingKpiDefinition(ErrorLowerData.LowerString);
            else if (i == 1)
                dto.setMeasurementItem(ErrorLowerData.LowerString);
            else if (i == 2)
                dto.setUnit(ErrorLowerData.LowerString);
            else if (i == 3)
                dto.setBaselineValue(ErrorLowerData.ErrorLowerNumber1);
            else if (i == 4)
                dto.setLastYearValue(ErrorLowerData.ErrorLowerNumber1);
            else if (i == 5)
                dto.setFirstHalfTarget(ErrorLowerData.ErrorLowerNumber1);
            else if (i == 6)
                dto.setAnnualTarget(ErrorLowerData.ErrorLowerNumber1);
            Exception ex = assertThrows(
                jp.co.toshiba.ditc.themekpi.exception.ThemeRegistrationException.class,
                () -> leadingKpiService.registerLeadingKpi(themeId, dto, false)
            );
            if (i == 0)
                assertEquals("先行指標定義は必須項目です。", ex.getMessage());
            else if (i == 1)
                assertEquals("定義: 計測項目は必須項目です。", ex.getMessage());
            else if (i == 2)
                assertEquals("定義: 測定単位は必須項目です。", ex.getMessage());
            else if (i == 3)
                assertEquals("定義: 基準値は整数が10桁以内で入力してください。", ex.getMessage());
            else if (i == 4)
                assertEquals("定義: 前年度末現状値は整数が10桁以内で入力してください。", ex.getMessage());
            else if (i == 5)
                assertEquals("定義: 上期目標値は整数が10桁以内で入力してください。", ex.getMessage());
            else if (i == 6)
                assertEquals("定義: 年度末目標値は整数が10桁以内で入力してください。", ex.getMessage());
        }
    }

    @Test
    void testRegisterLeadingKpi_withMaxLengthFields_succeeds() {
        Integer themeId = 1;
        LeadingKpiInfoDto dto = new LeadingKpiInfoDto();
        // 200 characters for definition, 100 for measurementItem, 10 for unit
        dto.setLeadingKpiDefinition("あ".repeat(200));
        dto.setMeasurementItem("い".repeat(100));
        dto.setUnit("単位単位単位単位"); // 10 chars
        dto.setBaselineValue(LimitUpperData.LimitNumber1); // 20 digits, 10 after decimal
        dto.setLastYearValue(LimitUpperData.LimitNumber1);
        dto.setFirstHalfTarget(LimitUpperData.LimitNumber1);
        dto.setAnnualTarget(LimitUpperData.LimitNumber1);
        Theme theme = new Theme();
        theme.setId(themeId);
        when(leadingKpiRepository.save(any(LeadingKpi.class))).thenAnswer(inv -> {
            LeadingKpi kpi = inv.getArgument(0);
            kpi.setId(10);
            return kpi;
        });
        when(themeRepository.findById(themeId)).thenReturn(java.util.Optional.of(theme));
        assertDoesNotThrow(() -> leadingKpiService.registerLeadingKpi(themeId, dto, false));
    }

    @Test
    void testRegisterLeadingKpi_withMinLengthFields_succeeds() {
        Integer themeId = 1;
        LeadingKpiInfoDto dto = new LeadingKpiInfoDto();
        // 1 character for definition, measurementItem, unit
        dto.setLeadingKpiDefinition(LimitLowerData.LowerString);
        dto.setMeasurementItem(LimitLowerData.LowerString);
        dto.setUnit(LimitLowerData.LowerString);
        dto.setBaselineValue(LimitLowerData.LowerNumber1);
        dto.setLastYearValue(LimitLowerData.LowerNumber1);
        dto.setFirstHalfTarget(LimitLowerData.LowerNumber1);
        dto.setAnnualTarget(LimitLowerData.LowerNumber1);
        Theme theme = new Theme();
        theme.setId(themeId);
        when(leadingKpiRepository.save(any(LeadingKpi.class))).thenAnswer(inv -> {
            LeadingKpi kpi = inv.getArgument(0);
            kpi.setId(10);
            return kpi;
        });
        when(themeRepository.findById(themeId)).thenReturn(java.util.Optional.of(theme));
        assertDoesNotThrow(() -> leadingKpiService.registerLeadingKpi(themeId, dto, false));
    }

    @Test
    void testUpdateLeadingKpiResult_success() {
        int themeId = 1;
        int leadingKpiId = 10;
        KpiResultDto resultDto = new KpiResultDto();
        resultDto.setQ1Result(BigDecimal.valueOf(123.45));
        resultDto.setQ2Result(BigDecimal.valueOf(234.56));
        resultDto.setQ3Result(BigDecimal.valueOf(345.67));
        resultDto.setQ4Result(BigDecimal.valueOf(456.78));
        when(leadingKpiRepository.findById(leadingKpiId)).thenReturn(java.util.Optional.of(leadingKpi));
        when(leadingKpiRepository.save(any(LeadingKpi.class))).thenReturn(leadingKpi);
        assertDoesNotThrow(() -> leadingKpiService.updateLeadingKpiResult(themeId, leadingKpiId, resultDto));
    }

    @Test
    void testUpdateLeadingKpiResult_withOverLimitValue_throwsException() {
        int themeId = 1;
        int leadingKpiId = 10;
        for (int i = 0; i < 4; i++) {
            // Given
            KpiResultDto resultDto = new KpiResultDto();
            if (i == 0)
                resultDto.setQ1Result(ErrorUpperData.ErrorNumber1); // 上限を超える値を設定
            else if (i == 1)
                resultDto.setQ2Result(ErrorUpperData.ErrorNumber1);
            else if (i == 2)
                resultDto.setQ3Result(ErrorUpperData.ErrorNumber1);
            else if (i == 3)
                resultDto.setQ4Result(ErrorUpperData.ErrorNumber1);

            // When
            Exception ex = assertThrows(ThemeRegistrationException.class, () -> {
                leadingKpiService.updateLeadingKpiResult(themeId, leadingKpiId, resultDto);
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
            KpiResultDto resultDto = new KpiResultDto();
            if (i == 0)
                resultDto.setQ1Result(ErrorUpperData.ErrorNumber2); // 上限を超える値を設定
            else if (i == 1)
                resultDto.setQ2Result(ErrorUpperData.ErrorNumber2);
            else if (i == 2)
                resultDto.setQ3Result(ErrorUpperData.ErrorNumber2);
            else if (i == 3)
                resultDto.setQ4Result(ErrorUpperData.ErrorNumber2);

            // When
            Exception ex = assertThrows(ThemeRegistrationException.class, () -> {
                leadingKpiService.updateLeadingKpiResult(themeId, leadingKpiId, resultDto);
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

    @Test
    void testUpdateLeadingKpiResult_withNegativeValue_throwsException() {
        int themeId = 1;
        int leadingKpiId = 10;
        for (int i = 0; i < 4; i++) {
            // Given
            KpiResultDto resultDto = new KpiResultDto();
            if (i == 0)
                resultDto.setQ1Result(ErrorLowerData.ErrorLowerNumber1); // 下限を超える値を設定
            else if (i == 1)
                resultDto.setQ2Result(ErrorLowerData.ErrorLowerNumber1);
            else if (i == 2)
                resultDto.setQ3Result(ErrorLowerData.ErrorLowerNumber1);
            else if (i == 3)
                resultDto.setQ4Result(ErrorLowerData.ErrorLowerNumber1);

            // When
            Exception ex = assertThrows(ThemeRegistrationException.class, () -> {
                leadingKpiService.updateLeadingKpiResult(themeId, leadingKpiId, resultDto);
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
            KpiResultDto resultDto = new KpiResultDto();
            if (i == 0)
                resultDto.setQ1Result(ErrorLowerData.ErrorLowerNumber2); // 下限を超える値を設定
            else if (i == 1)
                resultDto.setQ2Result(ErrorLowerData.ErrorLowerNumber2);
            else if (i == 2)
                resultDto.setQ3Result(ErrorLowerData.ErrorLowerNumber2);
            else if (i == 3)
                resultDto.setQ4Result(ErrorLowerData.ErrorLowerNumber2);

            // When
            Exception ex = assertThrows(ThemeRegistrationException.class, () -> {
                leadingKpiService.updateLeadingKpiResult(themeId, leadingKpiId, resultDto);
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

    @Test
    void testUpdateLeadingKpiResult_withMaxValue_succeeds() {
        int themeId = 1;
        int leadingKpiId = 10;
        KpiResultDto resultDto = new KpiResultDto();
        // 20 digits, 10 after decimal
        resultDto.setQ1Result(LimitUpperData.LimitNumber1);
        resultDto.setQ2Result(LimitUpperData.LimitNumber1);
        resultDto.setQ3Result(LimitUpperData.LimitNumber1);
        resultDto.setQ4Result(LimitUpperData.LimitNumber1);
        when(leadingKpiRepository.findById(leadingKpiId)).thenReturn(java.util.Optional.of(leadingKpi));
        when(leadingKpiRepository.save(any(LeadingKpi.class))).thenReturn(leadingKpi);
        assertDoesNotThrow(() -> leadingKpiService.updateLeadingKpiResult(themeId, leadingKpiId, resultDto));
    }

    @Test
    void testUpdateLeadingKpiResult_withMinValue_succeeds() {
        int themeId = 1;
        int leadingKpiId = 10;
        KpiResultDto resultDto = new KpiResultDto();
        resultDto.setQ1Result(LimitLowerData.LowerNumber1);
        resultDto.setQ2Result(LimitLowerData.LowerNumber1);
        resultDto.setQ3Result(LimitLowerData.LowerNumber1);
        resultDto.setQ4Result(LimitLowerData.LowerNumber1);
        when(leadingKpiRepository.findById(leadingKpiId)).thenReturn(java.util.Optional.of(leadingKpi));
        when(leadingKpiRepository.save(any(LeadingKpi.class))).thenReturn(leadingKpi);
        assertDoesNotThrow(() -> leadingKpiService.updateLeadingKpiResult(themeId, leadingKpiId, resultDto));
    }

    @Test
    void testDeleteLeadingKpi_success() {
        int leadingKpiId = 10;
        when(leadingKpiRepository.findById(leadingKpiId)).thenReturn(java.util.Optional.of(leadingKpi));
        assertDoesNotThrow(() -> leadingKpiService.deleteLeadingKpi(leadingKpiId));
        verify(leadingKpiRepository, times(1)).deleteById(leadingKpiId);
    }

    @Test
    void testGetLeadingKpiInfo_success() {
        int leadingKpiId = 10;
        when(leadingKpiRepository.findById(leadingKpiId)).thenReturn(java.util.Optional.of(leadingKpi));
        assertDoesNotThrow(() -> leadingKpiService.getLeadingKpiInfo(leadingKpiId));
        assertNotNull(leadingKpiService.getLeadingKpiInfo(leadingKpiId));
    }

    @Test
    void testGetLeadingKpiResult_success() {
        int leadingKpiId = 10;
        // Set up some result values in the entity
        leadingKpi.setQ1Result(BigDecimal.ONE);
        leadingKpi.setQ2Result(BigDecimal.TEN);
        leadingKpi.setQ3Result(BigDecimal.ZERO);
        leadingKpi.setQ4Result(BigDecimal.valueOf(5));
        when(leadingKpiRepository.findById(leadingKpiId)).thenReturn(java.util.Optional.of(leadingKpi));
        assertDoesNotThrow(() -> leadingKpiService.getLeadingKpiResult(leadingKpiId));
        assertNotNull(leadingKpiService.getLeadingKpiResult(leadingKpiId));
    }
}
