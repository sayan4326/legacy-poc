package com.mycompany.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Response object representing a Person")
public class PersonResponse {

    @Schema(description = "Unique ID of the person", example = "1")
    private Long id;

    @Schema(description = "Name of the person", example = "John Doe")
    private String name;

    @Schema(description = "Age of the person", example = "30")
    private int age;

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
}
