package com.selenium.spring_webflux.repository;

import com.selenium.spring_webflux.model.Student;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface StudentReactiveRepository extends ReactiveCrudRepository<Student, Integer> {

    @Query(value = "SELECT sleep(5), s.id, s.name, s.age FROM student s")
    Flux<Student> findAllStudents();
}
