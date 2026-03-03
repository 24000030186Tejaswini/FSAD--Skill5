package com.klu.skill5;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {

        ApplicationContext ctx =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        Student s = ctx.getBean(Student.class);

        System.out.println("----- Student Details -----");
        System.out.println("ID     : " + s.getId());
        System.out.println("Name   : " + s.getName());
        System.out.println("Gender : " + s.getGender());

        System.out.println("----- Certification Details -----");
        System.out.println("Cert ID   : " + s.getCertification().getId());
        System.out.println("Cert Name : " + s.getCertification().getName());
        System.out.println("Date      : " + s.getCertification().getDateOfCompletion());
    }
}
