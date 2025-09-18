package org.spring.finance_traker.DTO;

import org.spring.finance_traker.Model.Roles;

import java.util.Set;

public class AuthResponse {

    private String token;
    private String email;
    private Set<Roles> roles;

    public AuthResponse(String token, String email, Set<Roles> roles) {
        this.token=token;
        this.email=email;
        this.roles=roles;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Set<Roles> getRoles() {
        return roles;
    }

    public void setRoles(Set<Roles> roles) {
        this.roles = roles;
    }
}
