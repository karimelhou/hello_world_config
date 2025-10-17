package com.karim.helloworld.service;

import com.karim.helloworld.dto.HelloResponse;
import com.karim.helloworld.entity.DummyEntity;
import com.karim.helloworld.exception.ResourceNotFoundException;
import com.karim.helloworld.mapper.HelloMapper;
import com.karim.helloworld.repository.DummyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class HelloService {

    private final DummyRepository dummyRepository;
    private final HelloMapper helloMapper;

    public HelloResponse getGreeting() {
        DummyEntity entity =
                dummyRepository
                        .findFirstByOrderByIdAsc()
                        .orElseThrow(() -> new ResourceNotFoundException("Greeting not configured"));
        return helloMapper.toResponse(entity);
    }
}
