
package com.lms.repository;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.MongoCredential;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;

public class MongoDBConnection {

    private static final String USER = System.getenv("MONGO_USER");
    private static final String PASSWORD = System.getenv("MONGO_PASSWORD");

    private static final String CONNECTION_STRING =
            "mongodb+srv://assignment2.txjpqgk.mongodb.net/";

    public static MongoClient createClient() {

        if (USER == null || PASSWORD == null) {
            throw new IllegalStateException(
                    "MongoDB credentials are not configured!"
            );
        }

        MongoCredential credential = MongoCredential.createCredential(
                USER,
                "admin",
                PASSWORD.toCharArray()
        );

        MongoClientSettings settings = MongoClientSettings.builder()
                .applyConnectionString(
                        new ConnectionString(CONNECTION_STRING)
                )
                .credential(credential)
                .build();

        return MongoClients.create(settings);
    }
}
