
package com.lms;

import com.lms.model.Instructor;
import com.lms.repository.MongoDBInstructorRepository;

public class MongoDBCRUDTest {

    public static void main(String[] args) {

        MongoDBInstructorRepository repository =
                new MongoDBInstructorRepository();

        try {
            // CREATE
            Instructor instructor = new Instructor(
                    "mongo-1",
                    "Sarah",
                    "Brown",
                    "sarah@gmail.com",
                    "Biotechnology"
            );

            repository.save(instructor);
            System.out.println("CREATE: Instructor saved!");

            // READ ALL
            System.out.println("\nREAD ALL:");
            repository.findAll().forEach(System.out::println);

            // READ BY ID
            System.out.println("\nREAD BY ID:");
            repository.findById("mongo-1")
                    .ifPresent(System.out::println);

            // UPDATE
            Instructor updated = new Instructor(
                    "mongo-1",
                    "Sarah",
                    "Brown",
                    "sarah.brown@gmail.com",
                    "Biotechnology"
            );

            repository.update(updated);
            System.out.println("\nUPDATE: Instructor updated!");

            repository.findById("mongo-1")
                    .ifPresent(System.out::println);

            // DELETE
            repository.deleteById("mongo-1");
            System.out.println("\nDELETE: Instructor deleted!");

        } finally {
            repository.close();
        }
    }
}
