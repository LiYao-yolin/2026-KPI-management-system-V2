package jp.co.toshiba.ditc.themekpi.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

/**
 * 中間指標エンティティクラス。
 * 
 * <p>中間指標の情報を管理するエンティティ。</p>
 * <p>対応するテーブル: {@code kpi_intermediate}</p>
 */
@Entity
@Table(name = "kpi_intermediate", schema = "dev_schema",
       indexes = {
           @Index(name = "idx_kpi_intermediate_outcome_kpi_id", columnList = "outcome_kpi_id")
       })
public class MiddleKpi {
    /**
     * 中間指標ID。
     * 
     * <p>中間指標の識別ID。主キー。自動生成。最大10桁。</p>
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", length = 10)
    private Integer id;

    /**
     * 結果指標定義ID。
     * 
     * <p>結果指標の外部キー。必須項目。</p>
     * <p>参照テーブル: {@code outcome_kpi}</p>
     * <p>参照カラム: {@code id}</p>
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "outcome_kpi_id", referencedColumnName = "id", nullable = false)
    private OutcomeKpi outcomeKpi;

    /**
     * 指標定義。
     * 
     * <p>指標の定義。最大200文字。必須項目。</p>
     */
    @Column(name = "definition", nullable = false, length = 200)
    private String definition;

    /**
     * 測定項目。
     * 
     * <p>測定する項目。最大100文字。必須項目。</p>
     */
    @Column(name = "measurement_item", nullable = false, length = 100)
    private String measurementItem;

    /**
     * 単位。
     * 
     * <p>測定単位。最大10文字。必須項目。</p>
     */
    @Column(name = "unit", nullable = false, length = 10)
    private String unit;

    /**
     * 基準値。
     * 
     * <p>基準値。最大20桁、少数10桁。初期値は0。</p>
     */
    @Column(name = "baseline_value", precision = 20, scale = 10)
    private BigDecimal baselineValue;

    /**
     * 前年度実績値。
     * 
     * <p>前年度実績値。整数部分と小数部分を合わせて最大20桁（少数部分は最大10桁）。</p>
     */
    @Column(name = "last_year_value", precision = 20, scale = 10)
    private BigDecimal lastYearValue;

    /**
     * 上期目標値。
     * 
     * <p>上期目標値。整数部分と小数部分を合わせて最大20桁（少数部分は最大10桁）。</p>
     */
    @Column(name = "first_half_target", precision = 20, scale = 10)
    private BigDecimal firstHalfTarget;

    /**
     * 年度目標値。
     * 
     * <p>年度目標値。整数部分と小数部分を合わせて最大20桁（少数部分は最大10桁）。</p>
     */
    @Column(name = "annual_target", precision = 20, scale = 10)
    private BigDecimal annualTarget;

    /**
     * 1Q実績値。
     * 
     * <p>第1四半期の実績値。整数部分と小数部分を合わせて最大20桁（少数部分は最大10桁）。</p>
     */
    @Column(name = "q1_result", precision = 20, scale = 10)
    private BigDecimal q1Result;

    /**
     * 2Q実績値。
     * 
     * <p>第2四半期の実績値。整数部分と小数部分を合わせて最大20桁（少数部分は最大10桁）。</p>
     */
    @Column(name = "q2_result", precision = 20, scale = 10)
    private BigDecimal q2Result;

    /**
     * 3Q実績値。
     * 
     * <p>第3四半期の実績値。整数部分と小数部分を合わせて最大20桁（少数部分は最大10桁）。</p>
     */
    @Column(name = "q3_result", precision = 20, scale = 10)
    private BigDecimal q3Result;

    /**
     * 4Q実績値。
     * 
     * <p>第4四半期の実績値。整数部分と小数部分を合わせて最大20桁（少数部分は最大10桁）。</p>
     */
    @Column(name = "q4_result", precision = 20, scale = 10)
    private BigDecimal q4Result;

