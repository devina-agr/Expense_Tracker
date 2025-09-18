package org.spring.finance_traker.Repository;

import org.spring.finance_traker.Model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends MongoRepository<User, String> {

    User getUserById(String id);

    boolean existsByEmail(String email);

    User findByEmail(String email);
}
