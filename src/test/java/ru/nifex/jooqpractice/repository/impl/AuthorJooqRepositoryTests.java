package ru.nifex.jooqpractice.repository.impl;

import java.util.*;

import org.jooq.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.boot.jooq.test.autoconfigure.*;
import org.springframework.context.annotation.*;
import ru.nifex.jooqpractice.config.*;
import ru.nifex.jooqpractice.domain.*;
import ru.nifex.jooqpractice.repository.*;

import static ru.nifex.jooqpractice.db.Tables.*;

import org.junit.jupiter.api.*;

import static org.assertj.core.api.Assertions.*;

@JooqTest
@Import({
    AuthorJooqRepository.class,
    TestcontainersConfiguration.class
})
class AuthorJooqRepositoryTests {

    @Autowired
    AuthorRepository authorRepository;

    @Autowired
    DSLContext dsl;

    @Test
    void shouldFindAuthorById() {
        Author author = insertAuthor("John", "Smith");

        Optional<Author> found = authorRepository.findById(author.getId());

        assertThat(found.isPresent()).isTrue();
        assertThat(found.get()).isEqualTo(author);
    }

    @Test
    void shouldReturnEmptyOptionalIfAuthorNotFound() {
        Author author = insertAuthor("John", "Smith");

        Optional<Author> found = authorRepository.findById(Integer.MAX_VALUE);

        assertThat(found.isEmpty()).isTrue();
    }

    @Test
    void shouldFindAllAuthors() {
        Author author1 = insertAuthor("John", "Smith");
        Author author2 = insertAuthor("Stephen", "Hawking");
        Author author3 = insertAuthor("Elize", "Vode");

        List<Author> all = authorRepository.findAll();

        assertThat(all.size()).isEqualTo(3);
        assertThat(all).containsExactly(author1, author2, author3);
    }

    @Test
    void shouldReturnEmptyListWhenNoAuthorsExist() {
        List<Author> all = authorRepository.findAll();

        assertThat(all).isEmpty();
    }

    @Test
    void shouldSaveAuthor() {
        Author author = new Author().setId(1).setFirstName("Danil").setLastName("Poles");

        Author savedAuthor = authorRepository.save(author);

        assertThat(savedAuthor).isNotNull();
        assertThat(savedAuthor.getId()).isGreaterThan(0);
        assertThat(savedAuthor.getFirstName()).isEqualTo(author.getFirstName());
        assertThat(savedAuthor.getLastName()).isEqualTo(author.getLastName());
    }

    private Author insertAuthor(
        String firstName,
        String lastName
    ) {
        Integer id = dsl.insertInto(AUTHOR)
            .set(AUTHOR.FIRST_NAME, firstName)
            .set(AUTHOR.LAST_NAME, lastName)
            .returningResult(AUTHOR.ID)
            .fetchSingle()
            .value1();

        return new Author(id, firstName, lastName);
    }

}