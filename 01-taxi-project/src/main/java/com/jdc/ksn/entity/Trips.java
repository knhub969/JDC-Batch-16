package com.jdc.ksn.entity;


import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import lombok.Data;
@Data
@Entity
@Table(name = "trips_tbl")
public class Trips {
	
	@EmbeddedId
	private TripsPk id;
	
	private String status;
	private String source;
	private String destination;
	
	@ManyToOne
	@MapsId("paymentId")
	private Payments payments;
	@ManyToOne
	@MapsId("passengerId")
	private Passengers passengers;
	@ManyToOne
	@MapsId("driverId")
	private Driver driver;
}
