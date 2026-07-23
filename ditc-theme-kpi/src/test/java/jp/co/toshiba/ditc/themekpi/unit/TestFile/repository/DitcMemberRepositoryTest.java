package jp.co.toshiba.ditc.themekpi.unit.TestFile.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import jp.co.toshiba.ditc.themekpi.entity.DitcMember;
import jp.co.toshiba.ditc.themekpi.repository.DitcMemberRepository;
import jp.co.toshiba.ditc.themekpi.repository.KpiDefinitionRepository;
import jp.co.toshiba.ditc.themekpi.repository.LifeCycleRepository;
import jp.co.toshiba.ditc.themekpi.repository.MajorThemeCategoryRepository;
import jp.co.toshiba.ditc.themekpi.repository.PolicyRepository;
import jp.co.toshiba.ditc.themekpi.repository.SegmentRepository;
import jp.co.toshiba.ditc.themekpi.repository.TechDomainRepository;
import jp.co.toshiba.ditc.themekpi.repository.ThemeDivisionRepository;
import jp.co.toshiba.ditc.themekpi.unit.TestDate.EntityTestDataFactory;

@Transactional
@ActiveProfiles("test")
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
public class DitcMemberRepositoryTest {

	@Autowired
    private TechDomainRepository techDomainRepository;

    @Autowired
    private MajorThemeCategoryRepository majorThemeCategoryRepository;
    @Autowired
    private ThemeDivisionRepository themeDivisionRepository;
    @Autowired
    private SegmentRepository segmentRepository;
    @Autowired
    private PolicyRepository policyRepository;
    @Autowired
    private LifeCycleRepository lifeCycleRepository;
    @Autowired
    private DitcMemberRepository ditcMemberRepository;
    @Autowired
    private KpiDefinitionRepository kpiDefinitionRepository;


    @BeforeEach
	void testRepository() throws Exception {
        EntityTestDataFactory.initAttributeRepositories(
            techDomainRepository,
            majorThemeCategoryRepository,
            themeDivisionRepository,
            ditcMemberRepository,
            segmentRepository,
            policyRepository,
            lifeCycleRepository,
            kpiDefinitionRepository);
    }

    @Test
    void test_findByName() throws IOException {

        List<DitcMember> results = ditcMemberRepository.findByName("田中太郎");

        assertNotNull(results);
        assertEquals(1, results.size());
        assertEquals("田中太郎", results.get(0).getName());
    }

    @Test
    void test_findAllMembers() {
        List<DitcMember> allMembers = ditcMemberRepository.findAllMembers();
        assertNotNull(allMembers);
        assertEquals(3, allMembers.size());
        // 取得の順番は問わないとして、3人の名前が含まれているか確認
        assertTrue(allMembers.stream().anyMatch(m -> "田中太郎".equals(m.getName())));
        assertTrue(allMembers.stream().anyMatch(m -> "佐藤花子".equals(m.getName())));
        assertTrue(allMembers.stream().anyMatch(m -> "山田次郎".equals(m.getName())));
    }

}