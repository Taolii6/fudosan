package com.example.demo.Entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="room")

public class Room {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private Integer id;
	/*
	 * @Column(name="property_id") private Integer propertyId;
	 */
	@Column(name="room_number")
	private Integer roomNumber;
	private String status;
	
	@ManyToOne
	@JoinColumn(name="property_id")
	private Property property;
	
	//getter /setter
	public Integer getId() {return id;}
	public void setId(Integer id) {this.id=id;}
	
	/*
	 * public Integer getPropertyId() {return propertyId;} public void
	 * setPropertyId(Integer property_id) {this.propertyId=property_id;}
	 */
	
	public Integer getRoomNumber() {return roomNumber;}
	public void setRoomNumber(Integer room_number) {this.roomNumber=room_number;}
	
	public String getStatus() {return status;}
	public void setStatus(String status) {this.status=status;}
	
	public Property getProperty() {return property;}
	public void setProperty(Property property) {this.property=property;}
}
