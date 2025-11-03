package ru.netology.repository;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RepositoryConfig {

    @Bean
    public PostRepository postRepository() {
        return new PostRepository();
    }
}



