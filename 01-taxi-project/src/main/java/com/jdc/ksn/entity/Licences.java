package com.jdc.ksn.entity;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Data;
@Data
@Entity
@Table(name = "licences_tbl")
public class Licences {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Temporal(TemporalType.DATE)
	private Date dob;
	
	@Enumerated(EnumType.STRING)
	private Blood bloodtype;
	
	@Enumerated(EnumType.STRING)
	private Licence licence_type;
	
	@Temporal(TemporalType.DATE)
	private Date issue_date;
	
	@Temporal(TemporalType.DATE)
	private Date valid_date;
	
	
	public enum Blood{
		A,B,AB,O;
	}
	
	public enum Licence{
		Car,Train,Plane;
	}

	@OneToOne(mappedBy = "licences")
	private Driver driver;
}
