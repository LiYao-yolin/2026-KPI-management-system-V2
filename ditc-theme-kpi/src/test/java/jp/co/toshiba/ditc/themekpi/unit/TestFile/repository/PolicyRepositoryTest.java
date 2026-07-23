package jp.co.toshiba.ditc.themekpi.unit.TestFile.repository;

import jp.co.toshiba.ditc.themekpi.entity.Policy;
import jp.co.toshiba.ditc.themekpi.repository.PolicyRepository;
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
class PolicyRepositoryTest {
    @Autowired
    private PolicyRepository policyRepository;

    @BeforeEach
    void insertTestData() {
        try {
            List<Policy> policies = EntityTestDataFactory.createPolicyTestData();
            for (Policy p : policies) {
                p.setId(null); // IDをnullに設定して新規挿入を強制
                policyRepository.save(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test
    void testFindByName() {
        List<Policy> result = policyRepository.findByName("グリーントランスフォ－メーション");
        assertEquals(1, result.size());
        assertEquals("グリーントランスフォ－メーション", result.get(0).getName());
    }

    @Test
    void testFindByYearRange() {
        List<Policy> result = policyRepository.findByYearRange(2026);
        assertEquals(3, result.size());
        assertTrue(result.stream().anyMatch(d -> "グリーントランスフォ－メーション".equals(d.getName())));
        assertTrue(result.stream().anyMatch(d -> "人への投資の抜本強化".equals(d.getName())));
        assertTrue(result.stream().anyMatch(d -> "Society5.0の実現".equals(d.getName())));
    }

    @Test
    void testIsValidForYear() {
        Policy p = policyRepository.findByName("Society5.0の実現").get(0);
        policyRepository.flush();
        Integer id = p.getId();
        assertFalse(policyRepository.isValidForYear(id, 2025));
        assertTrue(policyRepository.isValidForYear(id, 2026));
        assertTrue(policyRepository.isValidForYear(id, 2027));
        assertTrue(policyRepository.isValidForYear(id, 2028));
        assertFalse(policyRepository.isValidForYear(id, 2029));
    }

    @Test
    void testIsValidForYearWithNullEndYear() {
        Policy p = policyRepository.findByName("人への投資の抜本強化").get(0);
        policyRepository.flush();
        Integer id = p.getId();
        assertFalse(policyRepository.isValidForYear(id, 2020));
        assertTrue(policyRepository.isValidForYear(id, 2021));
        assertTrue(policyRepository.isValidForYear(id, 2030));
    }

    @Test
    void testFindByNameNotFound() {
        List<Policy> result = policyRepository.findByName("存在しない方針");
        assertTrue(result.isEmpty());
    }

    @Test
    void testFindByYearRangeNotFound() {
        List<Policy> result = policyRepository.findByYearRange(2020);
        assertTrue(result.stream().noneMatch(d -> "人への投資の抜本強化".equals(d.getName())));
    }

    @Test
    void testFindByNameWithNullAndInvalidInputs() {
        List<Policy> resultNull = policyRepository.findByName(null);
        assertTrue(resultNull.isEmpty());
        List<Policy> resultEmpty = policyRepository.findByName("");
        assertTrue(resultEmpty.isEmpty());
        List<Policy> resultSql = policyRepository.findByName("' OR '1'='1");
        assertTrue(resultSql.isEmpty());
    }

    @Test
    void testFindByYearRangeWithNullAndExtremeValues() {
        List<Policy> resultNull = policyRepository.findByYearRange(null);
        assertTrue(resultNull.isEmpty());
        List<Policy> resultLow = policyRepository.findByYearRange(-9999);
        assertTrue(resultLow.isEmpty());
        List<Policy> resultHigh = policyRepository.findByYearRange(9999);
        assertEquals(1, resultHigh.size());
    }

    @Test
    void testIsValidForYearWithNullAndExtremeValues() {
        Policy p = policyRepository.findByName("人への投資の抜本強化").get(0);
        policyRepository.flush();
        Integer id = p.getId();
        assertFalse(policyRepository.isValidForYear(null, 2020));
        assertFalse(policyRepository.isValidForYear(id, null));
        assertFalse(policyRepository.isValidForYear(id, -9999));
        assertTrue(policyRepository.isValidForYear(id, 9999));
    }
}
