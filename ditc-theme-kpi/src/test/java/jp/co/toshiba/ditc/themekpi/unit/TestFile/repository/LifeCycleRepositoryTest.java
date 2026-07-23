package jp.co.toshiba.ditc.themekpi.unit.TestFile.repository;

import jp.co.toshiba.ditc.themekpi.entity.LifeCycle;
import jp.co.toshiba.ditc.themekpi.repository.LifeCycleRepository;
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
class LifeCycleRepositoryTest {
    @Autowired
    private LifeCycleRepository lifeCycleRepository;

    @BeforeEach
    void insertTestData() {
        try {
            List<LifeCycle> lifeCycles = EntityTestDataFactory.createLifeCycleTestData();
            for (LifeCycle l : lifeCycles) {
                l.setId(null); // IDをnullに設定して新規挿入を強制
                lifeCycleRepository.save(l);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test
    void testFindByName() {
        List<LifeCycle> result = lifeCycleRepository.findByName("研究");
        assertEquals(1, result.size());
        assertEquals("研究", result.get(0).getName());
    }

    @Test
    void testFindByYearRange() {
        List<LifeCycle> result = lifeCycleRepository.findByYearRange(2026);
        assertEquals(3, result.size());
        assertTrue(result.stream().anyMatch(d -> "研究".equals(d.getName())));
        assertTrue(result.stream().anyMatch(d -> "開発".equals(d.getName())));
        assertTrue(result.stream().anyMatch(d -> "運用".equals(d.getName())));
    }

    @Test
    void testIsValidForYear() {
        LifeCycle l = lifeCycleRepository.findByName("運用").get(0);
        lifeCycleRepository.flush();
        Integer id = l.getId();
        assertFalse(lifeCycleRepository.isValidForYear(id, 2025));
        assertTrue(lifeCycleRepository.isValidForYear(id, 2026));
        assertTrue(lifeCycleRepository.isValidForYear(id, 2027));
        assertTrue(lifeCycleRepository.isValidForYear(id, 2028));
        assertFalse(lifeCycleRepository.isValidForYear(id, 2029));
    }

    @Test
    void testIsValidForYearWithNullEndYear() {
        LifeCycle l = lifeCycleRepository.findByName("開発").get(0);
        lifeCycleRepository.flush();
        Integer id = l.getId();
        assertFalse(lifeCycleRepository.isValidForYear(id, 2020));
        assertTrue(lifeCycleRepository.isValidForYear(id, 2021));
        assertTrue(lifeCycleRepository.isValidForYear(id, 2030));
    }

    @Test
    void testFindByNameNotFound() {
        List<LifeCycle> result = lifeCycleRepository.findByName("存在しないライフ");
        assertTrue(result.isEmpty());
    }

    @Test
    void testFindByYearRangeNotFound() {
        List<LifeCycle> result = lifeCycleRepository.findByYearRange(2020);
        assertTrue(result.stream().noneMatch(d -> "研究".equals(d.getName())));
    }

    @Test
    void testFindByNameWithNullAndInvalidInputs() {
        List<LifeCycle> resultNull = lifeCycleRepository.findByName(null);
        assertTrue(resultNull.isEmpty());
        List<LifeCycle> resultEmpty = lifeCycleRepository.findByName("");
        assertTrue(resultEmpty.isEmpty());
        List<LifeCycle> resultSql = lifeCycleRepository.findByName("' OR '1'='1");
        assertTrue(resultSql.isEmpty());
    }

    @Test
    void testFindByYearRangeWithNullAndExtremeValues() {
        List<LifeCycle> resultNull = lifeCycleRepository.findByYearRange(null);
        assertTrue(resultNull.isEmpty());
        List<LifeCycle> resultLow = lifeCycleRepository.findByYearRange(-9999);
        assertTrue(resultLow.isEmpty());
        List<LifeCycle> resultHigh = lifeCycleRepository.findByYearRange(9999);
        assertEquals(1, resultHigh.size());
    }

    @Test
    void testIsValidForYearWithNullAndExtremeValues() {
        LifeCycle l = lifeCycleRepository.findByName("開発").get(0);
        lifeCycleRepository.flush();
        Integer id = l.getId();
        assertFalse(lifeCycleRepository.isValidForYear(null, 2020));
        assertFalse(lifeCycleRepository.isValidForYear(id, null));
        assertFalse(lifeCycleRepository.isValidForYear(id, -9999));
        assertTrue(lifeCycleRepository.isValidForYear(id, 9999));
    }
}
