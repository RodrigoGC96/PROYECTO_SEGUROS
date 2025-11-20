package com.rodrigo.springboot.project.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.rodrigo.springboot.project.dto.UserDTO;
import com.rodrigo.springboot.project.entities.User;


@Mapper(componentModel = "spring", uses = {PolicyMapper.class})
public interface UserMapper {

    UserDTO userToUserDTO(User user);
    
    @Mapping(target = "createdAt", ignore = true)
    User userDTOtoUser(UserDTO userDTO);


}
