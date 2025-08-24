package com.camilo.curso.springboot.jpa.relationship.repositories;

import  com.camilo.curso.springboot.jpa.relationship.entities.Client;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface ClientRepository extends CrudRepository<Client, Integer> {

	@Query("SELECT c FROM Client c LEFT JOIN FETCH c.addressList WHERE c.id = ?1")
	public Optional<Client> findOneWithAddresses(int id);
	
	@Query("SELECT c FROM Client c LEFT JOIN FETCH c.invoicesList WHERE c.id = ?1")
	public Optional<Client> findOneWithInvoices(int id);
	
	@Query("SELECT c FROM Client c LEFT JOIN FETCH c.invoicesList LEFT JOIN FETCH c.addressList WHERE c.id = ?1")
	public Optional<Client> findOne(int id);
}
