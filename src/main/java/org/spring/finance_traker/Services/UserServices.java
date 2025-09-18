package org.spring.finance_traker.Services;

import org.spring.finance_traker.Model.User;
import org.spring.finance_traker.Repository.UserRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServices {
    private final UserRepo userRepo;

    public UserServices(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    public List<User> getAllUsers() {
       return userRepo.findAll();
    }

    public User getUser(String id) {
        return userRepo.getUserById(id);
    }

    public User getUserById(String id) {
        return userRepo.getUserById(id);
    }

    public User updateUser(User user) {
        return userRepo.save(user);
    }

    public User changePassword(User user, String password) {
        user.setPassword(password);
        return userRepo.save(user);
    }

    public void deleteUser(User user) {
        userRepo.delete(user);
    }

    public User changeRole(User user) {
        return userRepo.save(user);
    }
}
