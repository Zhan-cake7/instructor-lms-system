
package com.lms.repository;

import com.lms.model.Instructor;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InMemoryInstructorRepository implements InstructorRepository {

    private final List<Instructor> instructors = new ArrayList<>();

    @Override
    public void save(Instructor instructor) {
        instructors.add(instructor);
    }

    @Override
    public List<Instructor> findAll() {
        return new ArrayList<>(instructors);
    }

    @Override
    public Optional<Instructor> findById(String id) {
        return instructors.stream()
                .filter(instructor -> instructor.getId().equals(id))
                .findFirst();
    }

    @Override
    public void update(Instructor updatedInstructor) {
        for (int i = 0; i < instructors.size(); i++) {
            if (instructors.get(i).getId().equals(updatedInstructor.getId())) {
                instructors.set(i, updatedInstructor);
                return;
            }
        }
    }

    @Override
    public void deleteById(String id) {
        instructors.removeIf(instructor -> instructor.getId().equals(id));
    }
}
