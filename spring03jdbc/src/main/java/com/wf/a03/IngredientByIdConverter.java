package com.wf.a03;

import com.wf.a03.repository.IngredientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import java.util.Optional;


// 1. 注意Converter 是spring的 Convert  ，修改使用JDBC获取数据
@Component
public class IngredientByIdConverter implements Converter<String, Ingredient> {

    private IngredientRepository ingredientRepository;


    @Autowired
    public IngredientByIdConverter(IngredientRepository ingredientRepository) {
        this.ingredientRepository = ingredientRepository;
    }

    @Override
    public Ingredient convert(String id){
        Optional<Ingredient> byId = ingredientRepository.findById(id);

        return byId.orElse(null);
    }
}
