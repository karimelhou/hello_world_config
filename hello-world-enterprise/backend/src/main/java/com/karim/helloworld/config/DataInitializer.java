package com.karim.helloworld.config;

import com.karim.helloworld.entity.DummyEntity;
import com.karim.helloworld.repository.DummyRepository;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    ApplicationRunner seedGreeting(DummyRepository dummyRepository) {
        return args -> {
            if (dummyRepository.count() == 0) {
                dummyRepository.save(DummyEntity.builder().message("Hello GE Vernova 🚀").build());
            }
        };
    }
}
