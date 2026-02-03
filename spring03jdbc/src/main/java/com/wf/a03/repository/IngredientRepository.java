package com.wf.a03.repository;

import com.wf.a03.Ingredient;

import java.util.List;
import java.util.Optional;


// 定义JDBC存储库   仓储 Repository
public interface IngredientRepository {

    // 查询所有的配料信息，将它们放到一个Ingredient对象的集合中
    List<Ingredient> findAll();

    // 根据id，查询单个Ingredient
    Optional<Ingredient> findById(String id);

    // 保存Ingredient对象
    Ingredient save(Ingredient ingredient);

}
