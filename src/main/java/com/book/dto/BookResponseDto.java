package com.book.dto;

import com.book.dao.entity.Category;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BookResponseDto {
    private String category;
    private String title;
    private Integer stock;
    private Double price;
    private LocalDate releasedDate;
    private List<ReviewDto> reviews;
}
