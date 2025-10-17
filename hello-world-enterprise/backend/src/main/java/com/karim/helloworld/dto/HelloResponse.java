package com.karim.helloworld.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@Schema(name = "HelloResponse", description = "Response payload for hello endpoint")
public class HelloResponse {

    @Schema(description = "Greeting message", example = "Hello GE Vernova 🚀")
    String message;
}
