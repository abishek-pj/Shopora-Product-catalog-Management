import java.io.Serializable;

class Expense implements Serializable {

    private static final long serialVersionUID = 1L;

    private int transactionId;
    private String referenceCode;
    private String description;
    private double amount;

    // Constructor

    public Expense(int transactionId, String referenceCode,
                   String description, double amount) {

        this.transactionId = transactionId;
        this.referenceCode = referenceCode;
        this.description = description;
        this.amount = amount;
    }

    // Getters

    public int getTransactionId() {
        return transactionId;
    }

    public String getReferenceCode() {
        return referenceCode;
    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    // toString()

    public String toString() {
        return transactionId + "     " +
               referenceCode + "     " +
               description + "     " +
               amount;
    }
}