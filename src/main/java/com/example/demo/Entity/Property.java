package com.example.demo.Entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@Entity
@Table(name="property")

public class Property {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String name;
	private String address;
	@Transient//非数据库映射的字段
	private boolean hasVacantRoom;
	@OneToMany(mappedBy="property",fetch=FetchType.LAZY)
	@JsonIgnore	//findAll的时候不会查这个
	private List<Room> rooms;
	//getter /setter
	public Integer getId() {return id;}
	public void setId(Integer id) {this.id=id;}
	
	public String getName() {return name;}
	public void setName(String name) {this.name=name;}
	
	public String getAddress() {return address;}
	public void setAddress(String address) {this.address=address;}
	
	public List<Room> getRooms() {return rooms;}
	public void setRooms(List<Room> rooms) {this.rooms=rooms;}
	
	public boolean isHasVacantRoom() {
        // 自动计算逻辑
		return rooms != null && rooms.stream().anyMatch(r -> "空室".equals(r.getStatus()));
    }
}
