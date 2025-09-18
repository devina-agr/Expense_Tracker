package org.spring.finance_traker.Services;

import org.spring.finance_traker.DTO.ExpenseRequest;
import org.spring.finance_traker.Model.Category;
import org.spring.finance_traker.Model.Expense;
import org.spring.finance_traker.Model.User;
import org.spring.finance_traker.Repository.CategoryRepo;
import org.spring.finance_traker.Repository.ExpenseRepo;
import org.spring.finance_traker.Repository.UserRepo;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ExpensesServices {
    private final ExpenseRepo expenseRepo;
    private final CategoryRepo categoryRepo;
    private final UserRepo userRepo;

    public ExpensesServices(ExpenseRepo expenseRepo, CategoryRepo categoryRepo, UserRepo userRepo) {
        this.expenseRepo = expenseRepo;
        this.categoryRepo = categoryRepo;
        this.userRepo = userRepo;
    }

    public Expense addExpense(String id, ExpenseRequest expenseRequest) {
        User user=userRepo.findById(id).orElse(null);

        Category category=categoryRepo.findByName(expenseRequest.getCategoryName());

        Expense expense=new Expense();
        expense.setTitle(expenseRequest.getTitle());
        expense.setAmt(expenseRequest.getAmt());
        String categoryName=expenseRequest.getCategoryName();
        Category category1 =categoryRepo.findByName(categoryName);
        expense.setCategoryId(category1.getId());
        expense.setUserId(user.getId());
        expense.setDate(LocalDateTime.now());
        return expenseRepo.save(expense);
    }

    public Expense getExpense(String id) {
        return expenseRepo.findById(id).orElse(null);
    }

    public Expense updateExpense(Expense expense) {
        return expenseRepo.save(expense);
    }

    public List<Expense> getAllExpense(User user) {
        return expenseRepo.findAllByUserId(user.getId());
    }

    public void deleteAllExpense(User user) {
        expenseRepo.deleteAllByUserId(user.getId());
    }

    public void deleteExpense(String id) {
        expenseRepo.deleteById(id);
    }

}
