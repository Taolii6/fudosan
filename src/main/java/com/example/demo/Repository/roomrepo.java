package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Room;



public interface roomrepo extends JpaRepository<Room,Integer> {

	int countByStatus(String status);
	List<Room> findByPropertyId(Integer id);
	long countByStatusAndPropertyId(String status,Integer propertyId);
}
