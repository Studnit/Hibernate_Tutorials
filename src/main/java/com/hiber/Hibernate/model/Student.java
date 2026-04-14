package com.hiber.Hibernate.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@Entity
//@Table(name ="Studet_Dtls")
public class Student {

	@Id
	private int ID;
	private String name ;
	private String city;
	@Transient
	private String sex;
	
	
	
	public Student() {
		super();
	}
	public Student(int iD, String name, String city) {
		super();
		ID = iD;
		this.name = name;
		this.city = city;
	}
	public int getID() {
		return ID;
	}
	public void setID(int iD) {
		ID = iD;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	@Override
	public String toString() {
		return "Student [ID=" + ID + ", name=" + name + ", city=" + city + "]";
	}
	
	
	
}
