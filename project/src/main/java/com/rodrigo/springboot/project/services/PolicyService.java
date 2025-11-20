package com.rodrigo.springboot.project.services;

import java.util.List;
import java.util.Optional;

import com.rodrigo.springboot.project.entities.Policy;

public interface PolicyService {

    public List<Policy> findAll();

    public Optional<Policy> findById(Long policyNumber);

    public Optional<Policy> save(Policy policy);

    public Optional<Policy> update(Long policyNumber, Policy policy);

    public void delete(Long policyNumber);

}
