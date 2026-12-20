package ru.nifex.jooqpractice.repository.impl;

import java.util.*;

import lombok.*;
import org.jooq.*;
import org.springframework.stereotype.*;
import ru.nifex.jooqpractice.domain.*;
import ru.nifex.jooqpractice.repository.*;

import static ru.nifex.jooqpractice.db.Tables.*;

@Repository
@RequiredArgsConstructor
public class BookJooqRepository implements BookRepository {

    private final DSLContext dsl;

    @Override
    public Optional<Book> findById(Integer id) {
        return dsl.select(BOOK.ID, BOOK.TITLE)
            .from(BOOK)
            .where(BOOK.ID.eq(id))
            .fetchOptionalInto(Book.class);
    }

    @Override
    public List<Book> findAll() {
        return dsl.selectFrom(BOOK)
            .orderBy(BOOK.ID)
            .fetchInto(Book.class);
    }

    @Override
    public List<Book> findByAuthor(Author author) {
        return dsl.select(BOOK.ID, BOOK.TITLE)
            .from(AUTHOR_BOOK)
            .join(BOOK).on(BOOK.ID.eq(AUTHOR_BOOK.BOOK_ID))
            .where(AUTHOR_BOOK.AUTHOR_ID.eq(author.getId()))
            .fetchInto(Book.class);
    }

    @Override
    public Book save(Book book) {
        return dsl.insertInto(BOOK)
            .set(BOOK.TITLE, book.getTitle())
            .returning()
            .fetchOneInto(Book.class);
    }

    @Override
    public void delete(Book book) {
        dsl.deleteFrom(BOOK)
            .where(BOOK.ID.eq(book.getId()))
            .execute();
    }

}
