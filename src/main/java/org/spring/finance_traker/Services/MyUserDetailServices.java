package org.spring.finance_traker.Services;

import org.spring.finance_traker.Model.User;
import org.spring.finance_traker.Model.UserPrincipal;
import org.spring.finance_traker.Repository.UserRepo;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailServices implements UserDetailsService {

    private final UserRepo userRepo;

    public MyUserDetailServices(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
            User user= userRepo.findByEmail(email);
            if(user==null){
                throw new UsernameNotFoundException("User not found: "+email);
            }
            return new UserPrincipal(user);

        }


}
