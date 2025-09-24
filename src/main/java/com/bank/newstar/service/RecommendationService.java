package com.bank.newstar.service;

import com.bank.newstar.model.Recommendation;
import com.bank.newstar.service.rule.RecommendationRule;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class RecommendationService {

    private final List<RecommendationRule> rules;

    public RecommendationService(List<RecommendationRule> rules) {
        this.rules = rules;
    }

    public List<Recommendation> getRecommendations(UUID userId) {
        return rules.stream()
                .map(rule -> rule.check(userId))
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.toList());
    }
}