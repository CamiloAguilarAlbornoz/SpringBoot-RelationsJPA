package com.camilo.curso.springboot.jpa.relationship.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "address")
public class Address {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private String street;
	private int number;
	
	public Address() {
	}

	public Address(int id) {
		this.id = id;
	}

	public Address(String street, int number) {
		this.street = street;
		this.number = number;
	}

	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public String getStreet() {
		return street;
	}
	
	public void setStreet(String street) {
		this.street = street;
	}
	
	public int getNumber() {
		return number;
	}
	
	public void setNumber(int number) {
		this.number = number;
	}

	@Override
	public boolean equals(Object obj) {
		Address address = (Address) obj;
		return address.id == this.id;
	}

	@Override
	public String toString() {
		return "{"
				+ "\nid : " + id
				+ "\nstreet : " + street 
				+ "\nnumber : " + number
				+ "\n}\n";
	}
}
