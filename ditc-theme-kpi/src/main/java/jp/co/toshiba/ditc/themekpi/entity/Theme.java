package jp.co.toshiba.ditc.themekpi.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

/**
 * テーマエンティティ。
 * 
 * <p>テーマの情報を管理するエンティティクラス。</p>
 * <p>対応するテーブル: {@code themes}</p>
 */
@Entity
@Table(name = "themes", schema = "dev_schema", 
       indexes = {
           @Index(name = "idx_themes_fiscal_year", columnList = "fiscal_year")
       })
public class Theme {
    
    /**
     * テーマ内部ID。
     * 
     * <p>主キー。システム内部で用いるテーマのID。自動生成。</p>
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    /**
     * テーマカスタムID。
     * 
     * <p>ユーザがテーマを管理するために用いるID。ASCII文字。</p>
     */
    @Column(name = "custom_id", length = 10)
    private String customId;

    /**
     * 技術領域ID。
     * 
     * <p>技術領域の外部キー。</p>
     * <p>参照テーブル: {@code tech_domains}</p>
     * <p>参照カラム: {@code id}</p>
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "domain_id", referencedColumnName = "id", nullable = true)
    private TechDomain techDomain;

    /**
     * 大テーマID。
     * 
     * <p>大テーマの外部キー。</p>
     * <p>参照テーブル: {@code major_theme_categories}</p>
     * <p>参照カラム: {@code id}</p>
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "theme_category_id", referencedColumnName = "id")
    private MajorThemeCategory majorThemeCategory;

    /**
     * テーマ。
     * 
     * <p>小テーマ。テーマの識別子となる、テーマを端的に表したもの。必須項目。最大30文字</p>
     */
    @Column(name = "name", nullable = false, length = 30)
    private String name;

    /**
     * 主担当部門ID
     * 
     * <p>主担当部門の外部キー。</p>
     * <p>参照テーブル: {@code theme_divisions}</p>
     * <p>参照カラム: {@code id}</p>
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "division_id", referencedColumnName = "id", nullable = true)
    private ThemeDivision themeDivision;

    /**
     * テーマ責任者ID
     * 
     * <p>テーマ責任者の外部キー。</p>
     * <p>参照テーブル: {@code ditc_members}</p>
     * <p>参照カラム: {@code id}</p>
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "responsible_id", referencedColumnName = "id", nullable = true)
    private DitcMember ditcMember;

    /**
     * セグメントID
     * 
     * <p>セグメントの外部キー。</p>
     * <p>参照テーブル: {@code segments}</p>
     * <p>参照カラム: {@code id}</p>
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "segment_id", referencedColumnName = "id", nullable = true)
    private Segment segment;

    /**
     * 骨太の方針ID
     * 
     * <p>骨太の方針の外部キー。</p>
     * <p>参照テーブル: {@code policies}</p>
     * <p>参照カラム: {@code id}</p>
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "policy_id", referencedColumnName = "id", nullable = true)
    private Policy policy;

    /**
     * ライフサイクルID
     * 
     * <p>テーマのライフサイクルの外部キー。</p>
     * <p>参照テーブル: {@code life_cycle}</p>
     * <p>参照カラム: {@code id}</p>
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "life_cycle_id", referencedColumnName = "id", nullable = true)
    private LifeCycle lifeCycle;

    /**
     * テーマ概要。
     * 
     * <p>テーマ概要。最大500文字。</p>
     */
    @Column(name = "overview", length = 500)
    private String overview;
    
    /**
     * 予定成果。
     * 
     * <p>予定成果。最大500文字。</p>
     */
    @Column(name = "expected_outcome", length = 500)
    private String expectedOutcome;
    
    /**
     * 年度。
     * 
     * <p>テーマが実施される年度。必須項目。4桁の西暦。</p>
     */
    @Column(name = "fiscal_year", nullable = false, length = 4)
    private Integer fiscalYear;

    /**
     * 作成日時。
     * 
     * <p>レコードが作成された日時。エンティティの作成時に自動設定される。更新不可。</p>
     */
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    /**
     * 更新日時。
     * 
     * <p>レコードが最後に更新された日時。エンティティの更新時に自動設定される。</p>
     */
    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    /**
     * 結果指標との関連。
     * 
     * <p>テーマに関連する結果指標のリスト。カスケード削除が有効。</p>
     */
    @OneToMany(mappedBy = "theme", cascade = CascadeType.ALL)
    private List<OutcomeKpi> outcomeKpis;

