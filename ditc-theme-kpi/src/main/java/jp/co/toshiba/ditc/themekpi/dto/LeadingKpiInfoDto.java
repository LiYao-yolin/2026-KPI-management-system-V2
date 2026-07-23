package jp.co.toshiba.ditc.themekpi.dto;

import java.math.BigDecimal;


/**
 * 先行指標部分情報DTOクラス
 *
 * <p>先行指標の実績値以外の属性を保持するDTOクラス。</p>
 */
public class LeadingKpiInfoDto {
    
    /**
     * 先行指標ID
     * 
     * <p>先行指標内部IDを表す。</p>
     */
    private Integer leadingKpiId;
    /**
     * 先行指標定義
     * 
     * <p>テーマの先行指標定義を表す。必須項目。最大200文字。</p>
     */
    private String leadingKpiDefinition;

    /**
     * 測定項目
     * 
     * <p>テーマの先行指標の測定項目を表す。必須項目。最大100文字。</p>
     */
    private String measurementItem;

    /**
     * 前年度実績値
     * 
     * <p>テーマの先行指標の前年度実績値を表す。整数部分と小数部分を合わせて最大20桁（少数部分は最大10桁）。</p>
     */
    private BigDecimal lastYearValue;

    /**
     * 上期目標値
     * 
     * <p>テーマの先行指標の上期目標値を表す。整数部分と小数部分を合わせて最大20桁（少数部分は最大10桁）。</p>
     */
    private BigDecimal firstHalfTarget;

    /**
     * 年間目標値
     * 
     * <p>テーマの先行指標の年間目標値を表す。整数部分と小数部分を合わせて最大20桁（少数部分は最大10桁）。</p>
     */
    private BigDecimal annualTarget;

    /**
     * 基準値
     * 
     * <p>テーマの先行指標の基準値を表す。整数部分と小数部分を合わせて最大20桁（少数部分は最大10桁）。</p>
     */
    private BigDecimal baselineValue;

    /**
     * 単位
     * 
     * <p>テーマの先行指標の単位を表す。必須項目。最大10文字。</p>
     */
    private String unit;

    /**
     * デフォルトコンストラクタ
     */
    public LeadingKpiInfoDto() {}

    /**
     * コンストラクタ
     * @param leadingKpiId 先行指標ID
     * @param leadingKpiDefinition 先行指標定義
     * @param measurementItem 測定項目
     * @param lastYearValue 前年度実績値
     * @param firstHalfTarget 上期目標値
     * @param annualTarget 年間目標値
     * @param baselineValue 基準値
     * @param unit 単位
     */
    public LeadingKpiInfoDto(Integer leadingKpiId, String leadingKpiDefinition, String measurementItem, BigDecimal lastYearValue, BigDecimal firstHalfTarget, BigDecimal annualTarget, BigDecimal baselineValue, String unit) {
        this.leadingKpiId = leadingKpiId;
        this.leadingKpiDefinition = leadingKpiDefinition;
        this.measurementItem = measurementItem;
        this.lastYearValue = lastYearValue;
        this.firstHalfTarget = firstHalfTarget;
        this.annualTarget = annualTarget;
        this.baselineValue = baselineValue;
        this.unit = unit;
    }

    public Integer getLeadingKpiId() {
        return leadingKpiId;
    }

    public void setLeadingKpiId(Integer leadingKpiId) {
        this.leadingKpiId = leadingKpiId;
    }

    public String getLeadingKpiDefinition() {
        return leadingKpiDefinition;
    }

    public void setLeadingKpiDefinition(String leadingKpiDefinition) {
        this.leadingKpiDefinition = leadingKpiDefinition;
    }

    public String getMeasurementItem() {
        return measurementItem;
    }

    public void setMeasurementItem(String measurementItem) {
        this.measurementItem = measurementItem;
    }

    public BigDecimal getLastYearValue() {
        return lastYearValue;
    }

    public void setLastYearValue(BigDecimal lastYearValue) {
        this.lastYearValue = lastYearValue;
    }

    public BigDecimal getFirstHalfTarget() {
        return firstHalfTarget;
    }

    public void setFirstHalfTarget(BigDecimal firstHalfTarget) {
        this.firstHalfTarget = firstHalfTarget;
    }

    public BigDecimal getAnnualTarget() {
        return annualTarget;
    }

    public void setAnnualTarget(BigDecimal annualTarget) {
        this.annualTarget = annualTarget;
    }

    public BigDecimal getBaselineValue() {
        return baselineValue;
    }

    public void setBaselineValue(BigDecimal baselineValue) {
        this.baselineValue = baselineValue;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }
}
