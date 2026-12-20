package ru.nifex.jooqpractice.repository.impl;

import java.util.*;

import lombok.*;
import org.jooq.*;
import org.springframework.stereotype.*;
import ru.nifex.jooqpractice.domain.*;
import ru.nifex.jooqpractice.repository.*;

import static ru.nifex.jooqpractice.db.tables.Author.*;

@RequiredArgsConstructor
@Repository
public class AuthorJooqRepository implements AuthorRepository {

    private final DSLContext dsl;

    @Override
    public Optional<Author> findById(int id) {
        return dsl.selectFrom(AUTHOR)
            .where(AUTHOR.ID.eq(id))
            .fetchOptionalInto(Author.class);
    }

    @Override
    public List<Author> findAll() {
        return dsl.selectFrom(AUTHOR)
            .orderBy(AUTHOR.ID)
            .fetchInto(Author.class);
    }
    @Override
    public Author save(Author author) {
        return dsl.insertInto(AUTHOR)
            .set(AUTHOR.ID, author.getId())
            .set(AUTHOR.FIRST_NAME, author.getFirstName())
            .set(AUTHOR.LAST_NAME, author.getLastName())
            .returning()
            .fetchOneInto(Author.class);
    }
}
