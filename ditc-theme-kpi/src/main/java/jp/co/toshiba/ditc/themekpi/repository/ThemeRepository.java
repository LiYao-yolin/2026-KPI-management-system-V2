package jp.co.toshiba.ditc.themekpi.repository;

import jp.co.toshiba.ditc.themekpi.dto.ThemeInfoDto;
import jp.co.toshiba.ditc.themekpi.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

/**
 * Themeエンティティのデータアクセスを行うSpring Data JPAリポジトリインターフェースです。
 * <p>主な機能：</p>
 * <ul>
 *   <li>テーマ情報の検索・取得・保存・削除</li>
 *   <li>テーマID（主キー）による検索</li>
 *   <li>必要に応じてカスタムクエリメソッドの追加</li>
 * </ul>
 */
@Repository
public interface ThemeRepository extends JpaRepository<Theme, Integer> {

    /**
     * 年度でテーマ一覧を取得します。
     * @param fiscalYear 年度
     * @return 指定された年度に該当するテーマのリスト
     */
    @Query("SELECT t FROM Theme t WHERE t.fiscalYear = :fiscalYear ORDER BY t.customId ASC NULLS LAST")
    List<Theme> findByFiscalYear(@Param("fiscalYear") Integer fiscalYear);

    /**
     * 指定されたIDのテーマが存在するかをチェックする。
     * @param id テーマID
     * @return true: 存在する, false: 存在しない
     */
    @Query("SELECT EXISTS (SELECT 1 FROM Theme t WHERE t.id = :id)")
    boolean existsById(@Param("id") Integer id);

    /**
     * 指定されたIDのテーマ情報をThemeInfoDtoとして取得する。
     * @param id
     * @return ThemeInfoDtoオブジェクト
     */
    @Query("""
        SELECT new jp.co.toshiba.ditc.themekpi.dto.ThemeInfoDto(
          t.customId, t.name, t.fiscalYear, td.name, div.name
        )
        FROM Theme t
        LEFT JOIN t.techDomain td
        LEFT JOIN t.themeDivision div
        WHERE t.id = :id
        """)
    Optional<ThemeInfoDto> getThemeInfoDtoById(@Param("id") Integer id);
    
    /**
     * 指定されたテーマIDのテーマの年度を取得する。
     * @param themeId テーマID
     * @return テーマの年度
     */
    @Query("SELECT t.fiscalYear FROM Theme t WHERE t.id = :id")
    Integer getThemeFiscalYearById(@Param("id") Integer id);
}
