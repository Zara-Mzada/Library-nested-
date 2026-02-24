package com.book.mapper;

import com.book.dao.entity.Author;
import com.book.dto.AuthorResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class AuthorMapper {
    private final ReviewMapper reviewMapper;
    private final BookMapper bookMapper;

    public AuthorResponseDto entityToDto(Author author){
        return AuthorResponseDto.builder()
                .firstName(author.getFirstName())
                .lastName(author.getLastName())
                .age(author.getAge())
                .reviews(reviewMapper.entityListToDtoList(author.getReviewList()))
                .books(bookMapper.entityListToDtoList(author.getBookList()))
                .build();
    }

    public List<AuthorResponseDto> entityListToDtoList(List<Author> authors){
        List<AuthorResponseDto> authorList = new ArrayList<>();

        for(var a : authors){
            authorList.add(entityToDto(a));
        }

        return authorList;
    }
}
