package com.karim.helloworld.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import com.karim.helloworld.dto.HelloResponse;
import com.karim.helloworld.entity.DummyEntity;
import com.karim.helloworld.exception.ResourceNotFoundException;
import com.karim.helloworld.mapper.HelloMapper;
import com.karim.helloworld.repository.DummyRepository;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class HelloServiceTest {

    private HelloService helloService;

    @Mock private DummyRepository dummyRepository;

    @Mock private HelloMapper helloMapper;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        helloService = new HelloService(dummyRepository, helloMapper);
    }

    @Test
    void shouldReturnHelloResponse() {
        DummyEntity entity = DummyEntity.builder().id(1L).message("Hello GE Vernova 🚀").build();
        HelloResponse expected = HelloResponse.builder().message(entity.getMessage()).build();

        when(dummyRepository.findFirstByOrderByIdAsc()).thenReturn(Optional.of(entity));
        when(helloMapper.toResponse(entity)).thenReturn(expected);

        HelloResponse actual = helloService.getGreeting();

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void shouldThrowWhenNoGreetingConfigured() {
        when(dummyRepository.findFirstByOrderByIdAsc()).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> helloService.getGreeting());
    }
}
