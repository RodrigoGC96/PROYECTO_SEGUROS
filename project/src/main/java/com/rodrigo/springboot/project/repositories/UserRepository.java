package com.rodrigo.springboot.project.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.rodrigo.springboot.project.entities.Role;
import com.rodrigo.springboot.project.entities.User;

public interface UserRepository extends CrudRepository<User, Long>{

    //Consulta para recuperar usuario por nombre y apellidos

    @Query("SELECT u FROM User u WHERE u.firstName = :firstName AND u.lastName = :lastName")
    Optional<User> findUserByFullName(@Param("firstName") String firstName, @Param("lastName") String lastName);

    //Utilizamos el email para el login (necesario para Spring Security)
    Optional<User> findByEmail(String email);

    //Recuperamos user por rol
    Optional<User> findByRole(Role role);

}
