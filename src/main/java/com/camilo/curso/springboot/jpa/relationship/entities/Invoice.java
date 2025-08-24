package com.camilo.curso.springboot.jpa.relationship.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "invoices")
public class Invoice {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	private String description;
	private Integer total;

	@ManyToOne
	@JoinColumn(name = "id_client_pk")
	private Client client;
	
	public Invoice() {
	}

	public Invoice(String description, Integer total) {
		this.description = description;
		this.total = total;
	}

	public int getId() {
		return id;
	}
	
	public void setId(Integer id) {
		this.id = id;
	}
	
	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	public Integer getTotal() {
		return total;
	}
	
	public void setTotal(Integer total) {
		this.total = total;
	}

	public Client getClient() {
		return client;
	}

	public void setClient(Client client) {
		this.client = client;
	}
	
	@Override
	public boolean equals(Object obj) {
		Invoice invoice = (Invoice) obj;
		return this.id != null && this.id.equals(invoice.id);
	}
	
	@Override
	public int hashCode() {
		return id == null ? 0 : id.hashCode();
	}

	@Override
	public String toString() {
		return "{"
				+ "\nid : " + id
				+ "\ndescription : " + description 
				+ "\ntotal : " + total
				+ "\n}\n";
	}
}
