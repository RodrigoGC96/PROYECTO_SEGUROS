package com.rodrigo.springboot.project.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.rodrigo.springboot.project.dto.PolicyDTO;
import com.rodrigo.springboot.project.entities.Policy;

@Mapper(componentModel = "spring", uses = {UserMapper.class})
public interface PolicyMapper {

    @Mapping(source = "user.userId", target="userId")
    PolicyDTO policyToPolicyDTO(Policy policy);

    @Mapping(target = "user", ignore = true)
    Policy policyDTOToPolicy(PolicyDTO policyDTO);

}
