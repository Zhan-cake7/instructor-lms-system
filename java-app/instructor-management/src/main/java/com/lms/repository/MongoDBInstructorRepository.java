
package com.lms.repository;

import com.lms.model.Instructor;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MongoDBInstructorRepository implements InstructorRepository {

    private final MongoClient client;
    private final MongoCollection<Document> collection;

    public MongoDBInstructorRepository() {
        this.client = MongoDBConnection.createClient();

        this.collection = client
                .getDatabase("instructor_lms")
                .getCollection("instructors");
    }

    // CREATE
    @Override
    public void save(Instructor instructor) {
        Document document = new Document("id", instructor.getId())
                .append("firstName", instructor.getFirstName())
                .append("lastName", instructor.getLastName())
                .append("email", instructor.getEmail())
                .append("department", instructor.getDepartment());

        collection.insertOne(document);
    }

    // READ ALL
    @Override
    public List<Instructor> findAll() {
        List<Instructor> instructors = new ArrayList<>();

        for (Document document : collection.find()) {
            instructors.add(mapInstructor(document));
        }

        return instructors;
    }

    // READ BY ID
    @Override
    public Optional<Instructor> findById(String id) {
        Document document = collection.find(
                Filters.eq("id", id)
        ).first();

        if (document == null) {
            return Optional.empty();
        }

        return Optional.of(mapInstructor(document));
    }

    // UPDATE
    @Override
    public void update(Instructor instructor) {
        Document updatedDocument = new Document("id", instructor.getId())
                .append("firstName", instructor.getFirstName())
                .append("lastName", instructor.getLastName())
                .append("email", instructor.getEmail())
                .append("department", instructor.getDepartment());

        collection.replaceOne(
                Filters.eq("id", instructor.getId()),
                updatedDocument
        );
    }

    // DELETE
    @Override
    public void deleteById(String id) {
        collection.deleteOne(Filters.eq("id", id));
    }

    // CONVERT DOCUMENT TO INSTRUCTOR
    private Instructor mapInstructor(Document document) {
        return new Instructor(
                document.getString("id"),
                document.getString("firstName"),
                document.getString("lastName"),
                document.getString("email"),
                document.getString("department")
        );
    }

    public void close() {
        client.close();
    }
}
