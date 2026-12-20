package ru.nifex.jooqpractice.repository;

import java.util.*;

import ru.nifex.jooqpractice.domain.*;

public interface BookRepository {

    Optional<Book> findById(Integer id);
    List<Book> findAll();
    List<Book> findByAuthor(Author author);

    Book save(Book book);

    void delete(Book book);
}
