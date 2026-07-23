package jp.co.toshiba.ditc.themekpi.repository;

import jp.co.toshiba.ditc.themekpi.entity.DitcMember;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

/**
 * DitcMemberエンティティに対応するリポジトリインターフェース。
 * 
 * <p>Spring Data JPA を使用して、基本的なCRUD操作を提供。</p>
 */
@Repository
public interface DitcMemberRepository extends JpaRepository<DitcMember, Integer> {
    /**
     * 指定された名前（姓名）でメンバーを検索する。
     * 
     * @param name メンバー名（姓名）
     * @return 名前が一致するメンバーのリスト
     */
    @Query("SELECT m FROM DitcMember m WHERE m.name = :name")
    List<DitcMember> findByName(@Param("name") String name);

    /**
     * 登録されている全員を取得する。
     * @return 全メンバーのリスト
     */
    @Query("SELECT m FROM DitcMember m")
    List<DitcMember> findAllMembers();
}