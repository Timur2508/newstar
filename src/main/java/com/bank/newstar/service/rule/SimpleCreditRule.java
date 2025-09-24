package com.bank.newstar.service.rule;

import com.bank.newstar.model.Recommendation;
import com.bank.newstar.repository.UserDataRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
public class SimpleCreditRule implements RecommendationRule {

    private final UserDataRepository repository;
    private static final UUID PRODUCT_ID = UUID.fromString("ab138afb-f3ba-4a93-b74f-0fcee86d447f");
    private static final String PRODUCT_NAME = "Простой кредит";
    private static final String PRODUCT_TEXT = "Откройте мир выгодных кредитов...";

    public SimpleCreditRule(UserDataRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<Recommendation> check(UUID userId) {
        boolean hasCreditProduct = repository.hasProductType(userId, "CREDIT");
        double debitDepositsSum = repository.getDepositsSumByProductType(userId, "DEBIT");
        double debitExpensesSum = repository.getExpensesSumByProductType(userId, "DEBIT");
        double debitTotalExpenses = repository.getTotalExpensesSumByProductType(userId, "DEBIT");

        boolean expenseCondition = debitDepositsSum > debitExpensesSum;
        boolean totalExpenseCondition = debitTotalExpenses > 100000;

        if (!hasCreditProduct && expenseCondition && totalExpenseCondition) {
            return Optional.of(new Recommendation(PRODUCT_NAME, PRODUCT_ID, PRODUCT_TEXT));
        }
        return Optional.empty();
    }
}