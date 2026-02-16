package com.sammy.bookbackend.services;

import com.sammy.bookbackend.entities.BookEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface BookService {
    public BookEntity createUpdateBook(String isbn, BookEntity book);

    List<BookEntity> findAll();

    Page<BookEntity> findAll(Pageable pageable);

    Optional<BookEntity> findById(String isbn);

    boolean isExists(String isbn);

    BookEntity partialUpdateBook(String isbn, BookEntity book);

    void delete(String isbn);
}
