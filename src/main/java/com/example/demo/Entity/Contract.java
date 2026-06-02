package com.example.demo.Entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="contract")

public class Contract {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	
	private Integer id;
	@Column(name="room_id")//变量不能写成带下划线的
	private Integer roomId;
	@Column(name="tenant_id")
	private Integer tenantId;
	@Column(name="startDate")
	private String startDate;
	@Column(name="end_date")
	private String endDate;
	
	//getter//setter
	
	public Integer getId() {return id;}
	public void setId( Integer id) {this.id=id;}
	
	public Integer getRoomId() {return roomId;}
	public void setRoomId(Integer room_id) {this.roomId=room_id;}
	
	public Integer getTenantId() {return tenantId;}
	public void setTenantId(Integer tenant_id) {this.tenantId=tenant_id;}
	
	public String getStartDate() {return startDate;}
	public void setStartDate(String start_date) {this.startDate=start_date;}
	
	public String getEndDate() {return endDate;}
	public void setEndDate(String end_date) {this.endDate=end_date;}
	
	
}
