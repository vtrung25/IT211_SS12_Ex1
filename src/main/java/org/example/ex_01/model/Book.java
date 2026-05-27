package org.example.ex_01.model;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Book {

    private Long id;
    private String title;
    private String author;
    private Double price;
}
