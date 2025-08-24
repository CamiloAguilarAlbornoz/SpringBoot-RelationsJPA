package com.camilo.curso.springboot.jpa.relationship.repositories;

import org.springframework.data.repository.CrudRepository;

import com.camilo.curso.springboot.jpa.relationship.entities.Invoice;

public interface InvoiceRepository extends CrudRepository<Invoice, Integer> {

}
