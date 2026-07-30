package com.finance.frauddetection;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class FrauddetectionApplication {

    public static void main(String[] args) {
        ApplicationContext context =  SpringApplication.run(FrauddetectionApplication.class, args);
        String[] beanNames = context.getBeanDefinitionNames();
        for(String beanName : beanNames){
            System.out.print(beanName);
        }
        System.out.print("Total Beans: " + beanNames.length);

    }

}
