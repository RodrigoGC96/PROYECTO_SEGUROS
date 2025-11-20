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
import org.springframework.web.bind.annotation.RestController;

import com.rodrigo.springboot.project.dto.PolicyDTO;
import com.rodrigo.springboot.project.entities.Policy;
import com.rodrigo.springboot.project.entities.User;
import com.rodrigo.springboot.project.mappers.PolicyMapper;
import com.rodrigo.springboot.project.services.PolicyService;
import com.rodrigo.springboot.project.services.UserService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
public class PolicyController {

    private PolicyService policyService;
    private PolicyMapper mapper;
    private UserService userService;

    public PolicyController(PolicyService policyService, PolicyMapper mapper, UserService userService) {
        this.policyService = policyService;
        this.mapper = mapper;
        this.userService = userService;
    }

    // Listar pólizas
    @GetMapping("/policies")
    public List<PolicyDTO> listPolicies() {
        List<PolicyDTO> policiesDTO = policyService.findAll()
                .stream().map(policy -> mapper.policyToPolicyDTO(policy))
                .collect(Collectors.toList());

        return policiesDTO;
    }

    // Mostrar póliza por su id (policy_number)
    @GetMapping("/policies/{policyNumber}")
    public ResponseEntity<?> showPolicyById(@PathVariable Long policyNumber) {

        PolicyDTO policyDTO = null;
        Optional<Policy> policyOptional = policyService.findById(policyNumber);

        try {

            if (policyOptional.isPresent()) {
                // Si está presente, convertimos DTO a entity y enviamos respuesta
                policyDTO = mapper.policyToPolicyDTO(policyOptional.get());
                return ResponseEntity.status(HttpStatus.OK).body(policyDTO);
            } else {
                System.out.println("No se encontró policy");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }

        } catch (NoSuchElementException e) {
            e.printStackTrace();
            System.out.println("No se encontró policy: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

    }

    // Insertar nueva póliza a usuario existente
    @PostMapping("/policies")
    public ResponseEntity<?> insertPolicy(@RequestBody PolicyDTO policyDTO) {

        // Evaluamos si ha ingresado valor para userId
        if (policyDTO.getUserId() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("El ID de usuario es obligatorio");
        }

        // Obtenemos User
        Optional<User> userOptional = userService.findById(policyDTO.getUserId());
        if (userOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se encuentra el usuario con ese ID");
        }

        // Convertimos DTO a entity
        Policy policy = mapper.policyDTOToPolicy(policyDTO);

        // Asociamos user
        policy.setUser(userOptional.get());

        Optional<Policy> policyOptional = policyService.save(policy);

        if (policyOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.CREATED).body(mapper.policyToPolicyDTO(policyOptional.get()));
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

    }

    // Actualizar póliza
    @PutMapping("/policies/{policyNumber}")
    public ResponseEntity<?> updatePolicy(@PathVariable Long policyNumber, @RequestBody PolicyDTO policyDTO) {
        try {

            // Evaluamos si ha ingresado user_id
            if (policyDTO.getUserId() == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("El ID de usuario es obligatorio");
            }

            // Obtenemos User
            Optional<User> userOptional = userService.findById(policyDTO.getUserId());
            if (userOptional.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se encuentra el usuario con ese ID");
            }

            // Convertimos DTO a entity
            Policy policy = mapper.policyDTOToPolicy(policyDTO);

            // Asociamos user
            policy.setUser(userOptional.get());

            Optional<Policy> policyOpitonal = policyService.update(policyNumber, policy);

            if (policyOpitonal.isPresent()) {
                //Guardamos policy en la lista (User)
                User user = userOptional.get();
                user.addPolicy(policy);
                //Enviamos respuesta
                return ResponseEntity.status(HttpStatus.OK).body(mapper.policyToPolicyDTO(policyOpitonal.get()));
            } else {
                System.out.println("No se actualizó la póliza");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }

        } catch (NoSuchElementException e) {
            e.printStackTrace();
            System.out.println("No se encontró el user: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }


    //Eliminamos póliza
    @DeleteMapping("/policies/{policyNumber}")
    public ResponseEntity<?> deletePolicy(@PathVariable Long policyNumber) {
        //Buscamos si la póliza existe
        Optional<Policy> policyOpitonal = policyService.findById(policyNumber);
        if(policyOpitonal.isPresent()){
            policyService.delete(policyNumber);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }else{
            //Si no se elimina, devolvemos 404
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se encuentra el usuario con ese ID");
        }
    }

}
