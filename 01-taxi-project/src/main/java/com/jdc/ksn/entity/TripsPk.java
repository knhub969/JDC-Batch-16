package com.jdc.ksn.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import lombok.Data;
@Data

public class TripsPk implements Serializable{


	private static final long serialVersionUID = 1L;
	
	//@Column(name = "payment_id")
	private int paymentId;
	//@Column(name = "passenger_id")
	private int passengerId;
	//@Column(name = "driver_id")
	private int driverId;
	
	private LocalDateTime createdAt;

}
