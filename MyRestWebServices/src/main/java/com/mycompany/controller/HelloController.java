package com.mycompany.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "Hello API", description = "Hello API group")
public class HelloController {

	@Operation(
			summary = "Say Hello",
			description = "Returns a simple greeting string",
			responses = {
					@ApiResponse(responseCode = "200", description = "Greeting returned successfully")
			}
			)
    @GetMapping("/hello")
    public String sayHello() {
        return "Hello from Spring WebMVC REST!";
    }
}

