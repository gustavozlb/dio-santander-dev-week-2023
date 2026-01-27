package me.dio.service.impl;

import me.dio.domain.model.Review;
import me.dio.domain.repository.ReviewRepository;
import me.dio.service.ReviewService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;

    public ReviewServiceImpl(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    @Override
    public List<Review> findAll() {
        return reviewRepository.findAll();
    }

    @Override
    public Review findById(Long id) {
        return reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review não encontrada"));
    }

    @Override
    public Review create(Review reviewToCreate) {
        return reviewRepository.save(reviewToCreate);
    }

    @Override
    public void delete(Long id) {
        if (!reviewRepository.existsById(id)) {
            throw new RuntimeException("Review não encontrada para exclusão");
        }
        reviewRepository.deleteById(id);
    }
}
