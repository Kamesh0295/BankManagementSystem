import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
//import com.mongodb.client.MongoClients;


public class MongoDBUtil {
    private static final String URL = "mongodb://localhost:27017";

    public static MongoDatabase getDatabase() {
        MongoClient client = MongoClients.create(URL);
        return client.getDatabase("bankdb");
    }
}
