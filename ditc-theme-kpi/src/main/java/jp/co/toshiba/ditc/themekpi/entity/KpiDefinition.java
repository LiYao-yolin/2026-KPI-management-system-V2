package jp.co.toshiba.ditc.themekpi.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

/**
 * 結果指標定義エンティティクラス。
 * 
 * <p>以下のデータを管理する:</p>
 * <ul>
 *  <li>結果指標定義ID（主キー）</li>
 *  <li>結果指標定義名</li>
 *  <li>開始年度</li>
 *  <li>終了年度</li>
 *  <li>作成日時</li>
 *  <li>更新日時</li>
 * </ul>
 * 
 * <p>対応するテーブル: {@code kpi_definition}</p>
 */
@Entity
@Table(name = "kpi_definition", schema = "dev_schema")
public class KpiDefinition {

    /**
     * 結果指標定義ID。
     * 
     * <p>結果指標のID。主キー。必須項目。</p>
     * <p>自動生成される一意の識別子。</p>
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false, updatable = false)
    private Integer id;

    /**
     * 指標定義名。
     * 
     * <p>指標定義名。必須項目。最大20文字。</p>
     */
    @Column(name = "name", nullable = false, length = 20)
    private String name;

    /**
     * 適用開始年度。
     * 
     * <p>指標定義が有効な期間の開始年度。必須項目。4桁の西暦。</p>
     */
    @Column(name = "start_year", nullable = false)
    private Integer startYear;

    /**
     * 適用終了年度。
     * 
     * <p>指標定義が有効な期間の終了年度。4桁の西暦。</p>
     */
    @Column(name = "end_year", nullable = true)
    private Integer endYear;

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
    public KpiDefinition() {
    }

    // Getter/Setter

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getStartYear() {
        return startYear;
    }

    public void setStartYear(Integer startYear) {
        this.startYear = startYear;
    }

    public Integer getEndYear() {
        return endYear;
    }

    public void setEndYear(Integer endYear) {
        this.endYear = endYear;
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