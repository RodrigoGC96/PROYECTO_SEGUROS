package com.rodrigo.springboot.project.services;

import java.util.List;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rodrigo.springboot.project.entities.User;
import com.rodrigo.springboot.project.repositories.UserRepository;

@Service
public class UserServiceJpa implements UserService{

    private UserRepository repository;
    //Inyectamos PasswordEncoder
    private final PasswordEncoder encoder;

    //Inyección por constructor
    public UserServiceJpa(UserRepository repository, PasswordEncoder encoder) {
        this.repository = repository;
        this.encoder = encoder;
    }

    //Recupera una lista de usuarios
    @Override
    @Transactional(readOnly = true)
    public List<User> findAll() {
        return (List<User>) repository.findAll();
    }


    //Recupera usuario por su id
    @Override
    @Transactional(readOnly = true)
    public Optional<User> findById(Long userId) {
        return repository.findById(userId); //Devuelve Optional
    }

    @Override
    @Transactional
    public Optional<User> save(User user) {
        //Encriptamos contraseña antes de guardarla
        user.setUserPassword(encoder.encode(user.getUserPassword()));
        return Optional.of(repository.save(user)); //Devuelve Optional
    }

    @Override
    @Transactional
    public Optional<User> update(Long userId, User user) {
        Optional<User> userOptional = repository.findById(userId);
        if(userOptional.isPresent()){
            //Si está presente, recuperamos User y le damos los valores del usuario recibido por parámetro
            User userDb = userOptional.get();
            userDb.setFirstName(user.getFirstName());
            userDb.setLastName(user.getLastName());
            userDb.setEmail(user.getEmail());
            //Si el usuario envia nueva contraseña, se encripta
            if(user.getUserPassword() != null && !user.getUserPassword().isBlank()){
                userDb.setUserPassword(encoder.encode(user.getUserPassword()));
            }
            userDb.setLastAccess(user.getLastAccess());

            //Devolvemos Optional
            return Optional.of(repository.save(userDb));
        }
        //Si no lo encuentra, devolverá un null
        return userOptional;
    }

    @Override
    @Transactional
    public void delete(Long userId) {
        Optional<User> userOptional = repository.findById(userId);
        userOptional.ifPresent(user -> {
            repository.delete(user);
        });
    }

}
