package com.bank.newstar.service.rule;

import com.bank.newstar.model.Recommendation;
import com.bank.newstar.repository.UserDataRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
public class Invest500Rule implements RecommendationRule {

    private final UserDataRepository repository;
    private static final UUID PRODUCT_ID = UUID.fromString("147f6a0f-3b91-413b-ab99-87f081d60d5a");
    private static final String PRODUCT_NAME = "Invest 500";
    private static final String PRODUCT_TEXT = "Откройте свой путь к успеху...";

    public Invest500Rule(UserDataRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<Recommendation> check(UUID userId) {
        boolean hasDebitProduct = repository.hasProductType(userId, "DEBIT");
        boolean hasInvestProduct = repository.hasProductType(userId, "INVEST");
        double savingDepositsSum = repository.getDepositsSumByProductType(userId, "SAVING");

        if (hasDebitProduct && !hasInvestProduct && savingDepositsSum > 1000) {
            return Optional.of(new Recommendation(PRODUCT_NAME, PRODUCT_ID, PRODUCT_TEXT));
        }
        return Optional.empty();
    }
}