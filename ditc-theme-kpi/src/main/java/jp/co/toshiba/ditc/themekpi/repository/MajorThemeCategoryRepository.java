package jp.co.toshiba.ditc.themekpi.repository;

import jp.co.toshiba.ditc.themekpi.entity.MajorThemeCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

/**
 * MajorThemeCategory エンティティに対応するリポジトリインターフェース。
 * 
 * <p>Spring Data JPA を使用して、基本的なCRUD操作を提供。</p>
 * 
 * <p>主な機能</p>
 * <ul>
 *   <li>指定された名前でメジャーテーマカテゴリを検索</li>
 *   <li>指定された年度が範囲内にあるメジャーテーマカテゴリを検索</li>
 * </ul>
 */
@Repository
public interface MajorThemeCategoryRepository extends JpaRepository<MajorThemeCategory, Integer> {

    /**
     * 指定された名前でメジャーテーマカテゴリを検索する。
     * 
     * @param name メジャーテーマカテゴリ名
     * @return 名前が一致するメジャーテーマカテゴリのリスト
     */
    @Query("SELECT m FROM MajorThemeCategory m WHERE m.name = :name")
    List<MajorThemeCategory> findByName(@Param("name") String name);

    
    /**
     * 指定された年度がメジャーテーマカテゴリの範囲内にあるものを検索する。
     * 終了年度がnullの場合は開始年度のみで判断。
     * 
     * @param year 年度
     * @return 指定された年度に該当するメジャーテーマカテゴリのリスト
     */
    @Query("SELECT m FROM MajorThemeCategory m WHERE m.startYear <= :year AND (m.endYear IS NULL OR m.endYear >= :year)")
    List<MajorThemeCategory> findByYearRange(@Param("year") Integer year);

    /**
     * 指定されたIDの大テーマの年度範囲に、指定された年度が含まれるかをチェックする。
     * 
     * @param id 大テーマID
     * @param year 年度
     * @return true: 含まれる, false: 含まれない
     */
    @Query(
        "SELECT EXISTS (" +
        "  SELECT m FROM MajorThemeCategory m " +
        "  WHERE m.id = :id AND m.startYear <= :year AND (m.endYear IS NULL OR m.endYear >= :year)" +
        ")"
    )
    boolean isValidForYear(@Param("id") Integer id, @Param("year") Integer year);
}