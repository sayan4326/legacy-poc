package com.mycompany.dto;


import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Request object for creating or updating a Person")
public class PersonRequest {

    @Schema(description = "Name of the person", example = "John Doe", required = true)
    private String name;

    @Schema(description = "Age of the person", example = "30", required = true)
    private int age;

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
}
