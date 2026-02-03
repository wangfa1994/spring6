package com.wf.a03.controller;

import com.wf.a03.Ingredient;
import com.wf.a03.Ingredient.Type;
import com.wf.a03.Taco;
import com.wf.a03.TacoOrder;
import com.wf.a03.repository.IngredientRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Controller
@RequestMapping("/design")
@SessionAttributes("tacoOrder")
public class DesignTacoController {


    private final IngredientRepository ingredientRepo;
    @Autowired
    public DesignTacoController(IngredientRepository ingredientRepo){
        this.ingredientRepo = ingredientRepo;
    }

    @ModelAttribute
    public void addIngredientsToModel(Model model) {
         //修改 使用JDBC获取数据
        Iterable<Ingredient> ingredientRepoAll = ingredientRepo.findAll();
        Type[] types = Type.values();
        for (Type type : types){
            model.addAttribute(type.toString().toLowerCase(),
                    filterByType((List)ingredientRepoAll, type));
        }
    }

    @ModelAttribute(name = "tacoOrder") //
    public TacoOrder order(){
        return new TacoOrder();
    }
    @ModelAttribute(name = "taco")
    public Taco taco(){
        return new Taco();
    }


    //3.  http://127.0.0.1:8080/design  返回的是菜单列表
    @GetMapping
    public String showDesignForm(){
        return "design";
    }

    private Iterable<Ingredient> filterByType(
            List<Ingredient> ingredients, Type type){
        return ingredients.stream()
                .filter(x -> x.getType().equals(type))
                .collect(Collectors.toList());
    }




    //4.   http://127.0.0.1:8080/design  提交表单   //
    @PostMapping
    public String processTaco(@Valid Taco taco, Errors errors,
                              @ModelAttribute TacoOrder tacoOrder){

        // 进行校验
        if(errors.hasErrors()){
            return "design";
        }


        tacoOrder.addTaco(taco);
        log.info("Processing taco:{}", taco);
        return "redirect:/orders/current";
    }






}
