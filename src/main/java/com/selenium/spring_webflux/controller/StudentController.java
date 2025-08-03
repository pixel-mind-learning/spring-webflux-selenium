package com.selenium.spring_webflux.controller;

import com.selenium.spring_webflux.model.Student;
import com.selenium.spring_webflux.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class StudentController {

    @Autowired
    private StudentService studentService;

    public Mono<ServerResponse> getAllIntegers(ServerRequest request) {

        Flux<Student> allStudents = studentService.getAllStudents();

        return ServerResponse
                .ok()
                .contentType(MediaType.TEXT_EVENT_STREAM)
                .body(allStudents, Student.class);
    }

    public Mono<ServerResponse> getStudentById(ServerRequest request) {
        String id = request.pathVariable("id");
        return ServerResponse
                .ok()
                .contentType(MediaType.TEXT_EVENT_STREAM)
                .body(studentService.getStudentById(Integer.parseInt(id)), Student.class);
    }
}
