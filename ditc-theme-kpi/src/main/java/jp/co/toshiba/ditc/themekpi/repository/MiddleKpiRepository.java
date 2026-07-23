package jp.co.toshiba.ditc.themekpi.repository;

import jp.co.toshiba.ditc.themekpi.entity.MiddleKpi;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * MiddleKpiエンティティのデータアクセスを行うSpring Data JPAリポジトリインターフェースです。
 * <p>主な機能：</p>
 * <ul>
 *   <li>中間指標の情報の検索・取得・保存・削除</li>
 *   <li>必要に応じてカスタムクエリメソッドの追加</li>
 * </ul>
 */
@Repository
public interface MiddleKpiRepository extends JpaRepository<MiddleKpi, Integer> {
        /**
     * テーマで中間指標を取得します。
     * @param theme_id テーマID
     * @return 指定されたテーマIDに該当する中間指標定義のリスト
     */
    @Query("SELECT k FROM MiddleKpi k WHERE k.outcomeKpi.theme.id = :theme_id")
    List<MiddleKpi> findByTheme(@Param("theme_id") Integer theme_id);
    
    /**
     * 結果指標で中間指標を取得します。
     * @param outcome_kpi_id 結果指標ID
     * @return 指定された結果指標IDに該当する中間指標定義のリスト
     */
    @Query("SELECT k FROM MiddleKpi k WHERE k.outcomeKpi.id = :outcome_kpi_id")
    List<MiddleKpi> findByOutcomeKpi(@Param("outcome_kpi_id") Integer outcome_kpi_id);
}
