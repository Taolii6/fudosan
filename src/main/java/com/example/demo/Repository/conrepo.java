package com.example.demo.Repository;

import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Contract;

public interface conrepo extends JpaRepository<Contract,Integer> {

	int countByEndDateStartingWith(String a);//计数开头是a的行

}
