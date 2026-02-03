package com.wf.a03.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class HomeController{

    // 1. 这种只做视图返回的，可以通过配置视图控制器直接进行处理，而不需要编写对应的Controller代码，和 WebConfig中的addViewControllers方法添加的效果一致
    // 没有配置home，却也可以转发到home页面
    @GetMapping("/")
    public String home(){
        return "home";
    }
}
