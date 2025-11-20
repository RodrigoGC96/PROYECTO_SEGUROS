package com.rodrigo.springboot.project.services;

import java.util.Optional;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.rodrigo.springboot.project.entities.User;
import com.rodrigo.springboot.project.repositories.UserRepository;

@Service
public class UserInfoService implements UserDetailsService{


    private final UserRepository repository;
    private final PasswordEncoder encoder;

    public UserInfoService(UserRepository repository, PasswordEncoder encoder){
        this.repository = repository;
        this.encoder = encoder;
    }


    /*
     * Método para cargar detalles de usuario por username (email)
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User> user = repository.findByEmail(username);

        if(user.isEmpty()) {
            throw new UsernameNotFoundException("No existe el usuario con este email: " + username);
        }

        //Convertimos User a UserInfoDetails (solo nos interesa email y password))
        return new UserInfoDetails(user.get());


    }

    //Registrar usuario
    public String addUser(User user) {
        //Encriptamo password antes de guardar
        user.setUserPassword(encoder.encode(user.getUserPassword()));
        repository.save(user);
        return "Usuario registrado correctamente";
    }



}
