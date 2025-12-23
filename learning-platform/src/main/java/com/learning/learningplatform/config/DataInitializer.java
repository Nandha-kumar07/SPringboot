package com.learning.learningplatform.config;

import com.learning.learningplatform.entity.Course;
import com.learning.learningplatform.repository.CourseRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(CourseRepository courseRepository) {
        return args -> {
            if (courseRepository.count() == 0) {
                Course c1 = Course.builder()
                        .title("Spring Boot for Beginners")
                        .description("Learn the basics of Spring Boot and JPA.")
                        .price(29.99)
                        .build();
                Course c2 = Course.builder()
                        .title("Java 23 Masterclass")
                        .description("Advanced features and performance tuning in Java 23.")
                        .price(49.99)
                        .build();
                Course c3 = Course.builder()
                        .title("REST API Design")
                        .description("Master the art of building scalable REST APIs.")
                        .price(19.99)
                        .build();
                
                courseRepository.saveAll(List.of(c1, c2, c3));
                System.out.println("Sample courses pre-loaded!");
            }
        };
    }
}
