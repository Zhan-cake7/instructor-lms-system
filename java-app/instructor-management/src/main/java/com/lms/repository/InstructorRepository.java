
package com.lms.repository;

import com.lms.model.Instructor;
import java.util.List;
import java.util.Optional;

public interface InstructorRepository {

    void save(Instructor instructor);

    List<Instructor> findAll();

    Optional<Instructor> findById(String id);

    void update(Instructor instructor);

    void deleteById(String id);
}
