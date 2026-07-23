package jp.co.toshiba.ditc.themekpi.dto;

import java.math.BigDecimal;
import java.util.List;


/**
 * 結果指標・中間指標部分情報DTOクラス
 *
 * <p>結果指標は結果指標IDと結果指標定義ID、中間指標は実績値以外の属性を保持するDTOクラス。</p>
 */
public class OutcomeMiddleKpiInfoDto {

    /**
     * 中間指標ID
     * 
     * <p>中間指標内部IDを表す。</p>
     */
    private Integer middleKpiId;
    /**
     * 結果指標定義ID
     * 
     * <p>結果指標IDを表す。必須項目。</p>
     */
    private Integer outcomeKpiDefinitionId;

    /**
     * 中間指標定義
     * 
     * <p>テーマの中間指標定義を表す。必須項目。最大200文字。</p>
     */
    private String middleKpiDefinition;

    /**
     * 中間指標の事業部・プロジェクト
     * 
     * <p>テーマの中間指標に関連する事業部・プロジェクトを表す。</p>
     */
    private List<List<String>> middleBusinessProject;

    /**
     * 計測項目
     * 
     * <p>テーマの中間指標の計測項目を表す。最大100文字。必須項目。</p>
     */
    private String measurementItem;

    /**
     * 前年度実績値
     * 
     * <p>テーマの中間指標の前年度実績値を表す。整数部分と小数部分を合わせて最大20桁（少数部分は最大10桁）。</p>
     */
    private BigDecimal lastYearValue;

    /**
     * 上期目標値
     * 
     * <p>テーマの中間指標の上期目標値を表す。整数部分と小数部分を合わせて最大20桁（少数部分は最大10桁）。</p>
     */
    private BigDecimal firstHalfTarget;

    /**
     * 年度末目標値
     * 
     * <p>テーマの中間指標の年度末目標値を表す。整数部分と小数部分を合わせて最大20桁（少数部分は最大10桁）。</p>
     */
    private BigDecimal annualTarget;

    /**
     * 基準値
     * 
     * <p>テーマの中間指標の基準値を表す。整数部分と小数部分を合わせて最大20桁（少数部分は最大10桁）。</p>
     */
    private BigDecimal baselineValue;

    /**
     * 単位
     * 
     * <p>テーマの中間指標の単位を表す。必須項目。最大10文字。</p>
     */
    private String unit;

    /**
     * デフォルトコンストラクタ
     */
    public OutcomeMiddleKpiInfoDto() {}

    /**
     * コンストラクタ
     * @param middleKpiId 中間指標ID
     * @param outcomeKpiDefinitionId 結果指標定義ID
     * @param middleKpiDefinition 中間指標定義
     * @param middleBusinessProject 中間指標の事業部・プロジェクト
     * @param measurementItem 計測項目
     * @param lastYearValue 前年度実績値
     * @param firstHalfTarget 上期目標値
     * @param annualTarget 年度末目標値
     * @param baselineValue 基準値
     * @param unit 単位
     */
    public OutcomeMiddleKpiInfoDto(Integer middleKpiId, Integer outcomeKpiDefinitionId, String middleKpiDefinition, List<List<String>> middleBusinessProject, String measurementItem, BigDecimal lastYearValue, BigDecimal firstHalfTarget, BigDecimal annualTarget, BigDecimal baselineValue, String unit) {
        this.middleKpiId = middleKpiId;
        this.outcomeKpiDefinitionId = outcomeKpiDefinitionId;
        this.middleKpiDefinition = middleKpiDefinition;
        this.middleBusinessProject = middleBusinessProject;
        this.measurementItem = measurementItem;
        this.lastYearValue = lastYearValue;
        this.firstHalfTarget = firstHalfTarget;
        this.annualTarget = annualTarget;
        this.baselineValue = baselineValue;
        this.unit = unit;
    }

    public Integer getMiddleKpiId() {
        return middleKpiId;
    }

    public void setMiddleKpiId(Integer middleKpiId) {
        this.middleKpiId = middleKpiId;
    }

    public Integer getOutcomeKpiDefinitionId() {
        return outcomeKpiDefinitionId;
    }

    public void setOutcomeKpiDefinitionId(Integer outcomeKpiDefinitionId) {
        this.outcomeKpiDefinitionId = outcomeKpiDefinitionId;
    }

    public String getMiddleKpiDefinition() {
        return middleKpiDefinition;
    }

    public void setMiddleKpiDefinition(String middleKpiDefinition) {
        this.middleKpiDefinition = middleKpiDefinition;
    }

    public List<List<String>> getMiddleBusinessProject() {
        return middleBusinessProject;
    }

    public void setMiddleBusinessProject(List<List<String>> middleBusinessProject) {
        this.middleBusinessProject = middleBusinessProject;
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
