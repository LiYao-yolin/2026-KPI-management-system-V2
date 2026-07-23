package jp.co.toshiba.ditc.themekpi.unit.TestFile.repository;

import jp.co.toshiba.ditc.themekpi.entity.ThemeDivision;
import jp.co.toshiba.ditc.themekpi.repository.ThemeDivisionRepository;
import jp.co.toshiba.ditc.themekpi.unit.TestDate.EntityTestDataFactory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link ThemeDivisionRepository} の単体テストクラス。
 * <p>
 * Spring Bootの {@code @DataJpaTest} を利用し、インメモリDB上で
 * リポジトリの各クエリメソッドが正しく動作するかを検証します。
 * </p>
 */
@ActiveProfiles("test")
@DataJpaTest
class ThemeDivisionRepositoryTest {

    /** テスト対象のThemeDivisionRepository */
    @Autowired
    private ThemeDivisionRepository themeDivisionRepository;

    @BeforeEach
    void insertTestData() {
        try {
            List<ThemeDivision> divisions = EntityTestDataFactory.createThemeDivisionTestData();
            for (ThemeDivision div : divisions) {
                div.setId(null); // IDをnullに設定して新規挿入を強制
                themeDivisionRepository.save(div);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * {@code findByName} メソッドが指定した名前の主担当部門のみを返すことを検証します。
     */
    @Test
    void testFindByName() {
        List<ThemeDivision> result = themeDivisionRepository.findByName("システム事業部");
        assertEquals(1, result.size());
        assertEquals("システム事業部", result.get(0).getName());
    }

    /**
     * {@code findByYearRange} メソッドが指定した年度範囲に該当する主担当部門を返すことを検証します。
     */
    @Test
    void testFindByYearRange() {
        List<ThemeDivision> result = themeDivisionRepository.findByYearRange(2026);
        assertEquals(3, result.size());
        assertTrue(result.stream().anyMatch(d -> "システム事業部".equals(d.getName())));
        assertTrue(result.stream().anyMatch(d -> "研究開発本部".equals(d.getName())));
        assertTrue(result.stream().anyMatch(d -> "AI・IoT事業部".equals(d.getName())));
    }

    /**
     * {@code isValidForYear} メソッドが年度範囲判定で正しく動作することを検証します。
     */
    @Test
    void testIsValidForYear() {
        ThemeDivision div = themeDivisionRepository.findByName("AI・IoT事業部").get(0);
        Integer id = div.getId();
        themeDivisionRepository.flush();
        id = div.getId();
        assertFalse(themeDivisionRepository.isValidForYear(id, 2025));
        assertTrue(themeDivisionRepository.isValidForYear(id, 2026));
        assertTrue(themeDivisionRepository.isValidForYear(id, 2027));
        assertTrue(themeDivisionRepository.isValidForYear(id, 2028));
        assertFalse(themeDivisionRepository.isValidForYear(id, 2029));
    }

    /**
     * isValidForYear: 終了年度がnullの場合の判定
     */
    @Test
    void testIsValidForYearWithNullEndYear() {
        ThemeDivision div = themeDivisionRepository.findByName("研究開発本部").get(0);
        themeDivisionRepository.flush();
        Integer id = div.getId();
        assertFalse(themeDivisionRepository.isValidForYear(id, 2020));
        assertTrue(themeDivisionRepository.isValidForYear(id, 2021));
        assertTrue(themeDivisionRepository.isValidForYear(id, 2030));
    }

    /**
     * findByName: 該当しない名前を指定した場合のテスト
     */
    @Test
    void testFindByNameNotFound() {
        List<ThemeDivision> result = themeDivisionRepository.findByName("存在しない部門");
        assertTrue(result.isEmpty());
    }

    /**
     * findByYearRange: 範囲外の年度を指定した場合のテスト
     */
    @Test
    void testFindByYearRangeNotFound() {
        List<ThemeDivision> result = themeDivisionRepository.findByYearRange(2020);
        // 部門H(2010-2012)は2020に該当しない
        assertTrue(result.stream().noneMatch(d -> "AI・IoT事業部".equals(d.getName())));
    }

    /**
     * findByName: nullや空文字、SQLインジェクション風の入力のテスト
     */
    @Test
    void testFindByNameWithNullAndInvalidInputs() {
        // null
        List<ThemeDivision> resultNull = themeDivisionRepository.findByName(null);
        assertTrue(resultNull.isEmpty());
        // 空文字
        List<ThemeDivision> resultEmpty = themeDivisionRepository.findByName("");
        assertTrue(resultEmpty.isEmpty());
        // SQLインジェクション風
        List<ThemeDivision> resultSql = themeDivisionRepository.findByName("' OR '1'='1");
        assertTrue(resultSql.isEmpty());
    }

    /**
     * findByYearRange: nullや極端な値のテスト
     */
    @Test
    void testFindByYearRangeWithNullAndExtremeValues() {
        // null
        List<ThemeDivision> resultNull = themeDivisionRepository.findByYearRange(null);
        assertTrue(resultNull.isEmpty());
        // 極端に小さい値
        List<ThemeDivision> resultLow = themeDivisionRepository.findByYearRange(-9999);
        assertTrue(resultLow.isEmpty());
        // 極端に大きい値
        List<ThemeDivision> resultHigh = themeDivisionRepository.findByYearRange(9999);
        assertEquals(1, resultHigh.size());
    }

    /**
     * isValidForYear: nullや極端な値のテスト
     */
    @Test
    void testIsValidForYearWithNullAndExtremeValues() {
        ThemeDivision div = themeDivisionRepository.findByName("研究開発本部").get(0);
        themeDivisionRepository.flush();
        Integer id = div.getId();
        // null id
        assertFalse(themeDivisionRepository.isValidForYear(null, 2020));
        // null year
        assertFalse(themeDivisionRepository.isValidForYear(id, null));
        // 極端に小さい値
        assertFalse(themeDivisionRepository.isValidForYear(id, -9999));
        // 極端に大きい値
        assertTrue(themeDivisionRepository.isValidForYear(id, 9999));
    }
}
