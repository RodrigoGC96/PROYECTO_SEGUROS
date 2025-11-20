package com.rodrigo.springboot.project.repositories;

import org.springframework.data.repository.CrudRepository;

import com.rodrigo.springboot.project.entities.Policy;

public interface PolicyRepository extends CrudRepository<Policy,Long>{

}
