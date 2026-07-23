package jp.co.toshiba.ditc.themekpi.util;

import java.math.BigDecimal;
import java.util.List;

import jp.co.toshiba.ditc.themekpi.dto.KpiResultDto;
import jp.co.toshiba.ditc.themekpi.dto.LeadingKpiInfoDto;
import jp.co.toshiba.ditc.themekpi.dto.OutcomeMiddleKpiInfoDto;
import jp.co.toshiba.ditc.themekpi.entity.KpiDefinition;
import jp.co.toshiba.ditc.themekpi.entity.Theme;

/**
 * バリデーションユーティリティクラス。
 * 
 * <p>主な機能：</p>
 * <ul>
 *   <li>必須チェック（nullまたは空文字列）</li>
 *   <li>必須チェック（nullまたは0）</li>
 *   <li>最大長チェック（ストリング、ストリングリスト、整数）</li>
 *   <li>固定長チェック（ストリング、整数）</li>
 *   <li>数値チェック</li>
 *   <li>BigDecimalの桁数・小数点チェック（最大20桁、少数10桁）</li>
 *   <li>Themeエンティティのバリデーション</li>
 *   <li>OutcomeMiddleKpiInfoDtoのバリデーション</li>
 *   <li>LeadingKpiInfoDtoのバリデーション</li>
 *   <li>KpiResultDtoのバリデーション</li>
 *   <li>結果指標の年度範囲がテーマの年度範囲内であることを検証する</li>
 * </ul>
 */

public class ValidationUtil {
    /**
     * 必須チェック（nullまたは空文字列）
     * @param value チェック対象の文字列
     * @return true: 必須項目が入力されている, false: nullまたは空文字列
     */
    public static boolean isRequired(String value) {
        return value != null && !value.trim().isEmpty();
    }

    /**
     * 必須チェック（nullまたは0）
     * @param value チェック対象の整数
     * @return true: 必須項目が入力されている, false: nullまたは0
     */
    public static boolean isRequired(Integer value) {
        return value != null && value > 0;
    }

    /**
     * 最大長チェック（ストリング）
     * @param value チェック対象の文字列
     * @param maxLength 最大長
     * @return true: 最大長以内である, false: 最大長を超えている
     */
    public static boolean isMaxLength(String value, int maxLength) {
        return value == null || value.length() <= maxLength;
    }
    
