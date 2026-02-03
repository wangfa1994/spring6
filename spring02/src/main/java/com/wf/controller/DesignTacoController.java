package com.wf.controller;

import com.wf.Ingredient;
import com.wf.Ingredient.Type;
import com.wf.Taco;
import com.wf.TacoOrder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Controller
@RequestMapping("/design")
@SessionAttributes("tacoOrder") //1.这表明在这个类中稍后放到模型里面的TacoOrder对象应该在会话中一直保持
public class DesignTacoController {


    // private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(DesignTacoController.class);

    @ModelAttribute  // 2. 被ModelAttribute修饰的方法，会在请求处理的之前被调用，
    public void addIngredientsToModel(Model model) {
        // 构建一个包含Ingredient的配料列表并将其放到模型中
        List<Ingredient> ingredients = Arrays.asList(
                new Ingredient("FLTO", "Flour Tortilla", Type.WRAP),
                new Ingredient("COTO", "Corn Tortilla", Type.WRAP),
                new Ingredient("GRBF", "Ground Beef", Type.PROTEIN),
                new Ingredient("CARN", "Carnitas", Type.PROTEIN),
                new Ingredient("TMTO", "Diced Tomatoes", Type.VEGGIES),
                new Ingredient("LETC", "Lettuce", Type.VEGGIES),
                new Ingredient("CHED", "Cheddar", Type.CHEESE),
                new Ingredient("JACK", "Monterrey Jack", Type.CHEESE),
                new Ingredient("SLSA", "Salsa", Type.SAUCE),
                new Ingredient("SRCR", "Sour Cream", Type.SAUCE)
        );
        Type[] types = Ingredient.Type.values();
        for (Type type : types){
            model.addAttribute(type.toString().toLowerCase(), filterByType(ingredients, type));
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
                              @ModelAttribute TacoOrder tacoOrder){ // 5. 被@ModelAttribute标记的对象，表示要使用模型中的对象，即通过 @ModelAttribute(name = "tacoOrder")标注的对象

        // 进行校验
        if(errors.hasErrors()){
            return "design"; // 如果存在错误还进行返回到页面
        }


        tacoOrder.addTaco(taco);
        log.info("Processing taco:{}", taco);
        return "redirect:/orders/current"; // 6.带重定向的跳转
    }
    /** 参数 Taco 的绑定
     * 关闭IngredientByIdConverter的类型转换，就无法转换，因为 Taco对象以List<Ingredient>的形式表示一个配料的列表，那么这里是不是存在不匹配的情况呢？
     * 像["FLTO", "GRBF", "LETC"]这样的文本列表该如何绑定到一个Ingredient对象的列表上呢？要知道，Ingredient是一个更丰富的类型，不仅包括ID，还包括一个描述性的名字和配料类型。
     * 这就是转换器（converter）的用武之地了。转换器是实现了Spring的Converter接口并实现了convert()方法的类，该方法会接收一个值并将其转换成另外一个值
     */





}
