package jp.co.toshiba.ditc.themekpi.unit.TestFile.repository;

import jp.co.toshiba.ditc.themekpi.entity.MajorThemeCategory;
import jp.co.toshiba.ditc.themekpi.repository.MajorThemeCategoryRepository;
import jp.co.toshiba.ditc.themekpi.unit.TestDate.EntityTestDataFactory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ActiveProfiles("test")
@DataJpaTest
class MajorThemeCategoryRepositoryTest {
    @Autowired
    private MajorThemeCategoryRepository majorThemeCategoryRepository;

    @BeforeEach
    void insertTestData() {
        try {
            List<MajorThemeCategory> majorCategories = EntityTestDataFactory.createMajorThemeCategoryTestData();
            for (MajorThemeCategory c : majorCategories) {
                c.setId(null); // IDをnullに設定して新規挿入を強制
                majorThemeCategoryRepository.save(c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test
    void testFindByName() {
        List<MajorThemeCategory> result = majorThemeCategoryRepository.findByName("サステナビリティ");
        assertEquals(1, result.size());
        assertEquals("サステナビリティ", result.get(0).getName());
    }

    @Test
    void testFindByYearRange() {
        List<MajorThemeCategory> result = majorThemeCategoryRepository.findByYearRange(2026);
        assertEquals(3, result.size());
        assertTrue(result.stream().anyMatch(d -> "サステナビリティ".equals(d.getName())));
        assertTrue(result.stream().anyMatch(d -> "インフラ高度化".equals(d.getName())));
        assertTrue(result.stream().anyMatch(d -> "パートナーシップ".equals(d.getName())));
    }

    @Test
    void testIsValidForYear() {
        MajorThemeCategory c = majorThemeCategoryRepository.findByName("パートナーシップ").get(0);
        majorThemeCategoryRepository.flush();
        Integer id = c.getId();
        assertFalse(majorThemeCategoryRepository.isValidForYear(id, 2025));
        assertTrue(majorThemeCategoryRepository.isValidForYear(id, 2026));
        assertTrue(majorThemeCategoryRepository.isValidForYear(id, 2027));
        assertTrue(majorThemeCategoryRepository.isValidForYear(id, 2028));
        assertFalse(majorThemeCategoryRepository.isValidForYear(id, 2029));
    }

    @Test
    void testIsValidForYearWithNullEndYear() {
        MajorThemeCategory c = majorThemeCategoryRepository.findByName("インフラ高度化").get(0);
        majorThemeCategoryRepository.flush();
        Integer id = c.getId();
        assertFalse(majorThemeCategoryRepository.isValidForYear(id, 2020));
        assertTrue(majorThemeCategoryRepository.isValidForYear(id, 2021));
        assertTrue(majorThemeCategoryRepository.isValidForYear(id, 2030));
    }

    @Test
    void testFindByNameNotFound() {
        List<MajorThemeCategory> result = majorThemeCategoryRepository.findByName("存在しないカテゴリ");
        assertTrue(result.isEmpty());
    }

    @Test
    void testFindByYearRangeNotFound() {
        List<MajorThemeCategory> result = majorThemeCategoryRepository.findByYearRange(2020);
        assertTrue(result.stream().noneMatch(d -> "サステナビリティ".equals(d.getName())));
    }

    @Test
    void testFindByNameWithNullAndInvalidInputs() {
        List<MajorThemeCategory> resultNull = majorThemeCategoryRepository.findByName(null);
        assertTrue(resultNull.isEmpty());
        List<MajorThemeCategory> resultEmpty = majorThemeCategoryRepository.findByName("");
        assertTrue(resultEmpty.isEmpty());
        List<MajorThemeCategory> resultSql = majorThemeCategoryRepository.findByName("' OR '1'='1");
        assertTrue(resultSql.isEmpty());
    }

    @Test
    void testFindByYearRangeWithNullAndExtremeValues() {
        List<MajorThemeCategory> resultNull = majorThemeCategoryRepository.findByYearRange(null);
        assertTrue(resultNull.isEmpty());
        List<MajorThemeCategory> resultLow = majorThemeCategoryRepository.findByYearRange(-9999);
        assertTrue(resultLow.isEmpty());
        List<MajorThemeCategory> resultHigh = majorThemeCategoryRepository.findByYearRange(9999);
        assertEquals(1, resultHigh.size());
    }

    @Test
    void testIsValidForYearWithNullAndExtremeValues() {
        MajorThemeCategory c = majorThemeCategoryRepository.findByName("インフラ高度化").get(0);
        majorThemeCategoryRepository.flush();
        Integer id = c.getId();
        assertFalse(majorThemeCategoryRepository.isValidForYear(null, 2020));
        assertFalse(majorThemeCategoryRepository.isValidForYear(id, null));
        assertFalse(majorThemeCategoryRepository.isValidForYear(id, -9999));
        assertTrue(majorThemeCategoryRepository.isValidForYear(id, 9999));
    }
}
