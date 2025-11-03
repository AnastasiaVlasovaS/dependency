package ru.netology.controller;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.netology.service.PostService;

@Configuration
public class ControllerConfig {

    @Bean
    public PostController postController(PostService service) {
        return new PostController(service);
    }
}
