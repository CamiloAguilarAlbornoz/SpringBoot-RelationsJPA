package com.camilo.curso.springboot.jpa.relationship.repositories;

import org.springframework.data.repository.CrudRepository;

import com.camilo.curso.springboot.jpa.relationship.entities.Address;

public interface AddressRepository extends CrudRepository<Address, Integer> {

}
