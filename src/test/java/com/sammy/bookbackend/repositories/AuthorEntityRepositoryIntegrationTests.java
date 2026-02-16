package com.sammy.bookbackend.repositories;

import com.sammy.bookbackend.entities.AuthorEntity;
import com.sammy.bookbackend.util.TestDataUtil;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ExtendWith(SpringExtension.class)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class AuthorEntityRepositoryIntegrationTests {
    private AuthorRepository underTest;

    @Autowired
    public AuthorEntityRepositoryIntegrationTests(AuthorRepository underTest, JdbcTemplate jdbcTemplate) {
        this.underTest = underTest;
    }


    @Test
    public void testThatAuthorCanBeCreatedAndRecalled() {
        AuthorEntity authorEntity = TestDataUtil.createTestAuthorA();
        underTest.save(authorEntity);
        Optional<AuthorEntity> result = underTest.findById(1L);
        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo(authorEntity.getName());
        assertThat(result.get().getAge()).isEqualTo(authorEntity.getAge());
    }

    @Test
    public void testThatMultipleAuthorsCanBeCreatedAndRecalled() {
        AuthorEntity authorEntityA = TestDataUtil.createTestAuthorA();
        AuthorEntity authorEntityB = TestDataUtil.createTestAuthorB();
        AuthorEntity authorEntityC = TestDataUtil.createTestAuthorC();
        AuthorEntity authorEntityD = TestDataUtil.createTestAuthorD();
        AuthorEntity authorEntityE = TestDataUtil.createTestAuthorE();

        underTest.save(authorEntityA);
        underTest.save(authorEntityB);
        underTest.save(authorEntityC);
        underTest.save(authorEntityD);
        underTest.save(authorEntityE);

        Iterable<AuthorEntity> results = underTest.findAll();
        assertThat(results).hasSize(5);
        assertThat(results).extracting(AuthorEntity::getName)
                .containsExactly(
                        authorEntityA.getName(),
                        authorEntityB.getName(),
                        authorEntityC.getName(),
                        authorEntityD.getName(),
                        authorEntityE.getName()
                );

        assertThat(results).extracting(AuthorEntity::getAge)
                .containsExactly(
                        authorEntityA.getAge(),
                        authorEntityB.getAge(),
                        authorEntityC.getAge(),
                        authorEntityD.getAge(),
                        authorEntityE.getAge()
                );

    }

    @Test
    public void testThatAuthorCanBeUpdated() {
        AuthorEntity authorEntityA = TestDataUtil.createTestAuthorA();
        underTest.save(authorEntityA);
        authorEntityA = underTest.findById(1l).get();
        authorEntityA.setName("Nirmala Tai");
        authorEntityA.setAge(66);
        underTest.save(authorEntityA);
        AuthorEntity test = underTest.findById(1L).get();
        assertThat(test).isEqualTo(authorEntityA);
    }

    @Test
    public void testThatAuthorCanBeDeleted() {
        AuthorEntity authorEntity = TestDataUtil.createTestAuthorA();
        underTest.save(authorEntity);
        Optional<AuthorEntity> test = underTest.findById(1L);
        assertThat(test).isPresent();
        underTest.deleteById(1L);
        test = underTest.findById(1L);
        assertThat(test).isEmpty();
    }

    @Test
    public void testThatGetAuthorsWithAgeLessThanWorks() {
        AuthorEntity authorEntityA = TestDataUtil.createTestAuthorA();
        AuthorEntity authorEntityB = TestDataUtil.createTestAuthorB();
        AuthorEntity authorEntityC = TestDataUtil.createTestAuthorC();
        AuthorEntity authorEntityD = TestDataUtil.createTestAuthorD();
        AuthorEntity authorEntityE = TestDataUtil.createTestAuthorE();

        underTest.save(authorEntityA);
        underTest.save(authorEntityB);
        underTest.save(authorEntityC);
        underTest.save(authorEntityD);
        underTest.save(authorEntityE);

        Iterable<AuthorEntity> results = underTest.ageLessThan(35);

        assertThat(results).containsExactly(authorEntityB, authorEntityD);
    }

    @Test
    public void testThatGetAuthorWithAgeGreaterThan() {
        AuthorEntity authorEntityA = TestDataUtil.createTestAuthorA();
        AuthorEntity authorEntityB = TestDataUtil.createTestAuthorB();
        AuthorEntity authorEntityC = TestDataUtil.createTestAuthorC();
        AuthorEntity authorEntityD = TestDataUtil.createTestAuthorD();
        AuthorEntity authorEntityE = TestDataUtil.createTestAuthorE();

        underTest.save(authorEntityA);
        underTest.save(authorEntityB);
        underTest.save(authorEntityC);
        underTest.save(authorEntityD);
        underTest.save(authorEntityE);

        Iterable<AuthorEntity> results = underTest.findAuthorsWithAgeGreaterThan(45);

        assertThat(results).containsExactly(authorEntityA, authorEntityC);
    }
}










