package jp.co.toshiba.ditc.themekpi.dto;

import java.util.List;


/**
 * テーマ一覧用情報DTOクラス。
 * <p>テーマ一覧画面用のテーマKPI情報を保持するDTOクラス。</p>
 * <ul>
 *   <li>テーマID</li>
 *   <li>テーマ名</li>
 *   <li>大テーマカテゴリ</li>
 *   <li>セグメント</li>
 *   <li>技術領域</li>
 *   <li>ライフサイクル</li>
 *   <li>主担当部門</li>
 *   <li>テーマ責任者</li>
 *   <li>骨太の方針</li>
 *   <li>年度</li>
 *   <li>結果指標</li>
 *   <li>達成値</li>
 * </ul>
 */
public class ThemeListItemDto {

    /**
     * テーマID
     * 
     * <p>テーマの一意な識別子となるID。必須項目。最大10文字</p>
     */
    private String id;

    /**
     * テーマカスタムID。
     * 
     * <p>ユーザがテーマを管理するために用いるID。ASCII文字。</p>
     */
    private String customId;

    /** 
     * テーマ名
     * 
     * <p>テーマの識別子となる、テーマを表す。最大30文字</p>
     */
    private String themeName;

    /** 
     * 大テーマ 
     * 
     * <p>テーマの大テーマを表す。最大30文字</p>
     */
    private String majorThemeCategory;

    /** 
     * セグメント 
     * 
     * <p>テーマのセグメントを表す。最大30文字</p>
    */
    private String segment;

    /** 
     * 技術領域 
     * 
     * <p>テーマが関連する技術領域を表す。最大30文字</p>
    */
    private String techDomain;

    /** 
     * ライフサイクル 
     * 
     * <p>テーマのライフサイクルを表す。最大30文字</p>
    */
    private String lifeCycle;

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
     * 骨太の方針
     * 
     * <p>テーマの骨太の方針を表す。最大30文字</p>
     */
    private String policy;

    /**
     * 年度
     * 
     * <p>テーマが実施される年度。必須項目。4桁の西暦</p>
     */
    private Integer fiscalYear;

    /** 
     * 結果指標定義
     * 
     * <p>結果指標定義名。最大20文字。</p>
    */
    private List<String> outcomeKpiDefinition;

    /** 達成値 
     * 
     * <p>テーマの中間指標や先行指標が達成かどうかを示す。</p>
    */
    private boolean complete;

    /**
     * デフォルトコンストラクタ
     */
    public ThemeListItemDto() {}

    /**
     * コンストラクタ
     * @param id テーマID
     * @param customId テーマカスタムID
     * @param themeName テーマ名
     * @param majorThemeCategory 大テーマ
     * @param segment セグメント
     * @param techDomain 技術領域
     * @param lifeCycle ライフサイクル
     * @param themeDivision 主担当部門
     * @param ditcMember テーマ責任者
     * @param policy 骨太の方針
     * @param fiscalYear 年度
     * @param outcomeKpiDefinition 結果指標定義
     * @param complete 達成値
     */
    public ThemeListItemDto(String id, String customId, String themeName, String majorThemeCategory, String segment,
                    String techDomain, String lifeCycle, String themeDivision,
                    String ditcMember, String policy, Integer fiscalYear, List<String> outcomeKpiDefinition, boolean complete) {
        this.id = id;
        this.customId = customId;
        this.themeName = themeName;
        this.majorThemeCategory = majorThemeCategory;
        this.segment = segment;
        this.techDomain = techDomain;
        this.lifeCycle = lifeCycle;
        this.themeDivision = themeDivision;
        this.ditcMember = ditcMember;
        this.policy = policy;
        this.fiscalYear = fiscalYear;
        this.outcomeKpiDefinition = outcomeKpiDefinition;
        this.complete = complete;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCustomId() {
        return customId;
    }

    public void setCustomId(String customId) {
        this.customId = customId;
    }

    public String getThemeName() {
        return themeName;
    }
    
    public void setThemeName(String themeName) {
        this.themeName = themeName;
    }
    
    public String getMajorThemeCategory() {
        return majorThemeCategory;
    }
    
    public void setMajorThemeCategory(String majorThemeCategory) {
        this.majorThemeCategory = majorThemeCategory;
    }
    
    public String getSegment() {
        return segment;
    }
    
    public void setSegment(String segment) {
        this.segment = segment;
    }
    
    public String getTechDomain() {
        return techDomain;
    }
    
    public void setTechDomain(String techDomain) {
        this.techDomain = techDomain;
    }
    
    public String getLifeCycle() {
        return lifeCycle;
    }
    
    public void setLifeCycle(String lifeCycle) {
        this.lifeCycle = lifeCycle;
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

    public String getPolicy() {
        return policy;
    }

    public void setPolicy(String policy) {
        this.policy = policy;
    }

    public Integer getFiscalYear() {
        return fiscalYear;
    }

    public void setFiscalYear(Integer fiscalYear) {
        this.fiscalYear = fiscalYear;
    }

    public List<String> getOutcomeKpiDefinition() {
        return outcomeKpiDefinition;
    }

    public void setOutcomeKpiDefinition(List<String> outcomeKpiDefinition) {
        this.outcomeKpiDefinition = outcomeKpiDefinition;
    }

    public boolean isComplete() {
        return complete;
    }

    public void setComplete(boolean complete) {
        this.complete = complete;
    }
}
