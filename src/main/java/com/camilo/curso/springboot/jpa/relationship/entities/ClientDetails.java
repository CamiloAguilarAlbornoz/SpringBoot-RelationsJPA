package com.camilo.curso.springboot.jpa.relationship.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="clients_details")
public class ClientDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	
	private boolean isPremium;
	private int points;
	
	@OneToOne
	@JoinColumn(name = "id_client_fk")
	private Client client;
	
	public ClientDetails(boolean isPremium, int points) {
		this.isPremium = isPremium;
		this.points = points;
	}

	public ClientDetails() {
	}

	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public boolean isPremium() {
		return isPremium;
	}
	
	public void setPremium(boolean isPremium) {
		this.isPremium = isPremium;
	}
	
	public int getPoints() {
		return points;
	}
	
	public void setPoints(int points) {
		this.points = points;
	}

	public Client getClient() {
		return client;
	}

	public void setClient(Client client) {
		this.client = client;
	}

	@Override
	public String toString() {
		return "{"
				+ "\nid : " + id
				+ "\nisPremium : " + isPremium
				+ "\npoints : " + points
				+ "\n}\n";
	}
}