    /**
     * 最大長チェック（ストリングリスト）
     * @param values チェック対象の文字列リスト
     * @param maxLength 最大長
     * @return true: 最大長以内である, false: 最大長を超えている
     */
    public static boolean isMaxLength(List<List<String>> values, int maxLength) {
        if (values == null) return false;
        for (List<String> innerList : values) {
            for (String value : innerList) {
                if (!isMaxLength(value, maxLength)) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * 最大長チェック（整数）
     * @param value チェック対象の整数
     * @param maxLength 最大長
     * @return true: 最大長以内である, false: 最大長を超えている
     */
    public static boolean isMaxLength(Integer value, int maxLength) {
        return value == null || String.valueOf(value).length() <= maxLength;
    }

    /**
     * 固定長チェック（ストリング）
     * @param value チェック対象の文字列
     * @param setLength 固定長
     * @return true: 固定長である, false: 固定長でない
     */
    public static boolean isExactLength(String value, int setLength) {
        return value != null && value.length() == setLength;
    }

    /**
     * 固定長チェック（整数）
     * @param value チェック対象の整数
     * @param setLength 固定長
     * @return true: 固定長である, false: 固定長でない
     */
    public static boolean isExactLength(Integer value, int setLength) {
        return value != null && String.valueOf(value).length() == setLength;
    }

    /**
     * 数値チェック
     * @param value チェック対象の文字列
     * @return true: 数値である, false: 数値でない
     */
    public static boolean isNumber(String value) {
        if (value == null) return false;
        return value.matches("^-?\\d+$");
    }

    /**
     * BigDecimalの桁数・小数点チェック（整数10桁まで、少数10桁まで）
     * @param value チェック対象のBigDecimal
     * @param identifier エラー時に表示する識別子。nullの場合は表示しない。
     * @param fieldName エラー時に表示するフィールド名
     */
    public static void validateBigDecimal(BigDecimal value, String identifier, String fieldName) {
        if (value == null) return;
        String str = value.stripTrailingZeros().toPlainString();
        String[] parts = str.split("\\.");
        int whole = parts[0].replace("-", "").length();
        int fraction = (parts.length > 1) ? parts[1].length() : 0;
        if (whole > 10) {
            throw new IllegalArgumentException(identifier == null ? fieldName + "は整数が10桁以内で入力してください。" : identifier + ": " + fieldName + "は整数が10桁以内で入力してください。");
        }
        if (fraction > 10) {
            throw new IllegalArgumentException(identifier == null ? fieldName + "は小数が10桁以内で入力してください。" : identifier + ": " + fieldName + "は小数が10桁以内で入力してください。");
        }
    }

    /**
     * BigDecimalの桁数・小数点チェック（最大20桁、少数10桁）。エラーは指摘なし。
     * @param value チェック対象のBigDecimal
     * @param fieldName エラー時に表示するフィールド名
     */
    public static void validateBigDecimal(BigDecimal value, String fieldName) {
        validateBigDecimal(value, null, fieldName);
    }

    /**
     * Themeエンティティのバリデーション
     * @param theme チェック対象のThemeエンティティ
     * @throws IllegalArgumentException バリデーションエラー時
     */
    public static void validateThemeEntity(Theme theme) {
        if (!isRequired(theme.getName())) {
            throw new IllegalArgumentException("テーマ名は必須項目です。");
        } else if (!isMaxLength(theme.getName(), 30)) {
            throw new IllegalArgumentException(theme.getName() + ": テーマ名は30文字以内で入力してください。");
        }
        if (theme.getCustomId() != null &&!isMaxLength(theme.getCustomId(), 10)) {
            throw new IllegalArgumentException(theme.getName() + ": テーマカスタムIDは10文字以内で入力してください。");
        }
        if (theme.getOverview() != null && !isMaxLength(theme.getOverview(), 500)) {
            throw new IllegalArgumentException(theme.getName() + ": テーマ概要は500文字以内で入力してください。");
        }
        if (theme.getExpectedOutcome() != null && !isMaxLength(theme.getExpectedOutcome(), 500)) {
            throw new IllegalArgumentException(theme.getName() + ": 予定成果は500文字以内で入力してください。");
        }
        if (!isRequired(theme.getFiscalYear())) {
            throw new IllegalArgumentException(theme.getName() + ": 年度は必須項目です。");
        } else if (!isExactLength(theme.getFiscalYear(), 4)) {
            throw new IllegalArgumentException(theme.getName() + ": 年度は4桁の西暦で入力してください。");
        }
        // 外部キーの項目制約チェック
        if (theme.getTechDomain() != null && !isMaxLength(theme.getTechDomain().getName(), 20)) {
            throw new IllegalArgumentException(theme.getName() + ": 技術領域は20文字以内で入力してください。");
        }
        if (theme.getMajorThemeCategory() != null && !isMaxLength(theme.getMajorThemeCategory().getName(), 30)) {
            throw new IllegalArgumentException(theme.getName() + ": 大テーマは30文字以内で入力してください。");
        }
        if (theme.getThemeDivision() != null && !isMaxLength(theme.getThemeDivision().getName(), 30)) {
            throw new IllegalArgumentException(theme.getName() + ": 主担当部門は30文字以内で入力してください。");
        }
        if (theme.getDitcMember() != null && !isMaxLength(theme.getDitcMember().getName(), 20)) {
            throw new IllegalArgumentException(theme.getName() + ": テーマ責任者は20文字以内で入力してください。");
        }
        if (theme.getSegment() != null && !isMaxLength(theme.getSegment().getName(), 30)) {
            throw new IllegalArgumentException(theme.getName() + ": セグメントは30文字以内で入力してください。");
        }
        if (theme.getPolicy() != null && !isMaxLength(theme.getPolicy().getName(), 30)) {
            throw new IllegalArgumentException(theme.getName() + ": 骨太の方針は30文字以内で入力してください。");
        }
        if (theme.getLifeCycle() != null && !isMaxLength(theme.getLifeCycle().getName(), 30)) {
            throw new IllegalArgumentException(theme.getName() + ": ライフサイクル名は30文字以内で入力してください。");
        }
    }

    /**
     * OutcomeMiddleKpiInfoDtoのバリデーション
     * @param kpiDefinition 結果指標定義エンティティ
     * @param dto チェック対象のOutcomeMiddleKpiInfoDto
     * @throws IllegalArgumentException バリデーションエラー時
     */
    public static void validateOutcomeMiddleKpiInfoDto(KpiDefinition kpiDefinition, OutcomeMiddleKpiInfoDto dto) {
        if (!isRequired(dto.getMiddleKpiDefinition())) {
            throw new IllegalArgumentException("中間指標定義は必須項目です。");
        } else if (!isMaxLength(dto.getMiddleKpiDefinition(), 200)) {
            throw new IllegalArgumentException(dto.getMiddleKpiDefinition() + ": 中間指標定義は200文字以内で入力してください。");
        }
        if (!isRequired(kpiDefinition.getName())) {
            throw new IllegalArgumentException(dto.getMiddleKpiDefinition() + ": 結果指標定義名は必須項目です。");
        } else if (!isMaxLength(kpiDefinition.getName(), 20)) {
            throw new IllegalArgumentException(dto.getMiddleKpiDefinition() + ": 結果指標定義名は20文字以内で入力してください。");
        }
        if (!isMaxLength(dto.getMiddleBusinessProject(), 20)) {
            throw new IllegalArgumentException(dto.getMiddleKpiDefinition() + ": 評価対象事業部名称・またはプロジェクト名称20文字以内で入力してください。");
        }
        if (!isRequired(dto.getMeasurementItem())) {
            throw new IllegalArgumentException(dto.getMiddleKpiDefinition() + ": 計測項目は必須項目です。");
        } else if (!isMaxLength(dto.getMeasurementItem(), 100)) {
            throw new IllegalArgumentException(dto.getMiddleKpiDefinition() + ": 計測項目は100文字以内で入力してください。");
        }
        if (!isRequired(dto.getUnit())) {
            throw new IllegalArgumentException(dto.getMiddleKpiDefinition() + ": 測定単位は必須項目です。");
        } else if (!isMaxLength(dto.getUnit(), 10)) {
            throw new IllegalArgumentException(dto.getMiddleKpiDefinition() + ": 測定単位は10文字以内で入力してください。");
        }
        validateBigDecimal(dto.getLastYearValue(), dto.getMiddleKpiDefinition(), "前年度末現状値");
        validateBigDecimal(dto.getFirstHalfTarget(), dto.getMiddleKpiDefinition(), "上期目標値");
        validateBigDecimal(dto.getAnnualTarget(), dto.getMiddleKpiDefinition(), "年度末目標値");
        validateBigDecimal(dto.getBaselineValue(), dto.getMiddleKpiDefinition(), "基準値");
    }

    /**
     * LeadingKpiInfoDtoのバリデーション
     * @param dto チェック対象のLeadingKpiInfoDto
     * @throws IllegalArgumentException バリデーションエラー時
     */
    public static void validateLeadingKpiInfoDto(LeadingKpiInfoDto dto) {
        if (!isRequired(dto.getLeadingKpiDefinition())) {
            throw new IllegalArgumentException("先行指標定義は必須項目です。");
        } else if (!isMaxLength(dto.getLeadingKpiDefinition(), 200)) {
            throw new IllegalArgumentException(dto.getLeadingKpiDefinition() + ": 先行指標定義は200文字以内で入力してください。");
        }
        if (!isRequired(dto.getMeasurementItem())) {
            throw new IllegalArgumentException(dto.getLeadingKpiDefinition() + ": 計測項目は必須項目です。");
        } else if (!isMaxLength(dto.getMeasurementItem(), 100)) {
            throw new IllegalArgumentException(dto.getLeadingKpiDefinition() + ": 計測項目は100文字以内で入力してください。");
        }
        if (!isRequired(dto.getUnit())) {
            throw new IllegalArgumentException(dto.getLeadingKpiDefinition() + ": 測定単位は必須項目です。");
        } else if (!isMaxLength(dto.getUnit(), 10)) {
            throw new IllegalArgumentException(dto.getLeadingKpiDefinition() + ": 測定単位は10文字以内で入力してください。");
        }
        validateBigDecimal(dto.getLastYearValue(), dto.getLeadingKpiDefinition(), "前年度末現状値");
        validateBigDecimal(dto.getFirstHalfTarget(), dto.getLeadingKpiDefinition(), "上期目標値");
        validateBigDecimal(dto.getAnnualTarget(), dto.getLeadingKpiDefinition(), "年度末目標値");
        validateBigDecimal(dto.getBaselineValue(), dto.getLeadingKpiDefinition(), "基準値");
    }

    /**
     * KpiResultDtoのバリデーション
     * @param dto チェック対象のKpiResultDto
     * @throws IllegalArgumentException バリデーションエラー時
     */
    public static void validateKpiResultDto(KpiResultDto dto) {
        validateBigDecimal(dto.getQ1Result(), "1Q実績値");
        validateBigDecimal(dto.getQ2Result(), "上期実績値");
        validateBigDecimal(dto.getQ3Result(), "3Q実績値");
        validateBigDecimal(dto.getQ4Result(), "下期実績値");
    }

    /**
     * 結果指標の年度範囲がテーマの年度範囲内であることを検証する。
     * @param yearRange
     * @param themeFiscalYear
     * @throws IllegalArgumentException バリデーションエラー時
     */
    public static void validateOutcomeKpiYearRange(YearRange yearRange, Integer themeFiscalYear) {

        if (yearRange == null) {
            throw new IllegalArgumentException("内部エラー：　結果指標の年度範囲は必須項目です。");
        }
        if (themeFiscalYear == null) {
            throw new IllegalArgumentException("内部エラー：　テーマの年度は必須項目です。");
        }
        if (!yearRange.isValidForTheme(themeFiscalYear)) {
            throw new IllegalArgumentException("指定された結果指標定義の年度範囲にテーマの年度が含まれていません。");
        }
    }
}
