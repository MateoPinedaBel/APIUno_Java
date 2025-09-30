package com.example.APIuno.models;
import java.util.Random;
import com.example.APIuno.models.Usuario;

public class Administrador {
    private static final Random RANDOM = new Random();

    // Definition of Attributes

    private Integer id;
    private String position;
    private Integer experience;
    private String specialty;

    // Getters and Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public Integer getExperience() {
        return experience;
    }

    public void setExperience(Integer experience) {
        this.experience = experience;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    // Constructors

    public Administrador() {
        this.id = RANDOM.nextInt(10000);
    }

    public Administrador(String position) {
        this.id = RANDOM.nextInt(10000);
        this.position = position;
    }

    public Administrador(String position, Integer experience) {
        this.id = RANDOM.nextInt(10000);
        this.position = position;
        this.experience = experience;
    }

    public Administrador(String position, Integer experience, String specialty) {
        this.id = RANDOM.nextInt(10000);
        this.position = position;
        this.experience = experience;
        this.specialty = specialty;
    }
}
