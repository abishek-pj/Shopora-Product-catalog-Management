interface ExpenseRepository {

    void add(Expense expense) throws Exception;

    Expense findById(int transactionId) throws Exception;

    Expense[] findAll() throws Exception;

    void remove(int transactionId) throws Exception;

    void replaceAll(Expense[] expenses) throws Exception;

    int getCount() throws Exception;
}