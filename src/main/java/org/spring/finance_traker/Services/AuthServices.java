package org.spring.finance_traker.Services;

import jakarta.validation.Valid;
import org.spring.finance_traker.DTO.AdminRegisterRequest;
import org.spring.finance_traker.DTO.AuthRequest;
import org.spring.finance_traker.DTO.AuthResponse;
import org.spring.finance_traker.DTO.RegisterRequest;
import org.spring.finance_traker.Model.Roles;
import org.spring.finance_traker.Model.User;
import org.spring.finance_traker.Repository.UserRepo;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Set;

@Service
public class AuthServices {
    private final UserRepo userRepo;
    private final JwtServices jwtServices;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public AuthServices(UserRepo userRepo, JwtServices jwtServices, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager) {
        this.userRepo = userRepo;
        this.jwtServices = jwtServices;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager=authenticationManager;
    }

    public AuthResponse register(@Valid RegisterRequest registerRequest) {

        if(userRepo.existsByEmail(registerRequest.getEmail())){
            throw new RuntimeException("User with this email already exists!");
        }
        User user1=new User();
        user1.setEmail(registerRequest.getEmail());
        user1.setName(registerRequest.getFullName());
        user1.setRoles(Set.of(Roles.ROLE_USER));
        user1.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        userRepo.save(user1);
        String token=jwtServices.generateToken(user1.getEmail(),user1.getRoles());
        return new AuthResponse(token, user1.getEmail(), user1.getRoles());
    }

    public AuthResponse login(AuthRequest authRequest) {

        try{
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authRequest.getEmail(), authRequest.getPassword()));
        }
        catch (Exception e){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password");
        }

        User user=userRepo.findByEmail(authRequest.getEmail());
        if(user==null){
            throw new  ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password!");
        }
//        if(!passwordEncoder.matches(authRequest.getPassword(), user.getPassword())){
//            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password!");
//        }
        String token =  jwtServices.generateToken(user.getEmail(), user.getRoles());

        return new AuthResponse(token, user.getEmail(),user.getRoles());

    }

    public AuthResponse registerByAdmin(@Valid AdminRegisterRequest adminRegisterRequest) {
            User user=new User();
            if(userRepo.existsByEmail(user.getEmail())){
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "User with this email already exists!");
            }
            user.setName(adminRegisterRequest.getFullName());
            user.setEmail(adminRegisterRequest.getEmail());
            user.setPassword(passwordEncoder.encode(adminRegisterRequest.getPassword()));
            user.setRoles(Set.of(adminRegisterRequest.getRole()));
            userRepo.save(user);

            String token=jwtServices.generateToken(user.getEmail(), user.getRoles());
            return new AuthResponse(token, user.getEmail(), user.getRoles());


    }
}
