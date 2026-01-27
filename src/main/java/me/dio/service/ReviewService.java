package me.dio.service;

import me.dio.domain.model.Review;
import java.util.List;

public interface ReviewService {

    List<Review> findAll();

    Review findById(Long id);

    Review create(Review reviewToCreate);

    void delete(Long id);
}
