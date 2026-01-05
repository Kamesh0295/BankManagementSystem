import java.util.Date;

public class Transaction {
    public int accountNo;
    public String type;
    public double amount;
    public Date date;

    public Transaction(int accountNo, String type, double amount) {
        this.accountNo = accountNo;
        this.type = type;
        this.amount = amount;
        this.date = new Date();
    }
}
