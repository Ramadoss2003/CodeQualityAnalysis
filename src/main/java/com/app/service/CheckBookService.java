package com.app.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.entity.CheckBook;
import com.app.repository.CheckBookRespository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CheckBookService {

	@Autowired
	private CheckBookRespository repository;

	public CheckBook createCheck(CheckBook check) {
		if (check.getBank() != null) {
			check.getBank().forEach(bank -> bank.setCheckbook(check));
		}
		return repository.save(check);
	}

	public List<CheckBook> getAllCourses() {
		return repository.findAll();
	}

	public CheckBook getCheck(Long id) {
		return repository.findById(id).orElseThrow();
	}

	public void deleteCheck(Long id) {
		repository.deleteById(id);
	}
}
