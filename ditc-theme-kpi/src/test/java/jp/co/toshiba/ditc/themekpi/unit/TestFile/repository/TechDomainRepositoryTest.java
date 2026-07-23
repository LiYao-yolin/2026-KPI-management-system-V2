package jp.co.toshiba.ditc.themekpi.unit.TestFile.repository;

import jp.co.toshiba.ditc.themekpi.entity.TechDomain;
import jp.co.toshiba.ditc.themekpi.repository.TechDomainRepository;
import jp.co.toshiba.ditc.themekpi.unit.TestDate.EntityTestDataFactory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link TechDomainRepository} の単体テストクラス。
 * <p>
 * Spring Bootの {@code @DataJpaTest} を利用し、インメモリDB上で
 * リポジトリの各クエリメソッドが正しく動作するかを検証します。
 * </p>
 */
@ActiveProfiles("test")
@DataJpaTest
class TechDomainRepositoryTest {

    @Autowired
    private TechDomainRepository techDomainRepository;

    @BeforeEach
    void insertTestData() {
        try {
            List<TechDomain> domains = EntityTestDataFactory.createTechDomainTestData();
            for (TechDomain d : domains) {
                d.setId(null); // IDをnullに設定して新規挿入を強制
                techDomainRepository.save(d);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test
    void testFindByName() {
        List<TechDomain> result = techDomainRepository.findByName("AI・機械学習");
        assertEquals(1, result.size());
        assertEquals("AI・機械学習", result.get(0).getName());
    }

    @Test
    void testFindByYearRange() {
        List<TechDomain> result = techDomainRepository.findByYearRange(2026);
        assertEquals(3, result.size());
        assertTrue(result.stream().anyMatch(d -> "AI・機械学習".equals(d.getName())));
        assertTrue(result.stream().anyMatch(d -> "クラウドコンピューティング".equals(d.getName())));
        assertTrue(result.stream().anyMatch(d -> "データサイエンス".equals(d.getName())));
    }

    @Test
    void testIsValidForYear() {
        TechDomain d = techDomainRepository.findByName("データサイエンス").get(0);
        techDomainRepository.flush();
        Integer id = d.getId();
        assertFalse(techDomainRepository.isValidForYear(id, 2025));
        assertTrue(techDomainRepository.isValidForYear(id, 2026));
        assertTrue(techDomainRepository.isValidForYear(id, 2027));
        assertTrue(techDomainRepository.isValidForYear(id, 2028));
        assertFalse(techDomainRepository.isValidForYear(id, 2029));
    }

    @Test
    void testIsValidForYearWithNullEndYear() {
        TechDomain d = techDomainRepository.findByName("クラウドコンピューティング").get(0);
        techDomainRepository.flush();
        Integer id = d.getId();
        assertFalse(techDomainRepository.isValidForYear(id, 2020));
        assertTrue(techDomainRepository.isValidForYear(id, 2021));
        assertTrue(techDomainRepository.isValidForYear(id, 2030));
    }

    @Test
    void testFindByNameNotFound() {
        List<TechDomain> result = techDomainRepository.findByName("存在しない技術");
        assertTrue(result.isEmpty());
    }

    @Test
    void testFindByYearRangeNotFound() {
        List<TechDomain> result = techDomainRepository.findByYearRange(2020);
        // 技術H(2010-2012)は2020に該当しない
        assertTrue(result.stream().noneMatch(d -> "AI・機械学習".equals(d.getName())));
    }

    @Test
    void testFindByNameWithNullAndInvalidInputs() {
        // null
        List<TechDomain> resultNull = techDomainRepository.findByName(null);
        assertTrue(resultNull.isEmpty());
        // 空文字
        List<TechDomain> resultEmpty = techDomainRepository.findByName("");
        assertTrue(resultEmpty.isEmpty());
        // SQLインジェクション風
        List<TechDomain> resultSql = techDomainRepository.findByName("' OR '1'='1");
        assertTrue(resultSql.isEmpty());
    }

    @Test
    void testFindByYearRangeWithNullAndExtremeValues() {
        // null
        List<TechDomain> resultNull = techDomainRepository.findByYearRange(null);
        assertTrue(resultNull.isEmpty());
        // 極端に小さい値
        List<TechDomain> resultLow = techDomainRepository.findByYearRange(-9999);
        assertTrue(resultLow.isEmpty());
        // 極端に大きい値
        List<TechDomain> resultHigh = techDomainRepository.findByYearRange(9999);
        assertEquals(1, resultHigh.size());
    }

    @Test
    void testIsValidForYearWithNullAndExtremeValues() {
        TechDomain d = techDomainRepository.findByName("クラウドコンピューティング").get(0);
        techDomainRepository.flush();
        Integer id = d.getId();
        // null id
        assertFalse(techDomainRepository.isValidForYear(null, 2020));
        // null year
        assertFalse(techDomainRepository.isValidForYear(id, null));
        // 極端に小さい値
        assertFalse(techDomainRepository.isValidForYear(id, -9999));
        // 極端に大きい値
        assertTrue(techDomainRepository.isValidForYear(id, 9999));
    }
}
