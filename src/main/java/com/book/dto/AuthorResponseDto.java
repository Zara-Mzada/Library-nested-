package com.book.dto;

import com.book.dao.entity.Review;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AuthorResponseDto {
    private String firstName;
    private String lastName;
    private Integer age;
    private List<ReviewDto> reviews;
    private List<BookResponseDto> books;
}
