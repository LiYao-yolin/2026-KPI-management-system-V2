package jp.co.toshiba.ditc.themekpi.unit.TestFile.util;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import jp.co.toshiba.ditc.themekpi.util.ValidationUtil;
import java.util.stream.Stream;
import jp.co.toshiba.ditc.themekpi.entity.*;
import jp.co.toshiba.ditc.themekpi.dto.*;
import jp.co.toshiba.ditc.themekpi.unit.TestDate.*;

/**
 * ValidationUtil.validateOutcomeMiddleKpiInfoDto() のテストクラス
 * 
 * テスト1(正常系): すべての項目が必須・最大長・数値形式の条件を満たすdtoとkpiDefinitionを渡し、
 * 例外が発生しないことを確認する
 * テスト2(境界値): いずれかの項目に不正な値を設定し、IllegalArgumentExceptionが発生し、
 * 該当項目に応じたエラーメッセージが返ることを確認する
 * 
 */
public class ValidationUtilTest_OutcomeMiddleKpiInfoDto {

    private static final OutcomeMiddleKpiInfoDtoTestData TEST_DATA = new OutcomeMiddleKpiInfoDtoTestData();

    @Test
    void testValidateOutcomeMiddleKpiInfoDto_AllValidFields() {
        KpiDefinition kpiDefinition = createValidKpiDefinition();
        OutcomeMiddleKpiInfoDto dto = TEST_DATA.normalData1();

        assertDoesNotThrow(() -> {
            ValidationUtil.validateOutcomeMiddleKpiInfoDto(kpiDefinition, dto);
        });
    }

    @ParameterizedTest
    @MethodSource("provideInvalidTestCases")
    void testValidateOutcomeMiddleKpiInfoDto_InvalidFields(
            String testName,
            KpiDefinition kpiDefinition,
            OutcomeMiddleKpiInfoDto dto,
            String expectedErrorMessage) {

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            ValidationUtil.validateOutcomeMiddleKpiInfoDto(kpiDefinition, dto);
        });
        assertTrue(exception.getMessage().contains(expectedErrorMessage),
                "Expected error message not found in: " + exception.getMessage());
    }

    @ParameterizedTest
    @MethodSource("provideBoundaryTestCases")
    void testValidateOutcomeMiddleKpiInfoDto_BoundaryValues(String testName, OutcomeMiddleKpiInfoDto dto) {
        KpiDefinition kpiDefinition = createValidKpiDefinition();
        assertDoesNotThrow(() -> {
            ValidationUtil.validateOutcomeMiddleKpiInfoDto(kpiDefinition, dto);
        });
    }

    /**
     * 境界値テストケースのデータプロバイダー
     */
    static Stream<Arguments> provideBoundaryTestCases() {
        return Stream.of(
                Arguments.of("最大長境界値", TEST_DATA.LimitUpper()),
                Arguments.of("最小長境界値", TEST_DATA.LimitLower()));
    }

    /**
     * 異常系テストケースのデータプロバイダー
     */
    static Stream<Arguments> provideInvalidTestCases() {
        return Stream.of(
                Arguments.of("中間指標定義null", createValidKpiDefinition(), createNullMiddleKpiDto(), "中間指標定義は必須項目です。"),
                Arguments.of("中間指標定義空文字", createValidKpiDefinition(), createEmptyMiddleKpiDto(), "中間指標定義は必須項目です。"),
                Arguments.of("中間指標定義最大長超過", createValidKpiDefinition(), TEST_DATA.makeErrorUpperData(0, 1),
                        "中間指標定義は200文字以内で入力してください。"),

                // 結果指標定義名の異常系
                Arguments.of("結果指標定義名null", createInvalidKpiDefinition(null), TEST_DATA.normalData1(),
                        "結果指標定義名は必須項目です。"),
                Arguments.of("結果指標定義名最大長超過", createInvalidKpiDefinition(ErrorUpperData.ErrorString20_1),
                        TEST_DATA.normalData1(), "結果指標定義名は20文字以内で入力してください。"),

                Arguments.of("評価対象事業部名称最大長超過", createValidKpiDefinition(), TEST_DATA.makeErrorUpperData(1, 1),
                        "評価対象事業部名称・またはプロジェクト名称20文字以内で入力してください。"),
                Arguments.of("計測項目null", createValidKpiDefinition(), createNullMeasurementDto(), "計測項目は必須項目です。"),
                Arguments.of("計測項目最大長超過", createValidKpiDefinition(), TEST_DATA.makeErrorUpperData(2, 1),
                        "計測項目は100文字以内で入力してください。"),
                Arguments.of("測定単位null", createValidKpiDefinition(), createNullUnitDto(), "測定単位は必須項目です。"),
                Arguments.of("測定単位最大長超過", createValidKpiDefinition(), TEST_DATA.makeErrorUpperData(7, 1),
                        "測定単位は10文字以内で入力してください。"),
                Arguments.of("BigDecimal全体桁数超過", createValidKpiDefinition(), TEST_DATA.makeErrorUpperData(4, 1),
                        "整数が10桁以内で入力してください。"),
                Arguments.of("BigDecimal小数桁数超過", createValidKpiDefinition(), TEST_DATA.makeErrorUpperData(5, 1),
                        "小数が10桁以内で入力してください。"));
    }

    private static KpiDefinition createValidKpiDefinition() {
        KpiDefinition kpiDefinition = new KpiDefinition();
        kpiDefinition.setName(LimitUpperData.LimitString20_1);
        return kpiDefinition;
    }

    private static KpiDefinition createInvalidKpiDefinition(String invalidName) {
        KpiDefinition kpiDefinition = new KpiDefinition();
        kpiDefinition.setName(invalidName);
        return kpiDefinition;
    }

    // null値設定用の簡単なヘルパーメソッド
    private static OutcomeMiddleKpiInfoDto createNullMiddleKpiDto() {
        OutcomeMiddleKpiInfoDto dto = TEST_DATA.normalData1();
        dto.setMiddleKpiDefinition(null);
        return dto;
    }

    private static OutcomeMiddleKpiInfoDto createEmptyMiddleKpiDto() {
        OutcomeMiddleKpiInfoDto dto = TEST_DATA.normalData1();
        dto.setMiddleKpiDefinition("");
        return dto;
    }

    private static OutcomeMiddleKpiInfoDto createNullMeasurementDto() {
        OutcomeMiddleKpiInfoDto dto = TEST_DATA.normalData1();
        dto.setMeasurementItem(null);
        return dto;
    }

    private static OutcomeMiddleKpiInfoDto createNullUnitDto() {
        OutcomeMiddleKpiInfoDto dto = TEST_DATA.normalData1();
        dto.setUnit(null);
        return dto;
    }
}
