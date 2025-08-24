package com.camilo.curso.springboot.jpa.relationship.entities;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "clients")
public class Client {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private String name;
	private String lastName;
	
	@OneToMany(
		cascade = CascadeType.ALL,
		orphanRemoval = true
	)
	@JoinTable(
		name = "clients_to_addresses",
		joinColumns = @JoinColumn(name = "id_client_fk"),
		inverseJoinColumns = @JoinColumn(name = "id_addresses_fk"),
		uniqueConstraints = @UniqueConstraint(columnNames =  {"id_addresses_fk"})
	)
	private Set<Address> addressList;
	
	@OneToMany(
		cascade = CascadeType.ALL,
		orphanRemoval = true,
		mappedBy = "client"
	)
	private Set<Invoice> invoicesList;
	
	@OneToOne(
		cascade = CascadeType.ALL,
		orphanRemoval = true,
		mappedBy = "client"
	)
	private ClientDetails clientDetails;

	public Client() {
		addressList = new HashSet<>();
		invoicesList = new HashSet<>();
	}
	
	public Client(String name, String lastName) {
		this.name = name;
		this.lastName = lastName;
		addressList = new HashSet<>();
		invoicesList = new HashSet<>();
	}

	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getLastName() {
		return lastName;
	}
	
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public Set<Address> getAddressList() {
		return addressList;
	}

	public void setAddressList(Set<Address> addressList) {
		this.addressList = addressList;
	}
	
	public void safeAddress(Address address) {
		addressList.add(address);
	}

	public void removeAddress(Address address) {
		addressList.remove(address);
	}
	
	public Set<Invoice> getInvoicesList() {
		return invoicesList;
	}

	public void setInvoicesList(Set<Invoice> invoicesList) {
		this.invoicesList = invoicesList;
	}
	
	public ClientDetails getClientDetails() {
		return clientDetails;
	}

	public void setClientDetails(ClientDetails clientDetails) {
		this.clientDetails = clientDetails;
	}
	
	public Client safeClient(Invoice invoice) {
		this.invoicesList.add(invoice);
		invoice.setClient(this);
		return this;
	}

	public void removeInvoice(Invoice invoice) {
		invoicesList.remove(invoice);
	}

	@Override
	public String toString() {
		return "{"
				+ "\nid : " + id
				+ "\nname : " + name
				+ "\nlastName : " + lastName
				+ "\naddressList : [\n" + addressList
				+ "\ninvoicesList : [\n" + invoicesList
				+ "\n]\nclientDetails : \n" + clientDetails
				+ "\n}\n";
	}
}
