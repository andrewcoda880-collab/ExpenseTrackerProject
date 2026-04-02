public class Expense {
    private String expenseName;
    private double expenseAmount;
    private String expenseCategory;

    Expense(String name, double amount, String category) {
        expenseName = name;
        expenseAmount = amount;
        expenseCategory = category;
    }

    String getExpenseName() {
        return this.expenseName;
    }

    double getExpenseAmount() {
        return this.expenseAmount;
    }

    String getExpenseCategory() {
        return this.expenseCategory;
    }


    void setExpenseName(String name) {
        this.expenseName = name;
    }

    void setExpenseAmount(double amount) {
        this.expenseAmount = amount;
    }

    void setExpenseCategory(String category) {
        this.expenseCategory = category;
    }

    @Override
    public String toString() {
        return expenseName + " | $" + expenseAmount + " | " + expenseCategory;
    }

}
