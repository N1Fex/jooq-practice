package ru.nifex.jooqpractice.domain;

import lombok.*;
import lombok.experimental.*;

@Data
@Accessors(chain = true)
@AllArgsConstructor
@NoArgsConstructor
public class Author {
    private Integer id;
    private String firstName;
    private String lastName;
}
