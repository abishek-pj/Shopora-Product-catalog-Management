import java.io.*;

class FileExpenseRepository implements ExpenseRepository {

    private String file = "expenses.dat";

    private Expense[] expenses = new Expense[100];

    private int size = 0;

    // Constructor - Load saved expenses

    FileExpenseRepository() throws Exception {
        load();
    }

    // DESERIALIZATION

    private void load() throws Exception {

        File f = new File(file);

        if (!f.exists())
            return;

        ObjectInputStream ois =
            new ObjectInputStream(
                new FileInputStream(file));

        expenses = (Expense[]) ois.readObject();

        size = expenses.length;

        ois.close();
    }

    // SERIALIZATION

    private void save() throws Exception {

        Expense[] data = new Expense[size];

        for (int i = 0; i < size; i++) {
            data[i] = expenses[i];
        }

        ObjectOutputStream oos =
            new ObjectOutputStream(
                new FileOutputStream(file));

        oos.writeObject(data);

        oos.close();
    }

    // ADD EXPENSE

    public void add(Expense expense) throws Exception {

        if (size == expenses.length) {
            Expense[] temp = new Expense[expenses.length * 2];

            for (int i = 0; i < size; i++) {
                temp[i] = expenses[i];
            }

            expenses = temp;
        }

        expenses[size] = expense;
        size++;

        save();
    }

    // FIND EXPENSE BY ID

    public Expense findById(int transactionId) {

        for (int i = 0; i < size; i++) {

            if (expenses[i].getTransactionId()
                    == transactionId) {

                return expenses[i];
            }
        }

        return null;
    }

    // VIEW ALL EXPENSES

    public Expense[] findAll() {

        Expense[] result = new Expense[size];

        for (int i = 0; i < size; i++) {
            result[i] = expenses[i];
        }

        return result;
    }

    // REMOVE EXPENSE

    public void remove(int transactionId) throws Exception {

        int slow = 0;

        for (int fast = 0; fast < size; fast++) {

            if (expenses[fast].getTransactionId()
                    != transactionId) {

                expenses[slow] = expenses[fast];
                slow++;
            }
        }

        size = slow;

        save();
    }

    // REPLACE ALL EXPENSES

    public void replaceAll(Expense[] data) throws Exception {

        expenses = new Expense[Math.max(100, data.length)];

        size = data.length;

        for (int i = 0; i < size; i++) {
            expenses[i] = data[i];
        }

        save();
    }

    // GET COUNT

    public int getCount() {
        return size;
    }
}