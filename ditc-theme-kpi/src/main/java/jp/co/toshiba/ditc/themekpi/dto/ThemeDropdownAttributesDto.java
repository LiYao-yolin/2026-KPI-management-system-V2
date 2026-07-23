package jp.co.toshiba.ditc.themekpi.dto;

import java.util.Map;
import java.util.List;

import jp.co.toshiba.ditc.themekpi.entity.MajorThemeCategory;
import jp.co.toshiba.ditc.themekpi.entity.TechDomain;
import jp.co.toshiba.ditc.themekpi.entity.Policy;
import jp.co.toshiba.ditc.themekpi.entity.Segment;
import jp.co.toshiba.ditc.themekpi.entity.LifeCycle;
import jp.co.toshiba.ditc.themekpi.entity.ThemeDivision;
import java.util.stream.Collectors;

/**
 * テーマ登録DTO。
 * 
 * <p>テーマ登録画面で表示する選択式項目に関する情報を保持するDTOクラス。</p>
 */
public class ThemeDropdownAttributesDto {

    /**
     * 大テーマ。
     * 
     * <p>大テーマのIDをキー、名称を値とするマップ。</p>
     */
    private Map<Integer, String> majorThemeCategories;

    /**
     * セグメント。
     * 
     * <p>セグメントのIDをキー、名称を値とするマップ。</p>
     */
    private Map<Integer, String> segments;

    /**
     * 年度のリスト。
     * 
     * <p>テーマが実施される年度のリスト。4桁の西暦。</p>
     */
    private List<Integer> fiscalYears;

    /**
     * 技術領域。
     * 
     * <p>技術領域のIDをキー、名称を値とするマップ。</p>
     */
    private Map<Integer, String> techDomains;

    /**
     * ライフサイクル。
     * 
     * <p>ライフサイクルのIDをキー、名称を値とするマップ。</p>
     */
    private Map<Integer, String> lifeCycles;

    /**
     * 主担当部門。
     * 
     * <p>主担当部門のIDをキー、名称を値とするマップ。</p>
     */
    private Map<Integer, String> themeDivisions;

    /**
     * 骨太の方針。
     * 
     * <p>骨太の方針のIDをキー、名称を値とするマップ。</p>
     */
    private Map<Integer, String> policies;

    /**
     * デフォルトコンストラクタ。
     */
    public ThemeDropdownAttributesDto() {
    }

    /**
     * 全フィールドを指定するコンストラクタ。
     * 
     * <p>テーマ登録画面で表示する選択式項目に関する全ての情報を初期化する。</p>
     * 
     * @param majorThemeCategories 大テーマのIDをキー、名称を値とするマップ
     * @param segments セグメントのIDをキー、名称を値とするマップ
     * @param fiscalYears テーマが実施される年度のリスト。4桁の西暦
     * @param techDomains 技術領域のIDをキー、名称を値とするマップ
     * @param lifeCycles ライフサイクルのIDをキー、名称を値とするマップ
     * @param themeDivisions 主担当部門のIDをキー、名称を値とするマップ
     * @param policies 骨太の方針のIDをキー、名称を値とするマップ
     */
    public ThemeDropdownAttributesDto(Map<Integer, String> majorThemeCategories, Map<Integer, String> segments,
                           List<Integer> fiscalYears, Map<Integer, String> techDomains,
                           Map<Integer, String> lifeCycles, Map<Integer, String> themeDivisions,
                           Map<Integer, String> policies) {
        this.majorThemeCategories = majorThemeCategories;
        this.segments = segments;
        this.fiscalYears = fiscalYears;
        this.techDomains = techDomains;
        this.lifeCycles = lifeCycles;
        this.themeDivisions = themeDivisions;
        this.policies = policies;
    }

    public static ThemeDropdownAttributesDto fromAttributesEntities(
        List<MajorThemeCategory> majorThemeCategories,
        List<Segment> segments,
        List<Integer> fiscalYears,
        List<TechDomain> techDomains,
        List<LifeCycle> lifeCycles,
        List<ThemeDivision> themeDivisions,
        List<Policy> policies
    ) {
        return new ThemeDropdownAttributesDto(
            majorThemeCategories.stream().collect(
                Collectors.toMap(MajorThemeCategory::getId, MajorThemeCategory::getName)
            ),
            segments.stream().collect(
                Collectors.toMap(Segment::getId, Segment::getName)
            ),
            fiscalYears,
            techDomains.stream().collect(
                Collectors.toMap(TechDomain::getId, TechDomain::getName)
            ),
            lifeCycles.stream().collect(
                Collectors.toMap(LifeCycle::getId, LifeCycle::getName)
            ),
            themeDivisions.stream().collect(
                Collectors.toMap(ThemeDivision::getId, ThemeDivision::getName)
            ),
            policies.stream().collect(
                Collectors.toMap(Policy::getId, Policy::getName)
            )
        );
    }

    // Getters and Setters
    public Map<Integer, String> getMajorThemeCategories() {
        return majorThemeCategories;
    }

    public void setMajorThemeCategories(Map<Integer, String> majorThemeCategories) {
        this.majorThemeCategories = majorThemeCategories;
    }

    public Map<Integer, String> getSegments() {
        return segments;
    }

    public void setSegments(Map<Integer, String> segments) {
        this.segments = segments;
    }

    public List<Integer> getFiscalYears() {
        return fiscalYears;
    }

    public void setFiscalYears(List<Integer> fiscalYears) {
        this.fiscalYears = fiscalYears;
    }

    public Map<Integer, String> getTechDomains() {
        return techDomains;
    }

    public void setTechDomains(Map<Integer, String> techDomains) {
        this.techDomains = techDomains;
    }

    public Map<Integer, String> getLifeCycles() {
        return lifeCycles;
    }

    public void setLifeCycles(Map<Integer, String> lifeCycles) {
        this.lifeCycles = lifeCycles;
    }

    public Map<Integer, String> getThemeDivisions() {
        return themeDivisions;
    }

    public void setThemeDivisions(Map<Integer, String> themeDivisions) {
        this.themeDivisions = themeDivisions;
    }

    public Map<Integer, String> getPolicies() {
        return policies;
    }

    public void setPolicies(Map<Integer, String> policies) {
        this.policies = policies;
    }
}
