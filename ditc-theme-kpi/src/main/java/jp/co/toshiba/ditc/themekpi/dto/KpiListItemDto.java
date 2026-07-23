package jp.co.toshiba.ditc.themekpi.dto;

import java.math.BigDecimal;
import java.util.Map;


/**
 * 指標一覧用情報DTO。
 *
 * <p>テーマの指標情報一覧画面で使用するテーマKPIの情報を保持するDTOクラス。</p>
 */
public class KpiListItemDto {

    /**
     * テーマカスタムID。
     * 
     * <p>ユーザがテーマを管理するために用いるID。ASCII文字。</p>
     */
    private Integer themeId;

    /**
     * テーマ名。
     * 
     * <p>テーマの名称。必須項目。最大30文字。</p>
     */
    private String themeName;

    /**
     * テーマカスタムID。
     * 
     * <p>ユーザがテーマを管理するために用いるID。必須項目。最大10文字。ASCII文字。</p>
     */
    private String themeCustomId;

    /**
     * 年度。
     * 
     * <p>テーマが実施される年度。4桁の西暦</p>
     */
    private Integer fiscalYear;

    /**
     * 技術領域名。
     * 
     * <p>テーマの技術領域の名称。最大30文字。</p>
     */
    private String techDomain;

    /**
     * 大テーマ名。
     * 
     * <p>テーマの大テーマの名称。最大30文字。</p>
     */
    private String majorThemeCategory;

    /**
     * セグメント名。
     * 
     * <p>テーマのセグメントの名称。最大30文字。</p>
     */
    private String segment;

    /**
     * ライフサイクル名。
     * 
     * <p>テーマのライフサイクルの名称。最大30文字。</p>
     */
    private String lifeCycle;

    /**
     * 主担当部門名。
     * 
     * <p>テーマの主担当部門の名称。最大30文字。</p>
     */
    private String themeDivision;

    /**
     * テーマ責任者。
     * 
     * <p>テーマの責任者の名称。最大30文字。</p>
     */
    private String ditcMember;

    /**
     * 骨太の方針。
     * 
     * <p>テーマの骨太の方針。最大30文字。</p>
     */
    private String policy;

    /**
     * 結果指標・中間指標。
     * 
     * <p>テーマの結果指標、中間指標の計測項目と達成率を保持するマップ。</p>
     * <p>外側のマップは結果指標をキー、中間指標のマップを値とする。</p>
     * <p>内側のマップは中間指標の計測項目をキー、達成率を値とする。</p>
     * <p>結果指標は最大20文字。</p>
     * <p>中間指標の計測項目は最大100文字。達成率は整数部分と小数部分を合わせて最大20桁（小数部分は最大10桁）。</p>
     */
    private Map<String, Map<String, BigDecimal>> middleKpi;
    
    /**
     * 先行指標。
     * 
     * <p>テーマの先行指標の計測項目と達成率を保持するマップ。</p>
     * <p>先行指標の計測項目をキー、達成率を値とする。</p>
     * <p>先行指標の計測項目は最大100文字。達成率は整数部分と小数部分を合わせて最大20桁（小数部分は最大10桁）。</p>
     */
    private Map<String, BigDecimal> leadingKpi;


    /**
     * 入力するべき時期に実績値が入力されているかを識別するフラグ
     */
    private boolean inputActualValue;

    /**
     * デフォルトコンストラクタ。
     */
    public KpiListItemDto() {}

    /**
     * inputActualValue以外のフィールドを初期化するコンストラクタ。
     * 
     * @param themeId テーマID
     * @param themeName テーマ名
     * @param themeCustomId テーマカスタムID
     * @param fiscalYear 年度
     * @param techDomain 技術領域名
     * @param majorThemeCategory 大テーマ名
     * @param segment セグメント名
     * @param lifeCycle ライフサイクル名
     * @param themeDivision 主担当部門名
     * @param ditcMember テーマ責任者
     * @param policy 骨太の方針
     * @param middleKpi 結果指標・中間指標
     * @param leadingKpi 先行指標
     */
    public KpiListItemDto(Integer themeId, String themeName, String themeCustomId, Integer fiscalYear, String techDomain,
                  String majorThemeCategory, String segment, String lifeCycle,
                  String themeDivision, String ditcMember, String policy,
                  Map<String, Map<String, BigDecimal>> middleKpi, Map<String, BigDecimal> leadingKpi) {
        this.themeId = themeId;
        this.themeName = themeName;
        this.themeCustomId = themeCustomId;
        this.fiscalYear = fiscalYear;
        this.techDomain = techDomain;
        this.majorThemeCategory = majorThemeCategory;
        this.segment = segment;
        this.lifeCycle = lifeCycle;
        this.themeDivision = themeDivision;
        this.ditcMember = ditcMember;
        this.policy = policy;
        this.middleKpi = middleKpi;
        this.leadingKpi = leadingKpi;
    }

    public Integer getThemeId() {
        return themeId;
    }

    public String getThemeName() {
        return themeName;
    }

    public String getThemeCustomId() {
        return themeCustomId;
    }

    public Integer getFiscalYear() {
        return fiscalYear;
    }

    public String getTechDomain() {
        return techDomain;
    }

    public String getMajorThemeCategory() {
        return majorThemeCategory;
    }

    public String getSegment() {
        return segment;
    }

    public String getLifeCycle() {
        return lifeCycle;
    }

    public String getThemeDivision() {
        return themeDivision;
    }

    public String getDitcMember() {
        return ditcMember;
    }

    public String getPolicy() {
        return policy;
    }

    public Map<String, Map<String, BigDecimal>> getMiddleKpi() {
        return middleKpi;
    }

    public Map<String, BigDecimal> getLeadingKpi() {
        return leadingKpi;
    }

    public boolean getInputActualValue() {
        return inputActualValue;
    }

    // Setters
    public void setThemeId(Integer themeId) {
        this.themeId = themeId;
    }

    public void setThemeName(String themeName) {
        this.themeName = themeName;
    }

    public void setThemeCustomId(String themeCustomId) {
        this.themeCustomId = themeCustomId;
    }

    public void setFiscalYear(Integer fiscalYear) {
        this.fiscalYear = fiscalYear;
    }

    public void setTechDomain(String techDomain) {
        this.techDomain = techDomain;
    }

    public void setMajorThemeCategory(String majorThemeCategory) {
        this.majorThemeCategory = majorThemeCategory;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public void setLifeCycle(String lifeCycle) {
        this.lifeCycle = lifeCycle;
    }

    public void setThemeDivision(String themeDivision) {
        this.themeDivision = themeDivision;
    }

    public void setDitcMember(String ditcMember) {
        this.ditcMember = ditcMember;
    }

    public void setPolicy(String policy) {
        this.policy = policy;
    }

    public void setMiddleKpi(Map<String, Map<String, BigDecimal>> middleKpi) {
        this.middleKpi = middleKpi;
    }

    public void setLeadingKpi(Map<String, BigDecimal> leadingKpi) {
        this.leadingKpi = leadingKpi;
    }

    public void setInputActualValue(boolean inputActualValue) {
        this.inputActualValue = inputActualValue;
    }
}
