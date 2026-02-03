package com.wf;

import lombok.Data;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.List;

@Data
public class Taco{
    // 引入校验start之后，添加对应的校验规则
    @NotNull
    @Size(min = 1, message = "Name must be at least 1 characters long")
    private String name;
    @NotNull
    @Size(min = 1, message = "You must choose at least 1 ingredient")
    private List<Ingredient> ingredients;


}
