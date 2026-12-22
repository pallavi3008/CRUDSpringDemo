package com.jecrc.CRUDSpringDemo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Entity
public class Student {
    @Id
    private long id;
    private String name;
    private String email;
    private int age;
    private int rollNo;
    private String subject;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getsubject() {
        return subject;
    }

    public void setsubject(String subject) {
        subject = subject;
    }
}
