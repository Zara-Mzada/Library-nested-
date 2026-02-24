package com.book.mapper;

import com.book.dao.entity.Book;
import com.book.dao.entity.Category;
import com.book.dto.BookResponseDto;
import com.book.dto.CategoryResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class BookMapper {
    private final ReviewMapper reviewMapper;

    public BookResponseDto entityToDto(Book book){
        return BookResponseDto.builder()
                .category(book.getCategory().getCatName())
                .title(book.getTitle())
                .stock(book.getStock())
                .price(book.getPrice())
                .releasedDate(book.getReleasedDate())
                .reviews(reviewMapper.entityListToDtoList(book.getReviewList()))
                .build();
    }

    public List<BookResponseDto> entityListToDtoList(List<Book> books){
        List<BookResponseDto> bookResponseDtoList = new ArrayList<>();

        for(var b : books){
            bookResponseDtoList.add(entityToDto(b));
        }
        return bookResponseDtoList;
    }

    public CategoryResponseDto entityToDto(Category category){
        return CategoryResponseDto.builder()
                .catName(category.getCatName())
                .build();
    }
}
