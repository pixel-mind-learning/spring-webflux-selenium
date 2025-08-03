package com.selenium.spring_webflux.service;

import com.selenium.spring_webflux.model.Student;
import com.selenium.spring_webflux.repository.StudentReactiveRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class StudentService {

    @Autowired
    private StudentReactiveRepository studentReactiveRepository;

    public Flux<Student> getAllStudents() {
        // Fetching all students from the reactive repository
        return studentReactiveRepository.findAllStudents()
                .log(); // Logging the flux for debugging purposes
    }

    public Mono<Student> getStudentById(Integer id) {
        // Fetching all students from the reactive repository
        return studentReactiveRepository.findById(id)
                .log(); // Logging the flux for debugging purposes
    }
}
