import java.time.LocalDateTime;

public class Transaction {
    private TransactionType transactionType;
    private double amount;
    private LocalDateTime timestamp;

    public Transaction(TransactionType type, double amount) {

        this.transactionType = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
    }
    public Transaction(TransactionType type, double amount,
                       LocalDateTime timestamp) {
        this.transactionType = type;
        this.amount = amount;
        this.timestamp = timestamp;
    }




    public TransactionType getType() {
        return transactionType;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "type=" + transactionType +
                ", amount=" + amount +
                ", timestamp=" + timestamp +
                '}';
    }
}
