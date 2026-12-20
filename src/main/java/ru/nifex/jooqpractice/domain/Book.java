package ru.nifex.jooqpractice.domain;

import java.util.*;

import lombok.*;
import lombok.experimental.*;

@Data
@Accessors(chain = true)
@AllArgsConstructor
@NoArgsConstructor
public class Book {
    Integer id;
    String title;

    List<Author> authors;
}
