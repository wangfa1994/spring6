package com.wf.a03;

import lombok.Data;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
public class Taco{

    // 添加id
    private Long id;
    private Date createdAt = new Date();


    // 引入校验start之后，添加对应的校验规则
    @NotNull
    @Size(min = 1, message = "Name must be at least 1 characters long")
    private String name;

    // 管理到了
    @NotNull
    @Size(min = 1, message = "You must choose at least 1 ingredient")
    private List<IngredientRef> ingredients = new ArrayList<>();

    public void addIngredient(Ingredient taco) {
        this.ingredients.add(new IngredientRef(taco.getId()));
    }


}
