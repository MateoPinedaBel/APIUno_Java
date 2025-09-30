package com.example.APIuno.models;
import java.util.Random;

public class Jugador {

    private static final Random RANDOM = new Random();

    // Definition of Attributes

    private Integer id;
    private Integer hoursPlayed;
    private String classification;
    private String description;
    private String profilePicture;

    // Getters and Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getHoursPlayed() {
        return hoursPlayed;
    }

    public void setHoursPlayed(Integer hoursPlayed) {
        this.hoursPlayed = hoursPlayed;
    }

    public String getClassification() {
        return classification;
    }

    public void setClassification(String classification) {
        this.classification = classification;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getProfilePicture() {
        return profilePicture;
    }

    public void setProfilePicture(String profilePicture) {
        this.profilePicture = profilePicture;
    }

    // Constructors

    public Jugador() {
        this.id = RANDOM.nextInt(10000);
    }

    public Jugador(Integer hoursPlayed) {
        this.id = RANDOM.nextInt(10000);
        this.hoursPlayed = hoursPlayed;
    }

    public Jugador(Integer hoursPlayed, String classification) {
        this.id = RANDOM.nextInt(10000);
        this.hoursPlayed = hoursPlayed;
        this.classification = classification;
    }

    public Jugador(Integer hoursPlayed, String classification, String description) {
        this.id = RANDOM.nextInt(10000);
        this.hoursPlayed = hoursPlayed;
    }

    public Jugador(Integer hoursPlayed, String classification, String description, String profilePicture) {
        this.id = RANDOM.nextInt(10000);
        this.hoursPlayed = hoursPlayed;
        this.classification = classification;
        this.description = description;
        this.profilePicture = profilePicture;
    }
}
