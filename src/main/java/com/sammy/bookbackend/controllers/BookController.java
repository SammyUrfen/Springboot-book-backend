package com.sammy.bookbackend.controllers;

import com.sammy.bookbackend.dtos.BookDto;
import com.sammy.bookbackend.entities.BookEntity;
import com.sammy.bookbackend.mappers.Mapper;
import com.sammy.bookbackend.services.AuthorService;
import com.sammy.bookbackend.services.BookService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/books")
public class BookController {
    private Mapper<BookEntity, BookDto> bookMapper;
    private BookService bookService;
    private AuthorService authorService;

    public BookController(Mapper bookMapper, BookService bookService, AuthorService authorService) {
        this.bookMapper = bookMapper;
        this.bookService = bookService;
        this.authorService = authorService;
    }

    @PutMapping("/{isbn}")
    public ResponseEntity<BookDto> createUpdateBook(@PathVariable("isbn") String isbn, @RequestBody BookDto bookDto) {
        BookEntity book = bookMapper.mapFrom(bookDto);
        if (book.getAuthor() != null && book.getAuthor().getId() != null) {
            if (!authorService.isExists(book.getAuthor().getId())) {
                return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
            }
        }
        boolean bookExists = bookService.isExists(isbn);
        book = bookService.createUpdateBook(isbn, book);
        BookDto savedBook = bookMapper.mapTo(book);
        if(!bookExists) {
            return new ResponseEntity<>(savedBook, HttpStatus.CREATED);
        }
        return new ResponseEntity<>(savedBook, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<Page<BookDto>> listBooks(Pageable pageable) {
        Page<BookEntity> books = bookService.findAll(pageable);
        return new ResponseEntity<>(books.map(bookMapper::mapTo), HttpStatus.OK);
    }

    @GetMapping("/{isbn}")
    public ResponseEntity<BookDto> getById(@PathVariable("isbn") String isbn) {
        Optional<BookEntity> book = bookService.findById(isbn);
        return book.map(bookEntity ->{
            BookDto dto = bookMapper.mapTo(bookEntity);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PatchMapping("/{isbn}")
    public ResponseEntity<BookDto> partialUpdate(@PathVariable("isbn") String isbn, @RequestBody BookDto bookDto) {
        BookEntity book = bookMapper.mapFrom(bookDto);
        boolean bookExists = bookService.isExists(isbn);
        if (!bookExists) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        book = bookService.partialUpdateBook(isbn, book);
        return new ResponseEntity<>(bookMapper.mapTo(book), HttpStatus.OK);
    }

    @DeleteMapping("/{isbn}")
    public ResponseEntity<Void> deleteBook(@PathVariable("isbn") String isbn) {
        if (!bookService.isExists(isbn)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        bookService.delete(isbn);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
