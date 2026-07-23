package jp.co.toshiba.ditc.themekpi.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

/**
 * DITC在籍者エンティティクラス。
 * 
 * <p>DITC在籍者の情報を管理するエンティティクラス。</p>
 * <p>対応するテーブル: {@code ditc_member}</p>
 */
@Entity
@Table(name = "ditc_member",schema = "dev_schema",
       uniqueConstraints = @UniqueConstraint(columnNames = {"name"})
)
public class DitcMember {

    /**
     * DITC在籍者ID。
     * 
     * <p>システム内部で生成されるID。主キー。自動生成。</p>
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    /**
     * 氏名。
     * 
     * <p>在籍者の氏名。必須項目。最大20文字。</p>
     */
    @Column(name = "name", nullable = false, length = 20)
    private String name;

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
     * デフォルトコンストラクタ
     */
    public DitcMember() {}

    /**
     * コンストラクタ
     * 
     * <p>DITC在籍者エンティティの氏名フィールドを指定して初期化する。
     * テーマ内部IDは自動生成、作成日時と更新日時は{@code @CreationTimestamp}と{@code @UpdateTimestamp}により
     * 自動的に設定されるため、パラメータには含まれない。</p>
     * @param name メンバー名（最大20文字）
     */
    public DitcMember(String name) {
        this.name = name;
    }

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
