package org.spring.finance_traker.Controller;

import jakarta.validation.Valid;
import org.spring.finance_traker.DTO.AdminRegisterRequest;
import org.spring.finance_traker.DTO.AuthRequest;
import org.spring.finance_traker.DTO.AuthResponse;
import org.spring.finance_traker.DTO.RegisterRequest;
import org.spring.finance_traker.Model.User;
import org.spring.finance_traker.Services.AuthServices;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthServices authServices;

    public AuthController(AuthServices authServices) {
        this.authServices = authServices;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest registerRequest){
            return ResponseEntity.ok(authServices.register(registerRequest));
    }

    @PostMapping("/admin/register")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<AuthResponse> registerByAdmin(@Valid @RequestBody AdminRegisterRequest adminRegisterRequest){
        return ResponseEntity.ok(authServices.registerByAdmin(adminRegisterRequest));
    }


    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody AuthRequest authRequest){
        return ResponseEntity.ok(authServices.login(authRequest));
    }

}