    /**
     * 先行指標との関連。
     * 
     * <p>テーマに関連する先行指標のリスト。カスケード削除が有効。</p>
     */
    @OneToMany(mappedBy = "theme", cascade = CascadeType.ALL)
    private List<LeadingKpi> leadingKpis;

    /**
     * デフォルトコンストラクタ。
     */
    public Theme() {
    }
    
    /**
     * 全フィールドを指定するコンストラクタ。
     * 
     * <p>テーマエンティティの全フィールドを指定して初期化する。
     * テーマ内部IDは自動生成、作成日時と更新日時は{@code @CreationTimestamp}と{@code @UpdateTimestamp}により
     * 自動的に設定されるため、パラメータには含まれない。</p>
     * 
     * @param customId ユーザがテーマを管理するために用いるID（ASCII文字、最大10文字）
     * @param techDomain 技術領域の外部キー
     * @param majorThemeCategory 大テーマの外部キー
     * @param theme 小テーマ。テーマの識別子となる、テーマを端的に表したもの（必須項目、最大30文字）
     * @param themeDivision 主担当部門の外部キー
     * @param ditcMember テーマ責任者の外部キー
     * @param segment セグメントの外部キー
     * @param policy 骨太の方針の外部キー
     * @param overview テーマ概要（最大500文字）
     * @param expectedOutcome 予定成果（最大500文字）
     * @param fiscalYear テーマが実施される年度（必須項目、4桁の西暦）
     */
    public Theme(String customId, TechDomain techDomain, MajorThemeCategory majorThemeCategory,
                 String name, ThemeDivision themeDivision, DitcMember ditcMember, 
                 Segment segment, Policy policy, LifeCycle lifeCycle, String overview, String expectedOutcome, 
                 Integer fiscalYear) {
        this.customId = customId;
        this.techDomain = techDomain;
        this.majorThemeCategory = majorThemeCategory;
        this.name = name;
        this.themeDivision = themeDivision;
        this.ditcMember = ditcMember;
        this.segment = segment;
        this.policy = policy;
        this.lifeCycle = lifeCycle;
        this.overview = overview;
        this.expectedOutcome = expectedOutcome;
        this.fiscalYear = fiscalYear;
    }
    
    public Integer getId() { 
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public String getCustomId() {
        return customId;
    }
    
    public void setCustomId(String customId) {
        this.customId = customId;
    }
    
    public TechDomain getTechDomain() {
        return techDomain;
    }
    
    public void setTechDomain(TechDomain techDomain) {
        this.techDomain = techDomain;
    }
    
    public MajorThemeCategory getMajorThemeCategory() {
        return majorThemeCategory;
    }
    
    public void setMajorThemeCategory(MajorThemeCategory majorThemeCategory) {
        this.majorThemeCategory = majorThemeCategory;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public ThemeDivision getThemeDivision() {
        return themeDivision;
    }
    
    public void setThemeDivision(ThemeDivision themeDivision) {
        this.themeDivision = themeDivision;
    }
    
    public DitcMember getDitcMember() {
        return ditcMember;
    }
    
    public void setDitcMember(DitcMember ditcMember) {
        this.ditcMember = ditcMember;
    }
    
    public Segment getSegment() {
        return segment;
    }
    
    public void setSegment(Segment segment) {
        this.segment = segment;
    }
    
    public Policy getPolicy() {
        return policy;
    }
    
    public void setPolicy(Policy policy) {
        this.policy = policy;
    }

    public LifeCycle getLifeCycle() {
        return lifeCycle;
    }
    
    public void setLifeCycle(LifeCycle lifeCycle) {
        this.lifeCycle = lifeCycle;
    }
    
    public String getOverview() {
        return overview;
    }
    
    public void setOverview(String overview) {
        this.overview = overview;
    }
    
    public String getExpectedOutcome() {
        return expectedOutcome;
    }
    
    public void setExpectedOutcome(String expectedOutcome) {
        this.expectedOutcome = expectedOutcome;
    }
    
    public Integer getFiscalYear() {
        return fiscalYear;
    }
    
    public void setFiscalYear(Integer fiscalYear) {
        this.fiscalYear = fiscalYear;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public List<OutcomeKpi> getOutcomeKpis() {
        return outcomeKpis;
    }

    public void setOutcomeKpis(List<OutcomeKpi> outcomeKpis) {
        this.outcomeKpis = outcomeKpis;
    }

    public List<LeadingKpi> getLeadingKpis() {
        return leadingKpis;
    }

    public void setLeadingKpis(List<LeadingKpi> leadingKpis) {
        this.leadingKpis = leadingKpis;
    }
}
