package com.wf.a05.data;

import com.wf.a05.Ingredient;
import org.springframework.data.repository.CrudRepository;


public interface IngredientRepository 
         extends CrudRepository<Ingredient, String> {
  
}
