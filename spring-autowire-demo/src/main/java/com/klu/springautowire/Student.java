package com.klu.springautowire;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {

    private int id;
    private String name;
    private String gender;

    @Autowired
    private Certification certification;

    public Student() {
        this.id = 101;
        this.name = "Luna";
        this.gender = "Female";
    }

    public void display() {

        System.out.println("Student Id: " + id);
        System.out.println("Name: " + name);
        System.out.println("Gender: " + gender);

        certification.displayCertification();
    }
}