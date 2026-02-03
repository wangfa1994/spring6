package com.wf.a03;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//@SpringBootApplication(exclude = JdbcTemplateAutoConfiguration.class)
@SpringBootApplication
public class TacoCloudApplication03 {


    public static void main(String[] args) {
        SpringApplication.run(TacoCloudApplication03.class,args);
    }
}
