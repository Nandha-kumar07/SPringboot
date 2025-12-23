package com.learning.learningplatform.repository;

import com.learning.learningplatform.entity.Enrollment;
import com.learning.learningplatform.entity.User;
import com.learning.learningplatform.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    List<Enrollment> findByUser(User user);
    List<Enrollment> findByCourse(Course course);
}
