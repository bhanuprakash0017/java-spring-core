package com.loose.coupling;


import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class LooseCouplingExample {
    public static void main(String[] args) {

        ApplicationContext context=new ClassPathXmlApplicationContext("looseCouplingConstructorInjection.xml");

       UserManager userManager=(UserManager) context.getBean("userManagerDataBase");
        System.out.println(userManager.getUserInfo());

        UserManager userManager1=(UserManager) context.getBean("userManagerMongo");
        System.out.println(userManager1.getUserInfo());
    }
}
