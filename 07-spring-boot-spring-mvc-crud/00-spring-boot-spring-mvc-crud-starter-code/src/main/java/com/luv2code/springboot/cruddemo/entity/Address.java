package com.luv2code.springboot.cruddemo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Address {

    @Id
    private int id;

    private int pincode;

    private String city;

    private String country;

    private String location;
}
