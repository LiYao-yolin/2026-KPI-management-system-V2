package jp.co.toshiba.ditc.themekpi.dto;

import java.util.List;

/**
 * テーマ検索DTO。
 *
 * <p>テーマ一覧画面で年度や分類項目、フィルタリング項目に関する情報を保持するDTOクラス。</p>
 */
public class ThemeSearchDto {
    /**
     * 年度。
     * 
     * <p>テーマが実施される年度のリスト。4桁の西暦。</p>
     */
    private List<Integer> fiscalYears;

    /**
     * 分類項目。
     * 
     * <p>テーマを分類する項目。</p>
     */
    private List<String> categories;

    /**
     * 大テーマのリスト。
     * 
     * <p>大テーマの名称のリスト。</p>
     */
    private List<String> majorThemeCategories;

    /**
     * セグメントのリスト。
     * 
     * <p>セグメントのリスト。</p>
     */
    private List<String> segments;

    /**
     * 技術領域のリスト。
     * 
     * <p>技術領域の名称のリスト。</p>
     */
    private List<String> techDomains;

    /**
     * ライフサイクルのリスト。
     * 
     * <p>ライフサイクルの名称のリスト。</p>
     */
    private List<String> lifeCycles;

    /**
     * 主担当部門のリスト。
     * 
     * <p>主担当部門のリスト。</p>
     */
    private List<String> themeDivisions;

    /**
     * 骨太の方針のリスト。
     * 
     * <p>骨太の方針のリスト。</p>
     */
    private List<String> policies;

    /**
     * テーマ責任者のリスト。
     * 
     * <p>テーマ責任者のリスト。</p>
     */
    private List<String> ditcMembers;

    /**
     * 結果指標定義のリスト。
     * 
     * <p>結果指標定義のリスト。</p>
     */
    private List<String> outcomeDefinitions;

    /**
     * デフォルトコンストラクタ。
     * 全リストフィールドを空リストで初期化しnullを防止。
     */
    public ThemeSearchDto() {
    this.fiscalYears = new java.util.ArrayList<>();
    this.categories = new java.util.ArrayList<>();
    this.majorThemeCategories = new java.util.ArrayList<>();
    this.segments = new java.util.ArrayList<>();
    this.techDomains = new java.util.ArrayList<>();
    this.lifeCycles = new java.util.ArrayList<>();
    this.themeDivisions = new java.util.ArrayList<>();
    this.policies = new java.util.ArrayList<>();
    this.ditcMembers = new java.util.ArrayList<>();
    this.outcomeDefinitions = new java.util.ArrayList<>();
    }

    /**
     * 全フィールドを指定するコンストラクタ。
     * 
     * <p>テーマ検索に必要な全ての情報を初期化する。</p>
     * 
     * @param fiscalYears テーマが実施される年度のリスト。4桁の西暦
     * @param categories テーマを分類する項目
     * @param majorThemeCategories 大テーマの名称のリスト
     * @param segments セグメントのリスト
     * @param techDomains 技術領域の名称のリスト
     * @param lifeCycles ライフサイクルの名称のリスト
     * @param themeDivisions 主担当部門のリスト
     * @param policies 骨太の方針のリスト
     * @param ditcMembers テーマ責任者のリスト
     * @param outcomeDefinitions 結果指標定義のリスト
     */
    public ThemeSearchDto(List<Integer> fiscalYears, List<String> categories, 
                         List<String> majorThemeCategories, List<String> segments,
                         List<String> techDomains, List<String> lifeCycles,
                         List<String> themeDivisions, List<String> policies,
                         List<String> ditcMembers, List<String> outcomeDefinitions) {
        this.fiscalYears = fiscalYears;
        this.categories = categories;
        this.majorThemeCategories = majorThemeCategories;
        this.segments = segments;
        this.techDomains = techDomains;
        this.lifeCycles = lifeCycles;
        this.themeDivisions = themeDivisions;
        this.policies = policies;
        this.ditcMembers = ditcMembers;
        this.outcomeDefinitions = outcomeDefinitions;
    }

    // Getters and Setters
    public List<Integer> getFiscalYears() {
        return fiscalYears;
    }

    public void setFiscalYears(List<Integer> fiscalYears) {
        this.fiscalYears = fiscalYears;
    }

    public List<String> getCategories() {
        return categories;
    }

    public void setCategories(List<String> categories) {
        this.categories = categories;
    }

    public List<String> getMajorThemeCategories() {
        return majorThemeCategories;
    }

    public void setMajorThemeCategories(List<String> majorThemeCategories) {
        this.majorThemeCategories = majorThemeCategories;
    }

    public List<String> getSegments() {
        return segments;
    }

    public void setSegments(List<String> segments) {
        this.segments = segments;
    }

    public List<String> getTechDomains() {
        return techDomains;
    }

    public void setTechDomains(List<String> techDomains) {
        this.techDomains = techDomains;
    }

    public List<String> getLifeCycles() {
        return lifeCycles;
    }

    public void setLifeCycles(List<String> lifeCycles) {
        this.lifeCycles = lifeCycles;
    }

    public List<String> getThemeDivisions() {
        return themeDivisions;
    }

    public void setThemeDivisions(List<String> themeDivisions) {
        this.themeDivisions = themeDivisions;
    }

    public List<String> getPolicies() {
        return policies;
    }

    public void setPolicies(List<String> policies) {
        this.policies = policies;
    }

    public List<String> getDitcMembers() {
        return ditcMembers;
    }

    public void setDitcMembers(List<String> ditcMembers) {
        this.ditcMembers = ditcMembers;
    }

    public List<String> getOutcomeDefinitions() {
        return outcomeDefinitions;
    }

    public void setOutcomeDefinitions(List<String> outcomeDefinitions) {
        this.outcomeDefinitions = outcomeDefinitions;
    }
}
