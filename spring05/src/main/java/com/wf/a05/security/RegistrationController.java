package com.wf.a05.security;
import com.wf.a05.data.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

//@Controller
//@RequestMapping("/register")
public class RegistrationController {
  
  private UserRepository userRepo;
  private PasswordEncoder passwordEncoder;

  public RegistrationController(
      UserRepository userRepo, PasswordEncoder passwordEncoder) {
    this.userRepo = userRepo;
    this.passwordEncoder = passwordEncoder;
  }

  // 对“/register”的GET请求会由registerForm()方法来处理，这个方法只是简单地返回一个逻辑视图名registration
  @GetMapping
  public String registerForm() {
    return "registration";
  }

  // 对“/register”的 HTTPS POST请求
  @PostMapping
  public String processRegistration(RegistrationForm form) {

    userRepo.save(form.toUser(passwordEncoder)); // 注册用户的时候，进行我们的密码密码转换器使用
    return "redirect:/login";
  }

}
