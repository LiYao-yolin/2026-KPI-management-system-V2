package jp.co.toshiba.ditc.themekpi.integration.it2.repository;

import jp.co.toshiba.ditc.themekpi.entity.Theme;
import jp.co.toshiba.ditc.themekpi.repository.ThemeRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Optional;

@DataJpaTest
@ActiveProfiles("test-postgres")
@Transactional
public class ThemeRepositoryTest {

    @Autowired
    private TestEntityManager testEntityManager;

    @Autowired
    private ThemeRepository themeRepository;

    @BeforeEach
    void setUp() {
        // テスト前にデータをクリア
        themeRepository.deleteAll();
        testEntityManager.flush();
    }

    @Test
    @Sql(scripts = "/it2/sql/theme-test-data.sql")
    void testFindAll() {
        // When
        List<Theme> themes = themeRepository.findAll();

        // Then
        assertThat(themes).isNotEmpty();
        assertThat(themes.size()).isGreaterThan(0);
    }

    @Test
    void testSaveAndFindById() {
        // Given
        Theme theme = new Theme();
        theme.setName("foo");
        theme.setFiscalYear(2025);

        // When
        Theme savedTheme = themeRepository.save(theme);
        testEntityManager.flush(); // 強制的にDBに反映
        
        Optional<Theme> foundTheme = themeRepository.findById(savedTheme.getId());

        // Then
        assertThat(foundTheme).isPresent();
        assertThat(foundTheme.get().getName()).isEqualTo("foo");
        assertThat(foundTheme.get().getFiscalYear()).isEqualTo(2025);
    }

    @Test
    void testDeleteById() {
        // Given
        Theme theme = new Theme();
        theme.setName("削除テスト");
        theme.setFiscalYear(2025);
        Theme savedTheme = themeRepository.save(theme);
        testEntityManager.flush();

        // When
        themeRepository.deleteById(savedTheme.getId());
        testEntityManager.flush();

        // Then
        Optional<Theme> deletedTheme = themeRepository.findById(savedTheme.getId());
        assertThat(deletedTheme).isEmpty();
    }
}
