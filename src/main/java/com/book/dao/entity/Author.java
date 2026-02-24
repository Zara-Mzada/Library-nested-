package com.book.dao.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "author")
@Entity
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String firstName;
    private String lastName;
    private Integer age;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "author")
    private List<Review> reviewList;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "author")
    private List<Book> bookList;
}
