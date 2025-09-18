package org.spring.finance_traker.Repository;

import org.spring.finance_traker.Model.Expense;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExpenseRepo extends MongoRepository<Expense, String> {

    void getExpensesByUserId(String id);

    List<Expense> findAllByUserId(String id);

    void deleteAllByUserId(String userId);
}
