package com.mycompany.controller;

import com.mycompany.dto.PersonRequest;
import com.mycompany.dto.PersonResponse;
import com.mycompany.service.PersonService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Person API", description = "CRUD APIs for Person entity")
@RestController
@RequestMapping("/person") // Optional: centralizes path prefix
public class PersonController {

	private final PersonService service;

	public PersonController(PersonService service) {
		this.service = service;
	}

	@Operation(summary = "Create a new person", requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Person details", required = true, content = @Content(schema = @Schema(implementation = PersonRequest.class))), responses = {
			@ApiResponse(responseCode = "201", description = "Person created successfully", content = @Content(schema = @Schema(implementation = PersonResponse.class))),
			@ApiResponse(responseCode = "400", description = "Invalid input") })
	@PostMapping
	public ResponseEntity<PersonResponse> createPerson(@RequestBody PersonRequest request) {
		PersonResponse response = service.createPerson(request);
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

	@Operation(summary = "Get person by ID", parameters = {
			@Parameter(name = "id", description = "ID of the person to retrieve", required = true, example = "101", in = ParameterIn.PATH // <--
																																			// critical
			) }, responses = {
					@ApiResponse(responseCode = "200", description = "Person retrieved successfully", content = @Content(schema = @Schema(implementation = PersonResponse.class))),
					@ApiResponse(responseCode = "404", description = "Person not found") })
	@GetMapping("/{id}")
	public ResponseEntity<PersonResponse> getPerson(@PathVariable("id") Long id) {
		PersonResponse person = service.getPerson(id);
		if (person == null)
			return ResponseEntity.notFound().build();
		return ResponseEntity.ok(person);
	}

	@Operation(summary = "Get all persons", responses = {
			@ApiResponse(responseCode = "200", description = "List of persons", content = @Content(schema = @Schema(implementation = PersonResponse.class))) })
	@GetMapping
	public ResponseEntity<List<PersonResponse>> getAllPersons() {
		return ResponseEntity.ok(service.getAllPersons());
	}

	@Operation(summary = "Update an existing person", parameters = {
			@Parameter(name = "id", description = "ID of the person to update", required = true, example = "101") }, requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Updated person details", required = true, content = @Content(schema = @Schema(implementation = PersonRequest.class))), responses = {
					@ApiResponse(responseCode = "200", description = "Person updated successfully", content = @Content(schema = @Schema(implementation = PersonResponse.class))),
					@ApiResponse(responseCode = "404", description = "Person not found") })
	@PutMapping("/{id}")
	public ResponseEntity<PersonResponse> updatePerson(@PathVariable("id") Long id, @RequestBody PersonRequest request) {
		PersonResponse updated = service.updatePerson(id, request);
		if (updated == null)
			return ResponseEntity.notFound().build();
		return ResponseEntity.ok(updated);
	}

	@Operation(summary = "Delete a person", parameters = {
			@Parameter(name = "id", description = "ID of the person to delete", required = true, example = "101") }, responses = {
					@ApiResponse(responseCode = "204", description = "Person deleted successfully"),
					@ApiResponse(responseCode = "404", description = "Person not found") })
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletePerson(@PathVariable("id") Long id) {
		boolean deleted = service.deletePerson(id);
		if (!deleted)
			return ResponseEntity.notFound().build();
		return ResponseEntity.noContent().build();
	}
}