package com.my.portfolio.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "skill")
public class Skill {

    // mapping field to the database
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    private String name;

    // adding constructors
    public Skill(){}

    public Skill(String name) {
        this.name = name;
    }

    // adding getter and setter

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
