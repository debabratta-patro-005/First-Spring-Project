package com.kodnest.FirstSpringProject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class FirstSpringProjectApplication {

	public static void main(String[] args) {
        ApplicationContext ac = SpringApplication.run(FirstSpringProjectApplication.class, args);

        Student stu = ac.getBean(Student.class);

        System.out.println(stu);


	}

}
