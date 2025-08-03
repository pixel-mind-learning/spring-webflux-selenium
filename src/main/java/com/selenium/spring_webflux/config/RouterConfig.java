package com.selenium.spring_webflux.config;

import com.selenium.spring_webflux.controller.StudentController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RequestPredicates;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

@Configuration
public class RouterConfig {

    @Autowired
    private StudentController studentController;

    @Bean
    public RouterFunction<ServerResponse> studentRouterConfig() {
        return RouterFunctions
                .route(RequestPredicates.GET("/students"), studentController::getAllIntegers)
                .andRoute(RequestPredicates.GET("/students/{id}"), studentController::getStudentById);
    }
}


