package com.wf.controller;

import com.wf.TacoOrder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;

import javax.validation.Valid;

@Slf4j
@Controller
@RequestMapping("/orders")
@SessionAttributes("tacoOrder") //设置了sessionAttributes,设置session级别的属性拿过来
public class OrderController{
    @GetMapping("/current")
    public String orderForm(){
        System.out.println();
        return "orderForm";
    }




    /*@PostMapping
    public String processOrder(TacoOrder order,
                               SessionStatus sessionStatus){
        log.info("Order submitted:{}", order);
        sessionStatus.setComplete(); // 1. 当用户创建第一个taco时，TacoOrder对象会被初始创建并放入到会话中，通过调用setComplete方法，来确保会话被清理掉，从而为用户在下次创建taco时为新的订单做好准备。
        return "redirect:/";
    }*/
    @PostMapping
    public String processOrder(@Valid TacoOrder order, Errors errors,
                               SessionStatus sessionStatus){
        if (errors.hasErrors()){ // 第二个地址信息不填写的话，还会直接回到orderForm，这个页面已经做了检验的适配
            return "orderForm";
        }
        log.info("Order submitted:{}", order);
        sessionStatus.setComplete();
        return "redirect:/";
    }
}
