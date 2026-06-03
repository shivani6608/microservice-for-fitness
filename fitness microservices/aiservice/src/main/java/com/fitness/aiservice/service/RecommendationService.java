package com.fitness.aiservice.service;

import com.fitness.aiservice.model.Recommendation;
import com.fitness.aiservice.repository.RecommendationRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;
import reactor.retry.RetryExhaustedException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecommendationService {
    private final RecommendationRepository recommendationRepository;

    public List <Recommendation> getUserRecommendatiom(String userId) {
        return recommendationRepository.findByUserId(userId);
    }

    public  Recommendation getActivityRecommendatiom(String activityId) {
        return recommendationRepository.findByActivityId(activityId)
                .orElseThrow(()->new RuntimeException("No Recommendatiom found for this activity :"+activityId));
    }
}
