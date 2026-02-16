package com.sammy.bookbackend.repositories;

import com.sammy.bookbackend.entities.AuthorEntity;
import com.sammy.bookbackend.entities.BookEntity;
import com.sammy.bookbackend.util.TestDataUtil;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.Optional;
import static org.assertj.core.api.Assertions.assertThat;


@SpringBootTest
@ExtendWith(SpringExtension.class)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class BookEntityRepositoryIntegrationTests {
    private final BookRepository underTest;
    private final AuthorRepository authorRepository;

    @Autowired
    public BookEntityRepositoryIntegrationTests(BookRepository underTest, AuthorRepository authorRepository) {
        this.underTest = underTest;
        this.authorRepository = authorRepository;
    }


    @Test
    public void testThatBookCanBeCreatedAndRecalled() {
        AuthorEntity authorEntity = TestDataUtil.createTestAuthorA() ;
        authorEntity = authorRepository.save(authorEntity);
        BookEntity bookEntity = TestDataUtil.createTestBookA(authorEntity);

        underTest.save(bookEntity);
        BookEntity result = underTest.findById(bookEntity.getIsbn()).get();

        assertThat(result.getIsbn()).isEqualTo(bookEntity.getIsbn());
        assertThat(result.getTitle()).isEqualTo(bookEntity.getTitle());
        assertThat(result.getAuthor().getName()).isEqualTo(bookEntity.getAuthor().getName());
        assertThat(result.getAuthor().getAge()).isEqualTo(bookEntity.getAuthor().getAge());
    }

    @Test
    public void testThatMultipleBooksCanBeCreatedAndRecalled() {
        AuthorEntity authorEntityA = TestDataUtil.createTestAuthorA();
        AuthorEntity authorEntityB = TestDataUtil.createTestAuthorB();

        authorEntityA = authorRepository.save(authorEntityA);
        authorEntityB = authorRepository.save(authorEntityB);

        BookEntity bookEntityA = TestDataUtil.createTestBookA(authorEntityA);
        BookEntity bookEntityB = TestDataUtil.createTestBookB(authorEntityB);
        BookEntity bookEntityC = TestDataUtil.createTestBookC(authorEntityB);
        BookEntity bookEntityD = TestDataUtil.createTestBookD(authorEntityA);
        BookEntity bookEntityE = TestDataUtil.createTestBookE(authorEntityA);

        underTest.save(bookEntityA);
        underTest.save(bookEntityB);
        underTest.save(bookEntityC);
        underTest.save(bookEntityD);
        underTest.save(bookEntityE);


        Iterable<BookEntity> result = underTest.findAll();
        assertThat(result)
                .hasSize(5)
                .containsExactly(bookEntityA, bookEntityB, bookEntityC, bookEntityD, bookEntityE);
    }

    @Test
    public void testThatBookCanBeUpdated() {
        AuthorEntity authorEntityA = TestDataUtil.createTestAuthorA() ;
        authorEntityA = authorRepository.save(authorEntityA);
        AuthorEntity authorEntityB = TestDataUtil.createTestAuthorB() ;
        authorEntityB = authorRepository.save(authorEntityB);

        BookEntity bookEntityA = TestDataUtil.createTestBookA(authorEntityA);
        BookEntity bookEntityB = TestDataUtil.createTestBookB(authorEntityB);

        underTest.save(bookEntityA);
        underTest.save(bookEntityB);

        BookEntity testA = underTest.findById(bookEntityA.getIsbn()).get();
        BookEntity testB = underTest.findById(bookEntityB.getIsbn()).get();

        testA.setAuthor(authorEntityB);
        testA.setTitle("The Beginning After the End");

        testB.setAuthor(authorEntityA);
        testB.setTitle("Maybe I'll Meet You Again");

        underTest.save(testA);
        underTest.save(testB);

        bookEntityA = underTest.findById(testA.getIsbn()).get();
        bookEntityB = underTest.findById(testB.getIsbn()).get();

        assertThat(bookEntityA).isEqualTo(testA);
        assertThat(bookEntityB).isEqualTo(testB);
    }

    @Test
    public void testThatBookCanBeDeleted() {
        AuthorEntity authorEntity = TestDataUtil.createTestAuthorA() ;
        authorEntity = authorRepository.save(authorEntity);

        BookEntity bookEntity = TestDataUtil.createTestBookA(authorEntity);
        underTest.save(bookEntity);

        Optional<BookEntity> result = underTest.findById(bookEntity.getIsbn());
        assertThat(result).isPresent();

        underTest.deleteById(result.get().getIsbn());
        result = underTest.findById(bookEntity.getIsbn());
        assertThat(result).isEmpty();
    }
}
