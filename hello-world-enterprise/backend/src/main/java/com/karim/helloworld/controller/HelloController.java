package com.karim.helloworld.controller;

import com.karim.helloworld.dto.HelloResponse;
import com.karim.helloworld.service.HelloService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/hello")
@RequiredArgsConstructor
@Tag(name = "Hello", description = "Hello World endpoints")
public class HelloController {

    private final HelloService helloService;

    @GetMapping
    @Operation(summary = "Retrieve greeting message", description = "Returns the configured hello message")
    public ResponseEntity<HelloResponse> getHello() {
        return ResponseEntity.ok(helloService.getGreeting());
    }
}
