package net.mohamed.ioc.controller;

import net.mohamed.ioc.service.UserService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class UserControllerImplAnno {

    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext("net.mohamed.ioc.dao", "net.mohamed.ioc.service");

        UserService service = (UserService) context.getBean("service");
        System.out.println(service.calcul());
    }
}
