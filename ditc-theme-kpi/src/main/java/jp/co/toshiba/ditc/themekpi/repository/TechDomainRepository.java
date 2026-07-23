package jp.co.toshiba.ditc.themekpi.repository;

import jp.co.toshiba.ditc.themekpi.entity.TechDomain;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

/**
 * TechDomain エンティティに対応するリポジトリインターフェース。
 * 
 * <p>Spring Data JPA を使用して、基本的なCRUD操作を提供。</p>
 * 
 * <p>主な機能</p>
 * <ul>
 *   <li>指定された名前で技術ドメインを検索</li>
 *   <li>指定された年度が範囲内にある技術ドメインを検索</li>
 * </ul>
 */
@Repository
public interface TechDomainRepository extends JpaRepository<TechDomain, Integer> {

    /**
     * 指定された名前で技術ドメインを検索する。
     * 
     * @param name 技術ドメイン名
     * @return 名前が一致する技術ドメインのリスト
     */
    @Query("SELECT t FROM TechDomain t WHERE t.name = :name")
    List<TechDomain> findByName(@Param("name") String name);

    
    /**
     * 指定された年度が技術ドメインの範囲内にあるものを検索する。
     * 終了年度がnullの場合は開始年度のみで判断。
     * 
     * @param year 年度
     * @return 指定された年度に該当する技術ドメインのリスト
     */
    @Query("SELECT t FROM TechDomain t WHERE t.startYear <= :year AND (t.endYear IS NULL OR t.endYear >= :year)")
    List<TechDomain> findByYearRange(@Param("year") Integer year);

    /**
     * 指定されたIDの技術領域の年度範囲に、指定された年度が含まれるかをチェックする。
     * 
     * @param id 技術領域ID
     * @param year 年度
     * @return true: 含まれる, false: 含まれない
     */
    @Query(
        "SELECT EXISTS (" +
        "  SELECT t FROM TechDomain t " +
        "  WHERE t.id = :id AND t.startYear <= :year AND (t.endYear IS NULL OR t.endYear >= :year)" +
        ")"
    )
    boolean isValidForYear(@Param("id") Integer id, @Param("year") Integer year);
}
