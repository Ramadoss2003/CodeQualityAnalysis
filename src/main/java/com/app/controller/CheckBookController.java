package com.app.controller;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.app.entity.CheckBook;
import com.app.service.CheckBookService;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class CheckBookController {

	@Autowired
	private CheckBookService service;

	@PostMapping
	public CheckBook create(@Valid @RequestBody CheckBook course) {
		return service.createCheck(course);
	}

	@GetMapping
	public List<CheckBook> getAll() {
		return service.getAllCourses();
	}

	@GetMapping("/{id}")
	public CheckBook getById(@PathVariable Long id) {
		return service.getCheck(id);
	}

	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		service.deleteCheck(id);
	}
}



