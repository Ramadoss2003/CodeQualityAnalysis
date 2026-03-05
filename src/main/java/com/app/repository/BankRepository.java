package com.app.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.app.entity.Bank;
 
public interface BankRepository extends JpaRepository<Bank, Long> {
}
 
