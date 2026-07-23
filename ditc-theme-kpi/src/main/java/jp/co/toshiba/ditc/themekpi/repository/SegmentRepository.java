package jp.co.toshiba.ditc.themekpi.repository;

import jp.co.toshiba.ditc.themekpi.entity.Segment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

/**
 * Segment エンティティに対応するリポジトリインターフェース。
 * 
 * <p>Spring Data JPA を使用して、基本的なCRUD操作を提供。</p>
 * 
 * <p>主な機能</p>
 * <ul>
 *   <li>指定された名前でセグメントを検索</li>
 *   <li>指定された年度が範囲内にあるセグメントを検索</li>
 * </ul>
 */
@Repository
public interface SegmentRepository extends JpaRepository<Segment, Integer> {

    /**
     * 指定された名前でセグメントを検索する。
     * 
     * @param name セグメント名
     * @return 名前が一致するセグメントのリスト
     */
    @Query("SELECT s FROM Segment s WHERE s.name = :name")
    List<Segment> findByName(@Param("name") String name);

    
    /**
     * 指定された年度がセグメントの範囲内にあるものを検索する。
     * 終了年度がnullの場合は開始年度のみで判断。
     * 
     * @param year 年度
     * @return 指定された年度に該当するセグメントのリスト
     */
    @Query("SELECT s FROM Segment s WHERE s.startYear <= :year AND (s.endYear IS NULL OR s.endYear >= :year)")
    List<Segment> findByYearRange(@Param("year") Integer year);

    /**
     * 指定されたIDのセグメントの年度範囲に、指定された年度が含まれるかをチェックする。
     * 
     * @param id セグメントID
     * @param year 年度
     * @return true: 含まれる, false: 含まれない
     */
    @Query(
        "SELECT EXISTS (" +
        "  SELECT s FROM Segment s " +
        "  WHERE s.id = :id AND s.startYear <= :year AND (s.endYear IS NULL OR s.endYear >= :year)" +
        ")"
    )
    boolean isValidForYear(@Param("id") Integer id, @Param("year") Integer year);
}