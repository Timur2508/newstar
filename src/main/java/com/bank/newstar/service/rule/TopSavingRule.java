package com.bank.newstar.service.rule;

import com.bank.newstar.model.Recommendation;
import com.bank.newstar.repository.UserDataRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
public class TopSavingRule implements RecommendationRule {

    private final UserDataRepository repository;
    private static final UUID PRODUCT_ID = UUID.fromString("59efc529-2fff-41af-baff-90ccd7402925");
    private static final String PRODUCT_NAME = "Top Saving";
    private static final String PRODUCT_TEXT = "Откройте свою собственную «Копилку»...";

    public TopSavingRule(UserDataRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<Recommendation> check(UUID userId) {
        boolean hasDebitProduct = repository.hasProductType(userId, "DEBIT");
        double debitDepositsSum = repository.getDepositsSumByProductType(userId, "DEBIT");
        double savingDepositsSum = repository.getDepositsSumByProductType(userId, "SAVING");
        double debitExpensesSum = repository.getExpensesSumByProductType(userId, "DEBIT");

        boolean depositCondition = (debitDepositsSum >= 50000) || (savingDepositsSum >= 50000);
        boolean expenseCondition = debitDepositsSum > debitExpensesSum;

        if (hasDebitProduct && depositCondition && expenseCondition) {
            return Optional.of(new Recommendation(PRODUCT_NAME, PRODUCT_ID, PRODUCT_TEXT));
        }
        return Optional.empty();
    }
}