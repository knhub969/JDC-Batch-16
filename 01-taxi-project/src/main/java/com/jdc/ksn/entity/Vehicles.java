package com.jdc.ksn.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
@Data
@Entity
@Table(name = "vehicles_tbl")
public class Vehicles {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private int alp;
	
	@Column(nullable = false,length = 45)
	private String car_licence;
	
	@Column(nullable = false,length = 45)
	private String model;
	
	@Column(nullable = false,length = 45)
	private String createdDt;
	
	
}
