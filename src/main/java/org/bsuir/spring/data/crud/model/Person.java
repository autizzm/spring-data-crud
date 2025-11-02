package org.bsuir.spring.data.crud.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity(name="Person")
@Table(name="Person")
public class Person {
    @Id
    @Column(name="id")
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private int id;

    @Column(name="name")
    @NotEmpty(message="Name cannot be empty")
    @Size(min=5, max=100, message="name length must be between 5 and 100 characters")
    private String name;

    @Column(name="age")
    @Min(value=0, message="age cannot be less than zero")
    @Max(value=150, message="age cannot be greater than 150")
    private int age;

    @Column(name="email")
    @Email(message="incorrect email format")
    @Size(min=5, max=100, message="email length must be between 5 and 100 characters")
    private String email;

    public Person(){}

    public Person(int id, String name, int age, String email){
        this.id = id;
        this.name = name;
        this.age = age;
        this.email = email;
    }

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

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
