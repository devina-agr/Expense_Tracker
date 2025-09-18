package org.spring.finance_traker.Controller;

import org.spring.finance_traker.Model.Roles;
import org.spring.finance_traker.Model.User;
import org.spring.finance_traker.Model.UserPrincipal;
import org.spring.finance_traker.Services.UserServices;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.web.authentication.switchuser.SwitchUserGrantedAuthority;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/users")
public class UserController {

        private final UserServices userServices;
        private final UserPrincipal userPrincipal;
        private final User user;

        public UserController(UserServices userServices, UserPrincipal userPrincipal, User user) {
                this.userServices = userServices;
                this.userPrincipal = userPrincipal;
                this.user = user;
        }

        @GetMapping
        @PreAuthorize("hasRole('ADMIN')")
        public ResponseEntity<List<User>> getAllUsers(){
                return ResponseEntity.ok(userServices.getAllUsers());
        }

        @GetMapping("/me")
        @PreAuthorize("hasAnyRole('ADMIN','USER')")
        public ResponseEntity<User> getUser(@AuthenticationPrincipal UserPrincipal userPrincipal){
                return ResponseEntity.ok(userServices.getUser(userPrincipal.getUser().getId()));
        }

        @PutMapping("/{id}")
        @PreAuthorize("hasAnyRole('USER','ADMIN')")
        public ResponseEntity<User> updateUser(@PathVariable String id, @RequestBody User user, @AuthenticationPrincipal UserPrincipal userPrincipal){

                User exsistingUser= userServices.getUserById(id);

                if(exsistingUser==null){
                        return ResponseEntity.notFound().build();
                }

                else if(userPrincipal.getUser().getId().equals(id)){

                        exsistingUser.setName(user.getName());
                        exsistingUser.setEmail(user.getEmail());
                        return ResponseEntity.ok(userServices.updateUser(exsistingUser));
                }
                else{
                        return ResponseEntity.status(403).build();
                }
        }

        @PutMapping("/change-password")
        @PreAuthorize("hasAnyRole('ADMIN','USER')")
        public ResponseEntity<User> changePassword(@AuthenticationPrincipal UserPrincipal userPrincipal, @RequestParam String password){

                return ResponseEntity.ok(userServices.changePassword(userPrincipal.getUser() ,password));
        }


        @DeleteMapping("/{id}")
        @PreAuthorize("hasAnyRole('ADMIN','USER')")
        public ResponseEntity<?> deleteUser(@AuthenticationPrincipal UserPrincipal userPrincipal, @PathVariable String id){
                User user=userServices.getUserById(id);
                if(user==null){
                        return ResponseEntity.notFound().build();
                }
                if(userPrincipal.getUser().getId().equals(id) || userPrincipal.getAuthorities().stream().anyMatch(a->a.getAuthority().equals("ROLE_ADMIN"))){
                       userServices.deleteUser(user);
                       return ResponseEntity.ok("User deleted successfully!");
                }
                else{
                        return ResponseEntity.status(403).body("Access Denied");
                }
        }

        @PutMapping("/{id}/admin")
        @PreAuthorize("hasRole('ADMIN')")
        public ResponseEntity<User> adminControl(@PathVariable String id, @RequestParam String newRole){

                User user= userServices.getUserById(id);
                if(user==null){
                        return ResponseEntity.notFound().build();
                }
                if(newRole!=null && !newRole.isEmpty()){

                        try{
                                Roles roleEnum= Roles.valueOf("ROLE_"+newRole.toUpperCase());
                                user.setRoles(new HashSet<>(Set.of(roleEnum)));

                        }
                         catch(IllegalArgumentException e){
                                return ResponseEntity.badRequest().build();
                        }
                }
                return ResponseEntity.ok(userServices.changeRole(user));
        }

        

}
