package jp.co.toshiba.ditc.themekpi.repository;

import jp.co.toshiba.ditc.themekpi.entity.LifeCycle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

/**
 * LifeCycle エンティティに対応するリポジトリインターフェース。
 * 
 * <p>Spring Data JPA を使用して、基本的なCRUD操作を提供。</p>
 * 
 * <p>主な機能</p>
 * <ul>
 *   <li>指定された名前でライフサイクルを検索</li>
 *   <li>指定された年度が範囲内にあるライフサイクルを検索</li>
 * </ul>
 */
@Repository
public interface LifeCycleRepository extends JpaRepository<LifeCycle, Integer> {

    /**
     * 指定された開始年度でライフサイクルを検索する。
     * 
     * @param startYear 開始年度
     * @return 開始年度が一致するライフサイクルのリスト
     */
    @Query("SELECT l FROM LifeCycle l WHERE l.startYear = :startYear")
    List<LifeCycle> findByStartYear(@Param("startYear") Integer startYear);

    /**
     * 指定された名前でライフサイクルを検索する。
     * 
     * @param name ライフサイクル名
     * @return 名前が一致するライフサイクルのリスト
     */
    @Query("SELECT l FROM LifeCycle l WHERE l.name = :name")
    List<LifeCycle> findByName(@Param("name") String name);

    /**
     * 指定された年度がライフサイクルの範囲内にあるものを検索する。
     * 終了年度がnullの場合は開始年度のみで判断。
     * 
     * @param year 年度
     * @return 指定された年度に該当するライフサイクルのリスト
     */
    @Query("SELECT l FROM LifeCycle l WHERE l.startYear <= :year AND (l.endYear IS NULL OR l.endYear >= :year)")
    List<LifeCycle> findByYearRange(@Param("year") Integer year);

    /**
     * 指定されたIDのライフサイクルの年度範囲に、指定された年度が含まれるかをチェックする。
     * 
     * @param id ライフサイクルID
     * @param year 年度
     * @return true: 含まれる, false: 含まれない
     */
    @Query(
        "SELECT EXISTS (" +
        "  SELECT l FROM LifeCycle l " +
        "  WHERE l.id = :id " +
        "  AND l.startYear <= :year " +
        "  AND (l.endYear IS NULL OR l.endYear >= :year) " +
        ")"
    )
    boolean isValidForYear(@Param("id") Integer id, @Param("year") Integer year);
}