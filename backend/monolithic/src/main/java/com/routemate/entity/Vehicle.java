package com.routemate.entity;

import io.micrometer.common.lang.NonNull;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="vehicles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Vehicle extends BaseEntity{

	Long ownerId;//fk
	
	@Column(name="vehicle_type",nullable = false)
	String vehicleType;
	
	@Column(name="vehicle_number",nullable = false,length = 20)
	String vehicleNumber;
	@Column(name="model",nullable = false)
	String model;
	@Column(nullable = false)
	Integer capacity;
	
	//vehicle m-->1 user
	@ManyToOne(optional=false)
	@JoinColumn(name="owner_id",nullable = false)
	private User Owner;
	
	
	
}
