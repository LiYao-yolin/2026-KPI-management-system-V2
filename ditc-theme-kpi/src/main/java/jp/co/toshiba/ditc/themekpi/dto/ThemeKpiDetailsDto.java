package jp.co.toshiba.ditc.themekpi.dto;

import java.util.List;
import java.util.Map;

import jp.co.toshiba.ditc.themekpi.entity.LeadingKpi;
import jp.co.toshiba.ditc.themekpi.entity.MiddleKpi;
import jp.co.toshiba.ditc.themekpi.entity.Theme;


/**
 * テーマKPI詳細DTOクラス。
 * <p>テーマ詳細画面用のテーマKPIの情報を保持するDTOクラス。</p>
 * <ul>
 *  <li>テーマ基本情報</li>
 *  <li>結果指標定義とそれに関連する中間指標</li>
 *  <li>先行指標</li>
 * </ul>
 */
public class ThemeKpiDetailsDto {
    /** 
     * テーマのカスタムID
     * 
     * <p>テーマの識別子となる、テーマを表す。最大10文字</p>
     */
    private String customId;

    /**
     * 年度
     * 
     * <p>テーマが実施される年度。必須項目。4桁の西暦</p>
     */
    private Integer fiscalYear;

    /** 
     * 技術領域 
     * 
     * <p>テーマが関連する技術領域を表す。最大20文字</p>
    */
    private String techDomain;

    /** 
     * 大テーマ 
     * 
     * <p>テーマの大テーマを表す。最大30文字</p>
     */
    private String majorThemeCategory;

    /** 
     * テーマ名
     * 
     * <p>テーマの識別子となる、テーマを表す。必須項目。最大30文字</p>
     */
    private String themeName;

    /** 
     * 主担当部門 
     * 
     * <p>テーマの主な責任を持つ部門を表す。最大30文字</p>
    */
    private String themeDivision;

    /** 
     * テーマ責任者 
     * 
     * <p>テーマの責任者となる個人を表す。最大30文字</p>
    */
    private String ditcMember;

    /** 
     * セグメント 
     * 
     * <p>テーマのセグメントを表す。最大30文字</p>
    */
    private String segment;

    /**
     * 骨太の方針
     * 
     * <p>テーマの骨太の方針を表す。最大30文字</p>
     */
    private String policy;

    /** 
     * ライフサイクル 
     * 
     * <p>テーマのライフサイクルを表す。最大30文字</p>
    */
    private String lifeCycle;

    /**
     * テーマ概要
     * 
     * <p>テーマの概要を表す。最大500文字</p>
     */
    private String themeOverview;

    /**
     * 予定成果
     * 
     * <p>テーマの成果や目標を表す。最大500文字</p>
     */
    private String expectedOutcome;

    /**
     * 結果指標に関連する中間指標
     * 
     * <p>テーマの結果指標を表す。</p>
     */
    private Map<String, List<MiddleKpi>> outcomeMiddleKpi;

    /**
     * 先行指標
     * 
     * <p>テーマの先行指標を表す。</p>
     */
    private List<LeadingKpi> leadingKpi;

    public ThemeKpiDetailsDto() {
    }

    public ThemeKpiDetailsDto(Theme themeEntity, Map<String, List<MiddleKpi>> middleKpiList, List<LeadingKpi> leadingKpiList) {
        this.customId = themeEntity.getCustomId();
        this.fiscalYear = themeEntity.getFiscalYear();
        this.techDomain = themeEntity.getTechDomain() != null ? themeEntity.getTechDomain().getName() : null;
        this.majorThemeCategory = themeEntity.getMajorThemeCategory() != null ? themeEntity.getMajorThemeCategory().getName() : null;
        this.themeName = themeEntity.getName();
        this.themeDivision = themeEntity.getThemeDivision() != null ? themeEntity.getThemeDivision().getName() : null;
        this.ditcMember = themeEntity.getDitcMember() != null ? themeEntity.getDitcMember().getName() : null;
        this.segment = themeEntity.getSegment() != null ? themeEntity.getSegment().getName() : null;
        this.policy = themeEntity.getPolicy() != null ? themeEntity.getPolicy().getName() : null;
        this.lifeCycle = themeEntity.getLifeCycle() != null ? themeEntity.getLifeCycle().getName() : null;
        this.themeOverview = themeEntity.getOverview();
        this.expectedOutcome = themeEntity.getExpectedOutcome();
        this.outcomeMiddleKpi = middleKpiList;
        this.leadingKpi = leadingKpiList;
    }
    
    public String getCustomId() {
        return customId;
    }
    public void setCustomId(String customId) {
        this.customId = customId;
    }
    public Integer getFiscalYear() {
        return fiscalYear;
    }
    public void setFiscalYear(Integer fiscalYear) {
        this.fiscalYear = fiscalYear;
    }
    public String getTechDomain() {
        return techDomain;
    }
    public void setTechDomain(String techDomain) {
        this.techDomain = techDomain;
    }
    public String getMajorThemeCategory() {
        return majorThemeCategory;
    }
    public void setMajorThemeCategory(String majorThemeCategory) {
        this.majorThemeCategory = majorThemeCategory;
    }
    public String getThemeName() {
        return themeName;
    }
    public void setThemeName(String themeName) {
        this.themeName = themeName;
    }
    public String getThemeDivision() {
        return themeDivision;
    }
    public void setThemeDivision(String themeDivision) {
        this.themeDivision = themeDivision;
    }
    public String getDitcMember() {
        return ditcMember;
    }
    public void setDitcMember(String ditcMember) {
        this.ditcMember = ditcMember;
    }
    public String getSegment() {
        return segment;
    }
    public void setSegment(String segment) {
        this.segment = segment;
    }
    public String getPolicy() {
        return policy;
    }
    public void setPolicy(String policy) {
        this.policy = policy;
    }
    public String getLifeCycle() {
        return lifeCycle;
    }
    public void setLifeCycle(String lifeCycle) {
        this.lifeCycle = lifeCycle;
    }
    public String getThemeOverview() {
        return themeOverview;
    }
    public void setThemeOverview(String themeOverview) {
        this.themeOverview = themeOverview;
    }
    public String getExpectedOutcome() {
        return expectedOutcome;
    }
    public void setExpectedOutcome(String expectedOutcome) {
        this.expectedOutcome = expectedOutcome;
    }
    public Map<String, List<MiddleKpi>> getOutcomeMiddleKpi() {
        return outcomeMiddleKpi;
    }
    public void setOutcomeMiddleKpi(Map<String, List<MiddleKpi>> outcomeMiddleKpi) {
        this.outcomeMiddleKpi = outcomeMiddleKpi;
    }
    public List<LeadingKpi> getLeadingKpi() {
        return leadingKpi;
    }
    public void setLeadingKpi(List<LeadingKpi> leadingKpi) {
        this.leadingKpi = leadingKpi;
    }
}
