
package com.lms.service;

import com.lms.model.Instructor;
import com.lms.repository.InstructorRepository;

import java.util.List;
import java.util.Optional;

public class InstructorService {

    private final InstructorRepository repository;

    public InstructorService(InstructorRepository repository) {
        this.repository = repository;
    }

    // CREATE
    public void createInstructor(Instructor instructor) {
        repository.save(instructor);
    }

    // READ ALL
    public List<Instructor> getAllInstructors() {
        return repository.findAll();
    }

    // SEARCH BY ID
    public Optional<Instructor> getInstructorById(String id) {
        return repository.findById(id);
    }

    // UPDATE
    public void updateInstructor(Instructor instructor) {
        repository.update(instructor);
    }

    // DELETE
    public void deleteInstructor(String id) {
        repository.deleteById(id);
    }
}
