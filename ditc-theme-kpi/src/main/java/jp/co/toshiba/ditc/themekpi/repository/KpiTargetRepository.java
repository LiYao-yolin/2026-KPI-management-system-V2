package jp.co.toshiba.ditc.themekpi.repository;

import jp.co.toshiba.ditc.themekpi.entity.KpiTarget;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * KpiTargetエンティティのデータアクセスを行うSpring Data JPAリポジトリインターフェースです。
 * <p>主な機能：</p>
 * <ul>
 *   <li>指標評価対象の情報の検索・取得・保存・削除</li>
 *   <li>必要に応じてカスタムクエリメソッドの追加</li>
 * </ul>
 */
@Repository
public interface KpiTargetRepository extends JpaRepository<KpiTarget, Integer> {
    
    /**
     * 中間指標で指標評価対象を取得します。
     * @param middle_kpi_id 中間指標ID
     * @return 指定された中間指標IDに該当する指標評価対象のリスト
     */
    @Query("SELECT k FROM KpiTarget k WHERE k.middleKpi.id = :middle_kpi_id")
    List<KpiTarget> findByMiddleKpiId(@Param("middle_kpi_id") Integer middle_kpi_id);

    @Modifying
    @Query("DELETE FROM KpiTarget k WHERE k.middleKpi.id = :middle_kpi_id")
    void deleteByMiddleKpiId(@Param("middle_kpi_id") Integer middle_kpi_id);
}
