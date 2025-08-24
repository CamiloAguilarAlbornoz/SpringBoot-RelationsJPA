package com.camilo.curso.springboot.jpa.relationship.repositories;

import org.springframework.data.repository.CrudRepository;

import com.camilo.curso.springboot.jpa.relationship.entities.ClientDetails;

public interface ClientDetailsRepository extends CrudRepository<ClientDetails, Integer> {

}
