package com.example.springConfigurations.entity;



//so this student will simply gets converted into a database table and the fields will be converted into columns of that table. This is done by using @Entity annotation. This is a JPA annotation which is used to mark a class as an entity bean, so it must have a no-arg constructor, a primary key, and be non-final. The @Entity annotation is applied to the entity class name. The name of the entity can be specified explicitly using the name attribute of the @Entity annotation. If no name is specified, the default value is the name of the class.

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity     //this annotation is managed by JPA nnot managed by ioc because it dont has @Componenet annotation and it is used to mark a class as an entity bean. It is applied to the entity class name. The name of the entity can be specified explicitly using the name attribute of the @Entity annotation. If no name is specified, the default value is the name of the class.
public class Student {
    @Id
    private Long id;
    private String name;
    private int age;
    private String email;
    private int rollNo;
    private String subject;

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
