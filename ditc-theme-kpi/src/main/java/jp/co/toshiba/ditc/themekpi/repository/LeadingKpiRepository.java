package jp.co.toshiba.ditc.themekpi.repository;

import jp.co.toshiba.ditc.themekpi.entity.LeadingKpi;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Leadingエンティティのデータアクセスを行うSpring Data JPAリポジトリインターフェースです。
 * <p>
 * 主な機能：
 * </p>
 * <ul>
 * <li>先行指標の情報の検索・取得・保存・削除</li>
 * <li>必要に応じてカスタムクエリメソッドの追加</li>
 * </ul>
 */
@Repository
public interface LeadingKpiRepository extends JpaRepository<LeadingKpi, Integer> {

    /**
     * テーマで先行指標を取得します。
     * 
     * @param theme_id テーマID
     * @return 指定されたテーマIDに該当する先行指標定義のリスト
     */
    @Query("SELECT k FROM LeadingKpi k WHERE k.theme.id = :theme_id")
    List<LeadingKpi> findByTheme(@Param("theme_id") Integer theme_id);

}
