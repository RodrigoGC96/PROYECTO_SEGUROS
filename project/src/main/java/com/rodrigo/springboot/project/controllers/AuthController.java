package com.rodrigo.springboot.project.controllers;

import org.springframework.security.core.Authentication;

import java.util.Optional;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rodrigo.springboot.project.entities.AuthRequest;
import com.rodrigo.springboot.project.entities.User;
import com.rodrigo.springboot.project.repositories.UserRepository;
import com.rodrigo.springboot.project.services.JwtService;
/* import com.rodrigo.springboot.project.services.UserInfoService; */

import org.springframework.web.bind.annotation.RequestBody;
import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {
    
    private final AuthenticationManager authManager;
    private final JwtService jwtService;
    private final UserRepository userRepository;
    /* private final UserInfoService service; */

    @GetMapping("/public")
    public String publicEndpoint() {
        return "Bienvenido. Esta vista es pública y no necesitas autenticarte";
    }

    @GetMapping("/private")
    public String privateEndpoint() {
        return "Bienvenido. Si ves este mensaje es porque estás autenticado";
    }

    @PostMapping("/login")
    public String authenticateAndGetToken(@RequestBody AuthRequest request){

        Authentication authentication = authManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                request.getEmail(), 
                request.getPassword())
        );

        if(!authentication.isAuthenticated()){
            throw new UsernameNotFoundException("Contraseña o email incorrectos");
        }

        //Buscamos usuario en la BD por email
        Optional<User> userOptional = userRepository.findByEmail(request.getEmail());
        User user = userOptional.orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado") );

        //Generamos token usando el usuario completo (email + rol)
        return jwtService.generateToken(user);

    }


}
