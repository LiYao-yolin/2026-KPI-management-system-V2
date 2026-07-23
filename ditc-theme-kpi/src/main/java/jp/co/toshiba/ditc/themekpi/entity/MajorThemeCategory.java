package jp.co.toshiba.ditc.themekpi.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

/**
 * 大テーマエンティティクラス。
 * 
 * <p>以下のデータを管理する:</p>
 * <ul>
 *  <li>大テーマID（主キー）</li>
 *  <li>大テーマ名</li>
 *  <li>適用開始年度</li>
 *  <li>適用終了年度</li>
 *  <li>作成日時</li>
 *  <li>更新日時</li>
 * </ul>
 * 
 * <p>対応するテーブル: {@code major_theme_category}</p>
 */
@Entity
@Table(name = "major_theme_category", schema = "dev_schema")
public class MajorThemeCategory {

    /**
     * 大テーマID。
     * 
     * <p>大テーマのID。主キー。自動生成。</p>
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false, updatable = false)
    private Integer id;

    /**
     * 大テーマ名。
     * 
     * <p>大テーマの名称。必須項目。最大30文字。</p>
     */
    @Column(name = "name", nullable = false, length = 30)
    private String name;

    /**
     * 適用開始年度。
     * 
     * <p>適用開始の年度。必須項目。4桁の西暦。</p>
     */
    @Column(name = "start_year", nullable = false)
    private Integer startYear;

    /**
     * 適用終了年度。
     * 
     * <p>適用終了の年度。4桁の西暦。</p>
     */
    @Column(name = "end_year", nullable = true)
    private Integer endYear = null;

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
    public MajorThemeCategory() {
    }

    /**
     * 全フィールドを指定するコンストラクタ。
     * 
     * <p>大テーマの全フィールドを指定して初期化する。
     * IDは自動生成、作成日時と更新日時は{@code @CreationTimestamp}と{@code @UpdateTimestamp}により
     * 自動的に設定されるため、パラメータには含まれない。</p>
     * 
     * @param name 大テーマ名（必須項目、最大30文字）
     * @param startYear 適用開始年度（必須項目、4桁の西暦）
     * @param endYear 適用終了年度（4桁の西暦）
     */
    public MajorThemeCategory(String name, Integer startYear, Integer endYear) {
        this.name = name;
        this.startYear = startYear;
        this.endYear = endYear;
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