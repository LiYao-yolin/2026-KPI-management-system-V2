package jp.co.toshiba.ditc.themekpi.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 結果指標エンティティクラス。
 * 
 * <p>以下のデータを管理する:</p>
 * <ul>
 *  <li>主キー</li>
 *  <li>テーマ内部ID</li>
 *  <li>KPI定義ID</li>
 *  <li>作成日時</li>
 *  <li>更新日時</li>
 * </ul>
 */
@Entity
@Table(name = "outcome_kpi", schema = "dev_schema",
        indexes = {
            @Index(name = "idx_outcome_kpi_theme_id", columnList = "theme_id")
        }
)
public class OutcomeKpi {

    /**
     * 主キー。
     * 
     * <p>内部で生成される結果指標のID。主キー。自動生成。</p>
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false, updatable = false)
    private Integer id;

    /**
     * テーマ内部ID。
     * 
     * <p>テーマへの外部キー。必須項目。</p>
     * <p>参照テーブル: {@code themes}</p>
     * <p>参照カラム: {@code id}</p>
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "theme_id", referencedColumnName = "id", nullable = false)
    private Theme theme;

    /**
     * 結果指標定義ID
     * 
     * <p>指標定義の外部キー。必須項目。</p>
     * <p>参照テーブル: {@code kpi_definition}</p>
     * <p>参照カラム: {@code id}</p>
     */
    @ManyToOne
    @JoinColumn(name = "kpi_definition_id", referencedColumnName = "id", nullable = false)
    private KpiDefinition kpiDefinition;

    /**
     * 作成日時。
     * 
     * <p>レコードが作成された日時。エンティティの作成時に自動設定される。</p>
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
     * 中間指標との関連。
     * 
     * <p>結果指標に関連する中間指標のリスト。カスケード削除が有効。</p>
     */
    @OneToMany(mappedBy = "outcomeKpi", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MiddleKpi> middleKpis;

    /**
     * デフォルトコンストラクタ。
     */
    public OutcomeKpi() {
    }

    // Getter/Setter

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Theme getTheme() {
        return theme;
    }

    public void setTheme(Theme theme) {
        this.theme = theme;
    }

    public KpiDefinition getKpiDefinition() {
        return kpiDefinition;
    }

    public void setKpiDefinition(KpiDefinition kpiDefinition) {
        this.kpiDefinition = kpiDefinition;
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

    public List<MiddleKpi> getMiddleKpis() {
        return middleKpis;
    }

    public void setMiddleKpis(List<MiddleKpi> middleKpis) {
        this.middleKpis = middleKpis;
    }
}