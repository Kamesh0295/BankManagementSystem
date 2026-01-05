import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class AccountService {

    MongoDatabase db = MongoDBUtil.getDatabase();
    MongoCollection<Document> accCol = db.getCollection("accounts");
    MongoCollection<Document> txnCol = db.getCollection("transactions");

    public void createAccount(int accNo, String name, double balance) {
        Document existing = accCol.find(new Document("accountNo", accNo)).first();
        if (existing != null) {
            System.out.println("❌ Account already exists");
            return;
        }

        Document acc = new Document("accountNo", accNo)
                .append("name", name)
                .append("balance", balance);

        accCol.insertOne(acc);
        System.out.println("✅ Account created successfully");
    }

    public void deposit(int accNo, double amount) {
        Document acc = accCol.find(new Document("accountNo", accNo)).first();

        if (acc == null) {
            System.out.println("❌ Account not found");
            return;
        }

        accCol.updateOne(
                new Document("accountNo", accNo),
                new Document("$inc", new Document("balance", amount))
        );

        txnCol.insertOne(new Document("accountNo", accNo)
                .append("type", "Deposit")
                .append("amount", amount)
                .append("date", new java.util.Date()));

        System.out.println("✅ Deposit successful");
    }

    public void withdraw(int accNo, double amount) {
        Document acc = accCol.find(new Document("accountNo", accNo)).first();

        if (acc == null) {
            System.out.println("❌ Account not found");
            return;
        }

        double balance = acc.getDouble("balance");

        if (balance < amount) {
            System.out.println("❌ Insufficient balance");
            return;
        }

        accCol.updateOne(
                new Document("accountNo", accNo),
                new Document("$inc", new Document("balance", -amount))
        );

        txnCol.insertOne(new Document("accountNo", accNo)
                .append("type", "Withdraw")
                .append("amount", amount)
                .append("date", new java.util.Date()));

        System.out.println("✅ Withdraw successful");
    }

    public void checkBalance(int accNo) {
        Document acc = accCol.find(new Document("accountNo", accNo)).first();

        if (acc == null) {
            System.out.println("❌ Account not found");
            return;
        }

        System.out.println("Current Balance: " + acc.getDouble("balance"));
    }

    public void miniStatement(int accNo) {
        System.out.println("---- Mini Statement ----");

        boolean found = false;
        for (Document d : txnCol.find(new Document("accountNo", accNo))) {
            found = true;
            System.out.println(
                    d.getString("type") + " | " +
                            d.getDouble("amount") + " | " +
                            d.getDate("date")
            );
        }

        if (!found) {
            System.out.println("No transactions found");
        }
    }
}
