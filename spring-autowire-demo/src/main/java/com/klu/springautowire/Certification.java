package com.klu.springautowire;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private int id;
    private String name;
    private String dateOfCompletion;

    public Certification() {
        this.id = 1;
        this.name = "Spring Certification";
        this.dateOfCompletion = "20-02-2026";
    }

    public void displayCertification() {
        System.out.println("Certification Id: " + id);
        System.out.println("Certification Name: " + name);
        System.out.println("Completion Date: " + dateOfCompletion);
    }
}