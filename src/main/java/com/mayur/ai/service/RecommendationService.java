package com.mayur.ai.service;

import com.mayur.exception.UserException;
import com.mayur.payload.response.PersonalizedRecommendationsResponse;

public interface RecommendationService {

    PersonalizedRecommendationsResponse getPersonalizedRecommendations(Integer limit, Long nonce) throws UserException;
}
