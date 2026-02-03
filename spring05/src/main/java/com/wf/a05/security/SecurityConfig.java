package com.wf.a05.security;

import com.wf.a05.User;
import com.wf.a05.data.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

//@Configuration
public class SecurityConfig {
    // 定义密码转换器
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


    // 基于内存的获取用户信息   UserDetailsService  spring定义的用于获取UserDetails的接口规范，并进行了多种实现
 /* @Bean
  public UserDetailsService userDetailsService(PasswordEncoder encoder){
    List<UserDetails> usersList = new ArrayList<>();
    usersList.add(new User(
            "buzz", encoder.encode("password"),
            Arrays.asList(new SimpleGrantedAuthority("ROLE_USER"))));
    usersList.add(new User(
            "woody", encoder.encode("password"),
            Arrays.asList(new SimpleGrantedAuthority("ROLE_USER"))));
    return new InMemoryUserDetailsManager(usersList);
  }*/


    // 基于数据库的的获取用户信息, 并且我们的User实体类实现类 UserDetails 接口
    @Bean
    public UserDetailsService userDetailsService(UserRepository userRepo) {
        return username -> {
            User user = userRepo.findByUsername(username);
            if (user != null) {
                return user;
            }
            throw new UsernameNotFoundException("User '" + username + "' not found");
        };
    }


    /**
     * 用户在设计taco和提交订单之前，必须要经过认证。但是，主页、登录页和注册页应该对未认证的用户开放。
     * 为了配置这些安全性规则，我们需要声明一个SecurityFilterChain bean。
     *
     * 只有认证过的用户才能发起对“/design”和“/orders”的请求，而其他请求对所有用户均可用
     */

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
        return http
                .authorizeRequests()
                .antMatchers("/design", "/orders").hasRole("USER")
                .antMatchers("/", "/**").permitAll()
                .and()
                .build();
    }
}