    /**
     * 作成日時。
     * 
     * <p>レコードが作成された日時。エンティティの作成時に自動設定される</p>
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
     * 評価指標対象との関連。
     * 
     * <p>中間指標に関連する評価指標対象のリスト。カスケード削除が有効。</p>
     */
    @OneToMany(mappedBy = "middleKpi", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<KpiTarget> kpiTargets;

    /**
     * デフォルトコンストラクタ
     */
    public MiddleKpi() {
    }

    /**
     * 全フィールドを指定するコンストラクタ。
     * 
     * <p>中間指標エンティティの全フィールドを指定して初期化する。
     * IDは自動生成、作成日時と更新日時は{@code @CreationTimestamp}と{@code @UpdateTimestamp}により
     * 自動的に設定されるため、パラメータには含まれない。</p>
     * 
     * @param outcomeKpi 結果指標（必須項目、外部キー: outcome_kpi.id）
     * @param definition 指標定義（必須項目、最大200文字）
     * @param measurementItem 測定項目（必須項目、最大100文字）
     * @param unit 単位（必須項目、最大10文字）
     * @param baselineValue 基準値（最大20桁）
     * @param lastYearValue 前年度実績値（最大20桁）
     * @param firstHalfTarget 上期目標値（最大20桁）
     * @param annualTarget 年度目標値（最大20桁）
     * @param q1Result 1Q実績値（最大20桁）
     * @param q2Result 2Q実績値（最大20桁）
     * @param q3Result 3Q実績値（最大20桁）
     * @param q4Result 4Q実績値（最大20桁）
     */
    public MiddleKpi(OutcomeKpi outcomeKpi, String definition, String measurementItem, String unit,
                     BigDecimal baselineValue, BigDecimal lastYearValue, BigDecimal firstHalfTarget, BigDecimal annualTarget,
                     BigDecimal q1Result, BigDecimal q2Result, BigDecimal q3Result, BigDecimal q4Result) {
        this.outcomeKpi = outcomeKpi;
        this.definition = definition;
        this.measurementItem = measurementItem;
        this.unit = unit;
        this.baselineValue = baselineValue;
        this.lastYearValue = lastYearValue;
        this.firstHalfTarget = firstHalfTarget;
        this.annualTarget = annualTarget;
        this.q1Result = q1Result;
        this.q2Result = q2Result;
        this.q3Result = q3Result;
        this.q4Result = q4Result;
    }

    // ゲッターとセッター
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public OutcomeKpi getOutcomeKpi() {
        return outcomeKpi;
    }

    public void setOutcomeKpi(OutcomeKpi outcomeKpi) {
        this.outcomeKpi = outcomeKpi;
    }

    public String getDefinition() {
        return definition;
    }

    public void setDefinition(String definition) {
        this.definition = definition;
    }

    public String getMeasurementItem() {
        return measurementItem;
    }

    public void setMeasurementItem(String measurementItem) {
        this.measurementItem = measurementItem;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public BigDecimal getBaselineValue() {
        return baselineValue;
    }

    public void setBaselineValue(BigDecimal baselineValue) {
        this.baselineValue = baselineValue;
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

    public BigDecimal getQ1Result() {
        return q1Result;
    }

    public void setQ1Result(BigDecimal q1Result) {
        this.q1Result = q1Result;
    }

    public BigDecimal getQ2Result() {
        return q2Result;
    }

    public void setQ2Result(BigDecimal q2Result) {
        this.q2Result = q2Result;
    }

    public BigDecimal getQ3Result() {
        return q3Result;
    }

    public void setQ3Result(BigDecimal q3Result) {
        this.q3Result = q3Result;
    }

    public BigDecimal getQ4Result() {
        return q4Result;
    }

    public void setQ4Result(BigDecimal q4Result) {
        this.q4Result = q4Result;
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

    public List<KpiTarget> getKpiTargets() {
        return kpiTargets;
    }

    public void setKpiTargets(List<KpiTarget> kpiTargets) {
        this.kpiTargets = kpiTargets;
    }
}
