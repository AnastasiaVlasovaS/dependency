package ru.netology.service;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.netology.repository.PostRepository;

@Configuration
public class ServiceConfig {

    @Bean
    public PostService postService(PostRepository repository) {
        return new PostService(repository);
    }
}
