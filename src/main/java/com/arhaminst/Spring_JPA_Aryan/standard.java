package com.arhaminst.Spring_JPA_Aryan;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class standard {

    @Id
    private int std;

   // @OneToMany
   // private ArrayList<student> studentList;
    //private String division;

}

/*

    std=1
    division=A
    std=1
    division=B

    @OneToMany
    @ManyToOne
    @OneToOne
    @ManytoMany




 */