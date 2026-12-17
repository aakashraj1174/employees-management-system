package com.company.ems.controller;


import com.company.ems.dto.auth.AuthResponseDTO;
import com.company.ems.dto.auth.LoginRequestDTO;
import com.company.ems.entity.Employee;
import com.company.ems.repository.EmployeeRepository;
import com.company.ems.security.JWTUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final EmployeeRepository employeeRepository;
    private final JWTUtil jwtUtil;



    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO>login(@Valid @RequestBody LoginRequestDTO loginRequestDto){
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDto.getEmail(), loginRequestDto.getPassword()));

        Employee employee = employeeRepository.findByEmail(loginRequestDto.getEmail()).orElseThrow();
        String Token = jwtUtil.generateToken(employee.getEmail(), employee.getRole().getName());

        return ResponseEntity.ok(new AuthResponseDTO(Token));
    }
}
