package com.example.demo;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.devtools.classpath.ClassPathFileSystemWatcher;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Property;
import com.example.demo.Entity.Room;
import com.example.demo.Repository.conrepo;
import com.example.demo.Repository.roomrepo;
import com.example.demo.Repository.prorepo;
@RestController
@RequestMapping("logs")
public class Controller {
	@Autowired
	private conrepo conrepo;
	@Autowired 
	private roomrepo roomrepo;
	@Autowired 
	private prorepo prorepo;
	public String status;
	@GetMapping("/kihon")
	public Map<String,Integer> coutInfo() {
		Map<String,Integer> result=new HashMap<>();
		int countEmRoom=roomrepo.countByStatus("空室");
		int countDeadline=conrepo.countByEndDateStartingWith("2026-04");
		result.put("countEmRoom", countEmRoom);
		result.put("countDeadline", countDeadline);
		return result;
	}
	@GetMapping("/buk")//返回某个实体要用List<>框起来
	public List<Property> getbuk() {
		System.out.println(prorepo.findAll());
		return prorepo.findAll();
	}
	
	
	@PostMapping("/property")//List是好多行的意思
	public List<Room> getRoom(@RequestBody int id) {
		return (List<Room>) roomrepo.findByPropertyId(id);
	}
}
