package org.spring.finance_traker.Repository;

import jakarta.validation.constraints.NotBlank;
import org.spring.finance_traker.Model.Category;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepo extends MongoRepository<Category, String> {

    boolean existsByName(String name);

    Category findByName(@NotBlank String name);
}
