package com.wf.a03;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//@SpringBootApplication(exclude = JdbcTemplateAutoConfiguration.class)
@SpringBootApplication
public class TacoCloudApplication03DataJdbc {


    public static void main(String[] args) {
        SpringApplication.run(TacoCloudApplication03DataJdbc.class,args);
    }
}
