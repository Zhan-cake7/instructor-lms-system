
package com.lms.repository;

import com.lms.DatabaseType;

public class InstructorRepositoryFactory {

    public static InstructorRepository create(DatabaseType type) {

        switch (type) {

            case POSTGRESQL:
                return new PostgreSQLInstructorRepository();

            case MONGODB:
                return new MongoDBInstructorRepository();

            default:
                throw new IllegalArgumentException(
                        "Unsupported database type"
                );
        }
    }
}
