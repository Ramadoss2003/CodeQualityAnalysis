package com.app.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.app.entity.CheckBook;
 
public interface CheckBookRespository extends JpaRepository<CheckBook, Long> {
}
 
