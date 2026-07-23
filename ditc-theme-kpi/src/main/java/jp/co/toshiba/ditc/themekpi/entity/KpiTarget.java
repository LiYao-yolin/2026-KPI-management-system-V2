package jp.co.toshiba.ditc.themekpi.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.*;

/**
 * 評価指標対象エンティティクラス。
 * 
 * <p>評価指標対象の情報を管理するエンティティクラス。</p>
 * <p>対応するテーブル: {@code kpi_target}</p>
 */
@Entity
@Table(name = "kpi_target", schema = "dev_schema",
       indexes = {
           @Index(name = "idx_kpi_target_middle_kpi_id", columnList = "middle_kpi_id")
       })
public class KpiTarget {

    /**
     * 評価対象ID。
     * 
     * <p>評価対象の識別ID。主キー。自動生成。</p>
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    /**
     * 中間指標ID。
     * 
     * <p>中間指標の外部キー。必須項目</p>
     * <p>参照テーブル: {@code middle_kpi}</p>
     * <p>参照カラム: {@code id}</p>
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "middle_kpi_id", nullable = false, referencedColumnName = "id")
    private MiddleKpi middleKpi;

    /**
     * 事業部。
     * <p>事業部の名称。最大20文字。</p>
     */
    @Column(name = "business_division", length = 20)
    private String businessDivision;

    /**
     * プロジェクト。
     * <p>プロジェクトの名称。最大20文字。</p>
     */
    @Column(name = "project", length = 20)
    private String project;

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
     * デフォルトコンストラクタ。
     */
    public KpiTarget() {   
    }

    /**
     * 全フィールドを指定するコンストラクタ。
     * 
     * <p>KPIターゲットエンティティの全フィールドを指定して初期化する。
     * IDは自動生成、作成日時と更新日時は{@code @CreationTimestamp}と{@code @UpdateTimestamp}により
     * 自動的に設定されるため、パラメータには含まれない。</p>
     * 
     * @param middleKpi 中間指標（必須項目、外部キー: middle_kpi.id）
     * @param businessDivision 事業部（最大20文字）
     * @param project プロジェクト（最大20文字）
     */
    public KpiTarget(MiddleKpi middleKpi, String businessDivision, String project) {
        this.middleKpi = middleKpi;
        this.businessDivision = businessDivision;
        this.project = project;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public MiddleKpi getMiddleKpi() {
        return middleKpi;
    }

    public void setMiddleKpi(MiddleKpi middleKpi) {
        this.middleKpi = middleKpi;
    }

    public String getBusinessDivision() {
        return businessDivision;
    }

    public void setBusinessDivision(String businessDivision) {
        this.businessDivision = businessDivision;
    }

    public String getProject() {
        return project;
    }

    public void setProject(String project) {
        this.project = project;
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
}

