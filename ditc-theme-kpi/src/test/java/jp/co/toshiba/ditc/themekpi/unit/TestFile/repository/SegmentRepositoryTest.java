package jp.co.toshiba.ditc.themekpi.unit.TestFile.repository;

import jp.co.toshiba.ditc.themekpi.entity.Segment;
import jp.co.toshiba.ditc.themekpi.repository.SegmentRepository;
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
class SegmentRepositoryTest {
    @Autowired
    private SegmentRepository segmentRepository;

    @BeforeEach
    void insertTestData() {
        try {
            List<Segment> segments = EntityTestDataFactory.createSegmentTestData();
            for (Segment s : segments) {
                s.setId(null); // IDをnullに設定して新規挿入を強制
                segmentRepository.save(s);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test
    void testFindByName() {
        List<Segment> result = segmentRepository.findByName("ビル・施設");
        assertEquals(1, result.size());
        assertEquals("ビル・施設", result.get(0).getName());
    }

    @Test
    void testFindByYearRange() {
        List<Segment> result = segmentRepository.findByYearRange(2026);
        assertEquals(3, result.size());
        assertTrue(result.stream().anyMatch(d -> "ビル・施設".equals(d.getName())));
        assertTrue(result.stream().anyMatch(d -> "デジタルソリューション".equals(d.getName())));
        assertTrue(result.stream().anyMatch(d -> "リテール・印刷".equals(d.getName())));
    }

    @Test
    void testIsValidForYear() {
        Segment seg = segmentRepository.findByName("リテール・印刷").get(0);
        segmentRepository.flush();
        Integer id = seg.getId();
        assertFalse(segmentRepository.isValidForYear(id, 2025));
        assertTrue(segmentRepository.isValidForYear(id, 2026));
        assertTrue(segmentRepository.isValidForYear(id, 2027));
        assertTrue(segmentRepository.isValidForYear(id, 2028));
        assertFalse(segmentRepository.isValidForYear(id, 2029));
    }

    @Test
    void testIsValidForYearWithNullEndYear() {
        Segment seg = segmentRepository.findByName("デジタルソリューション").get(0);
        segmentRepository.flush();
        Integer id = seg.getId();
        assertFalse(segmentRepository.isValidForYear(id, 2020));
        assertTrue(segmentRepository.isValidForYear(id, 2021));
        assertTrue(segmentRepository.isValidForYear(id, 2030));
    }

    @Test
    void testFindByNameNotFound() {
        List<Segment> result = segmentRepository.findByName("存在しないセグメント");
        assertTrue(result.isEmpty());
    }

    @Test
    void testFindByYearRangeNotFound() {
        List<Segment> result = segmentRepository.findByYearRange(2020);
        assertTrue(result.stream().noneMatch(d -> "ビル・施設".equals(d.getName())));
    }

    @Test
    void testFindByNameWithNullAndInvalidInputs() {
        List<Segment> resultNull = segmentRepository.findByName(null);
        assertTrue(resultNull.isEmpty());
        List<Segment> resultEmpty = segmentRepository.findByName("");
        assertTrue(resultEmpty.isEmpty());
        List<Segment> resultSql = segmentRepository.findByName("' OR '1'='1");
        assertTrue(resultSql.isEmpty());
    }

    @Test
    void testFindByYearRangeWithNullAndExtremeValues() {
        List<Segment> resultNull = segmentRepository.findByYearRange(null);
        assertTrue(resultNull.isEmpty());
        List<Segment> resultLow = segmentRepository.findByYearRange(-9999);
        assertTrue(resultLow.isEmpty());
        List<Segment> resultHigh = segmentRepository.findByYearRange(9999);
        assertEquals(1, resultHigh.size());
    }

    @Test
    void testIsValidForYearWithNullAndExtremeValues() {
        Segment seg = segmentRepository.findByName("デジタルソリューション").get(0);
        segmentRepository.flush();
        Integer id = seg.getId();
        assertFalse(segmentRepository.isValidForYear(null, 2020));
        assertFalse(segmentRepository.isValidForYear(id, null));
        assertFalse(segmentRepository.isValidForYear(id, -9999));
        assertTrue(segmentRepository.isValidForYear(id, 9999));
    }
}
