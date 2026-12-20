package ru.nifex.jooqpractice.repository;

import java.util.*;

import ru.nifex.jooqpractice.domain.*;

public interface AuthorRepository {
    public Optional<Author> findById(int id);
    public List<Author> findAll();

    public Author save(Author author);
}
