package com.rodrigo.springboot.project.controllers;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.rodrigo.springboot.project.dto.UserDTO;
import com.rodrigo.springboot.project.entities.User;
import com.rodrigo.springboot.project.mappers.UserMapper;
import com.rodrigo.springboot.project.services.UserService;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api")
public class UserController {

    private UserService service;
    private UserMapper mapper;

    public UserController(UserService service, UserMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    // Listar usuarios
    @GetMapping("/users")
    public List<UserDTO> listUsers() {
        List<UserDTO> usersDTO = service.findAll()
                .stream()
                .map(user -> mapper.userToUserDTO(user))
                .collect(Collectors.toList());

        return usersDTO;

    }

    // Mostrar usuario por ID
    @GetMapping("/users/{userId}")
    public ResponseEntity<?> showUserById(@PathVariable Long userId) {
        UserDTO userDTO = null;
        Optional<User> userOptional = service.findById(userId);

        try{

            if (userOptional.isPresent()) {
                userDTO = mapper.userToUserDTO(userOptional.orElseThrow());
                return ResponseEntity.status(HttpStatus.OK).body(userDTO);
            } else {
                System.out.println("No se encontró el user");
                // Si no se elimina, devolvemos 404 not found
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
                
            }

        }catch(NoSuchElementException e){
            e.printStackTrace();
            System.out.println("No se encontró el user: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        

    }

    // Agregar usuario
    @PostMapping("/users")
    public ResponseEntity<UserDTO> insertUser(@RequestBody UserDTO userDTO) {
        // Convertimos DTO a entity
        User user = mapper.userDTOtoUser(userDTO);

        Optional<User> userOptionalDb = service.save(user);

        if (userOptionalDb.isPresent()) {
            // Si se obtiene User al insertarlo, devolvemos DTO con código 201
            return ResponseEntity.status(HttpStatus.CREATED).body(mapper.userToUserDTO(userOptionalDb.get()));
        } else {
            // Si no se guarda, se devuelve código 400
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // Actualizar usuario
    @PutMapping("/users/{userId}")
    public ResponseEntity<UserDTO> updateUser(@PathVariable Long userId, @RequestBody UserDTO userDTO) {
        try{
            // Convertimos DTO a entity
            User user = mapper.userDTOtoUser(userDTO);
            Optional<User> userOptionalDb = service.update(userId, user);
            if (userOptionalDb.isPresent()) {
                return ResponseEntity.status(HttpStatus.OK).body(mapper.userToUserDTO(userOptionalDb.get()));
            } else {
                System.out.println("No se encontró el user");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }
        }catch(NoSuchElementException e){
            e.printStackTrace();
            System.out.println("No se encontró el user: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        
    }

    // Eliminar usuario
    @DeleteMapping("/users/{userId}")
    public ResponseEntity<?> deleteUser(@PathVariable Long userId) {
        // Buscamos si el usuario existe
        Optional<User> user = service.findById(userId);
        if (user.isPresent()) {
            service.delete(userId);
            // Devolvemos código 204 (no content)
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } else {
            // Si no se elimina, devolvemos 404 not found
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

}
