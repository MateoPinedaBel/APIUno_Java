package com.example.APIuno.models;

import java.time.LocalDate;
import java.util.Random;


public class Usuario {

    private static final Random RANDOM = new Random();

    // Definition of Attributes

    private Integer id;
    private String name;
    private LocalDate birthDate;
    private String email;
    private String password;
    private String country;
    private String region;

    // Getters and Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    // Constructors

    public Usuario() {
        this.id = RANDOM.nextInt(10000);
    }

    public Usuario(String name) {
        this.id = RANDOM.nextInt(10000);
        this.name = name;
    }

    public Usuario(String name, LocalDate birthDate) {
        this.id = RANDOM.nextInt(10000);
        this.name = name;
        this.birthDate = birthDate;
    }

    public Usuario(String name, LocalDate birthDate, String email) {
        this.id = RANDOM.nextInt(10000);
        this.name = name;
        this.birthDate = birthDate;
        this.email = email;
    }

    public Usuario(String name, LocalDate birthDate, String email, String password) {
        this.id = RANDOM.nextInt(10000);
        this.name = name;
        this.birthDate = birthDate;
        this.email = email;
        this.password = password;
    }

    public Usuario(String name, LocalDate birthDate, String email, String password, String country) {
        this.id = RANDOM.nextInt(10000);
        this.name = name;
        this.birthDate = birthDate;
        this.email = email;
        this.password = password;
        this.country = country;
    }

    public Usuario(String name, LocalDate birthDate, String email, String password, String country, String region) {
        this.id = RANDOM.nextInt(10000);
        this.name = name;
        this.birthDate = birthDate;
        this.email = email;
        this.password = password;
        this.country = country;
        this.region = region;
    }


}
