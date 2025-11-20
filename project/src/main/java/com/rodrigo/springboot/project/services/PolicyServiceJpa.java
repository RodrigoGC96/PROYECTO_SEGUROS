package com.rodrigo.springboot.project.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rodrigo.springboot.project.entities.Policy;
import com.rodrigo.springboot.project.repositories.PolicyRepository;

@Service
public class PolicyServiceJpa implements PolicyService{

    private PolicyRepository repository;

    //Inyección por constructor
     public PolicyServiceJpa(PolicyRepository repository) {
        this.repository = repository;
    }
    

    @Override
    @Transactional(readOnly = true)
    public List<Policy> findAll() {
        return (List<Policy>) repository.findAll();
    }

   

    @Override
    @Transactional(readOnly = true)
    public Optional<Policy> findById(Long policyNumber) {
        return repository.findById(policyNumber);
    }

    @Override
    @Transactional
    public Optional<Policy> save(Policy policy) {
        return Optional.of(repository.save(policy));
    }

    @Override
    @Transactional
    public Optional<Policy> update(Long policyNumber, Policy policy) {
        Optional<Policy> policyOptional = repository.findById(policyNumber);
        if(policyOptional.isPresent()){
            Policy policyDb = policyOptional.orElseThrow();
            policyDb.setPolicyType(policy.getPolicyType());
            policyDb.setPremium(policy.getPremium());
            policyDb.setUser(policy.getUser());

            return Optional.of(repository.save(policyDb));
        }

        return policyOptional;

    }

    @Override
    @Transactional
    public void delete(Long policyNumber) {
        Optional<Policy> policyOptional = repository.findById(policyNumber);
        policyOptional.ifPresent(policy -> {
            repository.delete(policy);
        });
    }

}
