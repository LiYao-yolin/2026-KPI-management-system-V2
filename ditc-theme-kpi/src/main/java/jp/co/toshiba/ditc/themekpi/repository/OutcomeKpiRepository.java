package jp.co.toshiba.ditc.themekpi.repository;

import jp.co.toshiba.ditc.themekpi.entity.OutcomeKpi;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * OutcomeKpiエンティティのデータアクセスを行うSpring Data JPAリポジトリインターフェースです。
 * <p>
 * 主な機能：
 * </p>
 * 
 * 
 * <ul>
 * <li>結果指標の情報の検索・取得・保存・削除</li>
 * <li>必要に応じてカスタムクエリメソッドの追加</li>
 * </ul>
 */
@Repository
public interface OutcomeKpiRepository extends JpaRepository<OutcomeKpi, Integer> {

    /**
     * テーマで結果指標を取得します。
     * 
     * @param theme_id テーマID
     * @return 指定されたテーマIDに該当する結果指標定義のリスト
     */
    @Query("SELECT k FROM OutcomeKpi k WHERE k.theme.id = :theme_id")
    List<OutcomeKpi> findByTheme(@Param("theme_id") Integer theme_id);

}
