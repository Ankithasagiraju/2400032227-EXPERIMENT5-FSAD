package com.klu.springautowire;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringAutowireDemoApplication {

    public static void main(String[] args) {

        ApplicationContext context =
                SpringApplication.run(SpringAutowireDemoApplication.class, args);

        Student student = context.getBean(Student.class);
        student.display();
    }
}