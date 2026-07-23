package jp.co.toshiba.ditc.themekpi.repository;

import jp.co.toshiba.ditc.themekpi.entity.KpiDefinition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

/**
 * KpiDefinition エンティティに対応するリポジトリインターフェース。
 * Spring Data JPA を使用して、基本的なCRUD操作を提供。
 * 
 * <p>主な機能</p>
 * <ul>
 *   <li>指定された名前で結果指標定義を検索</li>
 * 　<li>指定された開始年度と終了年度の範囲に一致する結果指標定義を検索</li>
 * </ul>
 */
@Repository
public interface KpiDefinitionRepository extends JpaRepository<KpiDefinition, Integer> {

    

    /**
     * 指定された開始年度で結果指標定義を検索する。
     * 
     * @param startYear 開始年度
     * @return 開始年度が一致する結果指標定義のリスト
     */
    @Query("SELECT k FROM KpiDefinition k WHERE k.startYear = :startYear")
    List<KpiDefinition> findByStartYear(@Param("startYear") Integer startYear);

    /**
     * 指定された名前で結果指標定義を検索する。
     * 
     * @param name 結果指標定義名
     * @return 名前が一致する結果指標定義のリスト
     */
    @Query("SELECT k FROM KpiDefinition k WHERE k.name = :name")
    List<KpiDefinition> findByName(@Param("name") String name);

    /**
     * 指定された開始年度と終了年度の範囲に一致する結果指標定義を検索する。 
     * 終了年度がnullなら開始年度だけで判断
     * @param year 年度
     * @return 指定された年度に該当する結果指標定義のリスト
     */
    @Query("SELECT k FROM KpiDefinition k WHERE k.startYear <= :year AND (k.endYear IS NULL OR k.endYear >= :year)")
    List<KpiDefinition> findByYearRange(@Param("year") Integer year);
    
    /**
     * 指定されたIDの結果指標定義の年度範囲に、指定された年度が含まれるかをチェックする。
     * @param id 結果指標定義ID
     * @param year 年度
     * @return true: 含まれる, false: 含まれない
     */
    @Query(
        "SELECT EXISTS (" + 
        "  SELECT 1 FROM KpiDefinition k " +
        "  WHERE k.id = :id " +
        "  AND k.startYear <= :year " +
        "  AND (k.endYear IS NULL OR k.endYear >= :year) " +
        ")"
    )
    boolean isValidForYear(@Param("id") Integer id, @Param("year") Integer year);
}



