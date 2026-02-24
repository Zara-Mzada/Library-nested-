package com.book.service;

import com.book.dao.repository.AuthorRepository;
import com.book.dao.repository.ReviewRepository;
import com.book.dto.AuthorResponseDto;
import com.book.mapper.AuthorMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthorService {
    private final AuthorRepository authorRepository;
    private final ReviewRepository reviewRepository;
    private final AuthorMapper authorMapper;

    public List<AuthorResponseDto> getAuthor(){
        return authorMapper.entityListToDtoList(authorRepository.findAll());
    }
}
