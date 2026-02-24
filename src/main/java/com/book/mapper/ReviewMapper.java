package com.book.mapper;

import com.book.dao.entity.Review;
import com.book.dto.ReviewDto;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
public class ReviewMapper {
    ReviewDto entityToDto(Review review){
        return ReviewDto.builder()
                .comment(review.getComment())
                .rating(review.getRating())
                .build();
    }

    List<ReviewDto> entityListToDtoList(List<Review> reviewList){
        List<ReviewDto> reviewDtoList = new ArrayList<>();

        for(var r : reviewList){
            reviewDtoList.add(entityToDto(r));
        }

        return reviewDtoList;
    }
}
