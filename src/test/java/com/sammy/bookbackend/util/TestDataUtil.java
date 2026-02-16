package com.sammy.bookbackend.util;

import com.sammy.bookbackend.dtos.AuthorDto;
import com.sammy.bookbackend.dtos.BookDto;
import com.sammy.bookbackend.entities.AuthorEntity;
import com.sammy.bookbackend.entities.BookEntity;

public final class TestDataUtil {
    private TestDataUtil() {}

    public static AuthorEntity createTestAuthorA() {
        return AuthorEntity.builder()
                .name("Abigail Rose")
                .age(80)
                .build();
    }
    public static AuthorEntity createTestAuthorB() {
        return AuthorEntity.builder()
                .name("Shanaya Malik")
                .age(32)
                .build();
    }
    public static AuthorEntity createTestAuthorC() {
        return AuthorEntity.builder()
                .name("Ajit Powar")
                .age(48)
                .build();
    }
    public static AuthorEntity createTestAuthorD() {
        return AuthorEntity.builder()
                .name("Gustave Briggs")
                .age(28)
                .build();
    }
    public static AuthorEntity createTestAuthorE() {
        return AuthorEntity.builder()
                .name("Tatsuki Fujimoto")
                .age(35)
                .build();
    }


    public static BookEntity createTestBookA(final AuthorEntity authorEntity) {
        return BookEntity.builder()
                .isbn("978-1-2345-6789-0")
                .title("The Shadow in the Attic")
                .author(authorEntity)
                .build();
    }

    public static BookDto createTestBookDtoA(final AuthorDto author) {
        return BookDto.builder()
                .isbn("978-1-2345-6789-0")
                .title("The Shadow in the Attic")
                .author(author)
                .build();
    }

    public static BookEntity createTestBookB(final AuthorEntity authorEntity) {
        return BookEntity.builder()
                .isbn("978-1-2345-1091-0")
                .title("The Habits of Tomorrow")
                .author(authorEntity)
                .build();
    }
    public static BookEntity createTestBookC(final AuthorEntity authorEntity) {
        return BookEntity.builder()
                .isbn("978-1-2345-0928-0")
                .title("Multiple Reasons To Live")
                .author(authorEntity)
                .build();
    }
    public static BookEntity createTestBookD(final AuthorEntity authorEntity) {
        return BookEntity.builder()
                .isbn("978-1-2345-1083-0")
                .title("Fire Punch")
                .author(authorEntity)
                .build();
    }
    public static BookEntity createTestBookE(final AuthorEntity authorEntity) {
        return BookEntity.builder()
                .isbn("978-1-2345-8012-0")
                .title("Fragrance of a Flower")
                .author(authorEntity)
                .build();
    }
}
