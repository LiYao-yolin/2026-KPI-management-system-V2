// package jp.co.toshiba.ditc.themekpi.repository;

// import jp.co.toshiba.ditc.themekpi.entity.DitcMember;
// import org.junit.jupiter.api.Test;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

// import java.util.List;

// import static org.junit.jupiter.api.Assertions.assertEquals;
// import static org.junit.jupiter.api.Assertions.assertTrue;
// import static org.junit.jupiter.api.Assertions.assertEquals;

// @DataJpaTest
// class DitcMemberRepositoryTest {

//     @Autowired
//     private DitcMemberRepository ditcMemberRepository;

//     @Test
//     void testFindByName() {
//         // テストデータ作成
//         DitcMember member1 = new DitcMember();
//         member1.setName("山田太郎");
//         ditcMemberRepository.save(member1);

//         DitcMember member2 = new DitcMember();
//         member2.setName("山田太郎");
//         ditcMemberRepository.save(member2);

//         DitcMember member3 = new DitcMember();
//         member3.setName("佐藤花子");
//         ditcMemberRepository.save(member3);

//         // 検索テスト
//         List<DitcMember> result = ditcMemberRepository.findByName("山田太郎");
//         assertEquals(2, result.size());
//         assertTrue(result.stream().allMatch(m -> "山田太郎".equals(m.getName())));
//     }
// }