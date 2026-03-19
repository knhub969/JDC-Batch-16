package com.jdc.ksn.entity;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Data;

@Data
@Entity
@Table(name = "payments_tbl")
public class Payments {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private double amount;
	
	@Enumerated(EnumType.STRING)
	private Method method;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date createdAt;

	public enum Method{
		Kpay,Wave,AYApay;
	}
}
