
package com.lms;

import com.lms.model.Instructor;
import com.lms.repository.InstructorRepository;
import com.lms.repository.InstructorRepositoryFactory;
import com.lms.service.InstructorService;

public class App {

    public static void main(String[] args) {

        // Select database
        DatabaseType databaseType = DatabaseType.POSTGRESQL;

        InstructorRepository repository =
                InstructorRepositoryFactory.create(databaseType);

        InstructorService service = new InstructorService(repository);

        try {
            // CREATE
            Instructor instructor = new Instructor(
                    "test-100",
                    "Anna",
                    "Taylor",
                    "anna@gmail.com",
                    "Biotechnology"
            );

            service.createInstructor(instructor);
            System.out.println("Instructor created!");

            // READ ALL
            System.out.println("\nDatabase: " + databaseType);
            System.out.println("\nAll instructors:");

            service.getAllInstructors().forEach(System.out::println);

            // READ BY ID
            System.out.println("\nSearch by ID:");
            service.getInstructorById("test-100")
                    .ifPresent(System.out::println);

            // UPDATE
            Instructor updated = new Instructor(
                    "test-100",
                    "Anna",
                    "Taylor",
                    "anna.taylor@gmail.com",
                    "Biotechnology"
            );

            service.updateInstructor(updated);
            System.out.println("\nInstructor updated!");

            // DELETE
            service.deleteInstructor("test-100");
            System.out.println("\nInstructor deleted!");

        } finally {
            if (repository instanceof
                    com.lms.repository.MongoDBInstructorRepository) {
                ((com.lms.repository.MongoDBInstructorRepository) repository)
                        .close();
            }
        }
    }
}
