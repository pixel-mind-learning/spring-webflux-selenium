package com.selenium.spring_webflux.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Getter
@Setter
@ToString
@AllArgsConstructor
@Table(name = "student")
public class Student {
    @Id
    private Integer id;
    private String name;
    private Integer age;
}
