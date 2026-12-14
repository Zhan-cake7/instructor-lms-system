
package com.lms;

import com.lms.repository.MongoDBConnection;
import com.mongodb.client.MongoClient;
import org.bson.Document;

public class MongoDBTest {

    public static void main(String[] args) {

        try (MongoClient client = MongoDBConnection.createClient()) {

            Document result = client
                    .getDatabase("admin")
                    .runCommand(new Document("ping", 1));

            System.out.println("MongoDB connected successfully!");
            System.out.println("Ping result: " + result);

        } catch (Exception e) {
            System.out.println("MongoDB connection failed!");
            e.printStackTrace();
        }
    }
}
