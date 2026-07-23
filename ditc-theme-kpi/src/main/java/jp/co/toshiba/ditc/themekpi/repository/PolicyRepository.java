package jp.co.toshiba.ditc.themekpi.repository;

import jp.co.toshiba.ditc.themekpi.entity.Policy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

/**
 * Policy エンティティに対応するリポジトリインターフェース。
 * 
 * <p>Spring Data JPA を使用して、基本的なCRUD操作を提供。</p>
 * 
 * <p>主な機能</p>
 * <ul>
 *   <li>指定された名前でポリシーを検索</li>
 *   <li>指定された年度が範囲内にあるポリシーを検索</li>
 * </ul>
 */
@Repository
public interface PolicyRepository extends JpaRepository<Policy, Integer> {

    /**
     * 指定された名前でポリシーを検索する。
     * 
     * @param name ポリシー名
     * @return 名前が一致するポリシーのリスト
     */
    @Query("SELECT p FROM Policy p WHERE p.name = :name")
    List<Policy> findByName(@Param("name") String name);

    
    /**
     * 指定された年度がポリシーの範囲内にあるものを検索する。
     * 終了年度がnullの場合は開始年度のみで判断。
     * 
     * @param year 年度
     * @return 指定された年度に該当するポリシーのリスト
     */
    @Query("SELECT p FROM Policy p WHERE p.startYear <= :year AND (p.endYear IS NULL OR p.endYear >= :year)")
    List<Policy> findByYearRange(@Param("year") Integer year);

    /**
     * 指定されたIDの骨太の方針の年度範囲に、指定された年度が含まれるかをチェックする。
     * 
     * @param id 骨太の方針ID
     * @param year 年度
     * @return true: 含まれる, false: 含まれない
     */
    @Query(
        "SELECT EXISTS (" +
        "  SELECT p FROM Policy p " +
        "  WHERE p.id = :id AND p.startYear <= :year AND (p.endYear IS NULL OR p.endYear >= :year)" +
        ")"
    )
    boolean isValidForYear(@Param("id") Integer id, @Param("year") Integer year);
}