package com.interagriculture;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

/**
 * @author 10 2024/10/23
 */
@SpringBootApplication
@EnableWebMvc
@MapperScan(basePackages = {"com.interagriculture.mapper"})
@EnableAsync

public class InterAgricultureApplication {
    public static void main(String args[]){
        SpringApplication.run(InterAgricultureApplication.class);
    }
}
