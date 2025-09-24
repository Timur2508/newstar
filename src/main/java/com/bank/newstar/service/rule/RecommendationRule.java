package com.bank.newstar.service.rule;

import com.bank.newstar.model.Recommendation;

import java.util.Optional;
import java.util.UUID;

public interface RecommendationRule {
    Optional<Recommendation> check(UUID userId);
}