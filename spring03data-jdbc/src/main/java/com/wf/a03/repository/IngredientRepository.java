package com.wf.a03.repository;

import com.wf.a03.Ingredient;
import org.springframework.data.repository.Repository;

import java.util.Optional;


// spring data jdbc 实现
public interface IngredientRepository extends Repository<Ingredient, String> {
    Iterable<Ingredient> findAll();
    Optional<Ingredient> findById(String id);
    Ingredient save(Ingredient ingredient);


}
