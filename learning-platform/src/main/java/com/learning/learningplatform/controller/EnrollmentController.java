package com.learning.learningplatform.controller;

import com.learning.learningplatform.entity.Enrollment;
import com.learning.learningplatform.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    @PostMapping("/{courseId}")
    public Enrollment enroll(Principal principal, @PathVariable Long courseId) {
        String email = principal.getName();
        return enrollmentService.enroll(email, courseId);
    }

    @GetMapping("/my")
    public List<Enrollment> getMyEnrollments(Principal principal) {
        String email = principal.getName();
        return enrollmentService.getEnrollmentsByUser(email);
    }

    @GetMapping("/course/{courseId}")
    public List<Enrollment> getCourseEnrollments(@PathVariable Long courseId) {
        return enrollmentService.getEnrollmentsByCourse(courseId);
    }
}
