package com.example.EmployeeManagementSystem.model;

import jakarta.persistence.*;



@Entity
@Table(name = "employees")
public class Employee {
    @Id
    private int id;
    @Column(name = "first_name",nullable = false)
    private String firstname;
    @Column(name ="last_name")
    private String lastname;
    @Column(name = "email",nullable = false)
    private String email;
    private  String city;


    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }


    public Employee(int id, String firstname, String lastname, String email, String city) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.email = email;
        this.city = city;
    }


    public Employee() {
    }



    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFirstname() {
        return firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public String getEmail() {
        return email;
    }
}
