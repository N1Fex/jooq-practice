package ru.nifex.jooqpractice.repository.impl;

import java.util.*;

import org.jooq.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.boot.jooq.test.autoconfigure.*;
import org.springframework.context.annotation.*;
import ru.nifex.jooqpractice.config.*;
import ru.nifex.jooqpractice.db.tables.records.*;
import ru.nifex.jooqpractice.domain.*;

import static ru.nifex.jooqpractice.db.Tables.*;

import org.junit.jupiter.api.*;
import static org.assertj.core.api.Assertions.*;

@JooqTest
@Import({
    BookJooqRepository.class,
    TestcontainersConfiguration.class
})
class BookJooqRepositoryTests {

    @Autowired
    BookJooqRepository repository;

    @Autowired
    DSLContext dsl;

    @Test
    public void shouldReturnBookById() {
        Book book = insertBook("Capitan daughter");

        Optional<Book> founded = repository.findById(book.getId());

        assertThat(founded.isPresent()).isTrue();
        assertThat(founded.get().getTitle()).isEqualTo(book.getTitle());
        assertThat(founded.get().getId()).isEqualTo(book.getId());
    }

    @Test
    public void shouldReturnEmptyOptionalIfBookNotFoundById() {
        Book book = insertBook("Capitan daughter");

        Optional<Book> founded = repository.findById(Integer.MAX_VALUE);

        assertThat(founded.isEmpty()).isTrue();
    }

    @Test
    public void shouldReturnAllBooks() {
        Book book1 = insertBook("Capitan daughter");
        Book book2 = insertBook("War and peace");
        Book book3 = insertBook("Sorrow by mind");

        List<Book> books = repository.findAll();

        assertThat(books.size()).isEqualTo(3);
        assertThat(books).containsExactly(book1, book2, book3);
    }

    @Test
    public void shouldReturnEmptyListWhenNoBooksExist() {
        List<Book> books = repository.findAll();

        assertThat(books).isEmpty();
    }

    @Test
    public void shouldReturnBooksByAuthor() {
        Book book1 = insertBook("Capitan daughter");
        Book book2 = insertBook("War and peace");
        Book book3 = insertBook("Sorrow by mind");

        Author author = insertAuthor("Alex", "Pushkin");
        insertBooks(author, List.of(book1, book2, book3));

        List<Book> books = repository.findByAuthor(author);

        assertThat(books.size()).isEqualTo(3);
        assertThat(books).containsExactly(book1, book2, book3);
    }

    @Test
    public void shouldReturnEmptyListWhenAuthorHasNoBooks() {
        Book book1 = insertBook("Capitan daughter");
        Book book2 = insertBook("War and peace");
        Book book3 = insertBook("Sorrow by mind");

        Author author = insertAuthor("Alex", "Pushkin");
        insertBooks(author, List.of(book1, book2, book3));
        Author authorNoBooks = insertAuthor("John", "Cena");

        List<Book> books = repository.findByAuthor(authorNoBooks);

        assertThat(books).isEmpty();
    }

    @Test
    public void shouldSaveBook() {
        Book book = new Book().setId(1).setTitle("Capitan daughter");

        Book savedBook = repository.save(book);

        assertThat(savedBook).isNotNull();
        assertThat(savedBook.getId()).isGreaterThan(0);
        assertThat(savedBook.getTitle()).isEqualTo("Capitan daughter");

    }

    @Test
    public void shouldDeleteBook() {
        Book book = insertBook("Capitan daughter");

        repository.delete(book);

        assertThat(repository.findById(book.getId()).isEmpty()).isTrue();
    }

    @Test
    public void shouldDeleteOnlyOneBook() {
        Book book1 = insertBook("Capitan daughter");
        Book book2 = insertBook("War and peace");
        Book book3 = insertBook("Sorrow by mind");

        List<Book> books = repository.findAll();
        assertThat(books.size()).isEqualTo(3);

        repository.delete(book2);

        books = repository.findAll();
        assertThat(books.size()).isEqualTo(2);
        assertThat(books).containsExactly(book1, book3);
    }

    private Book insertBook(String title) {
        Integer id = dsl.insertInto(BOOK)
            .set(BOOK.TITLE, title)
            .returningResult(BOOK.ID)
            .fetchSingle()
            .value1();
        return new Book(id, title, null);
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

    private void insertAuthors(Book book, List<Author> authors) {
        dsl.batchInsert(
            authors.stream()
                .map(a -> new AuthorBookRecord(a.getId(), book.getId()))
                .toList()
        ).execute();
    }
    private void insertBooks(Author author, List<Book> books) {
        dsl.batchInsert(
            books.stream()
                .map(b -> new AuthorBookRecord(author.getId(), b.getId()))
                .toList()
        ).execute();
    }
}