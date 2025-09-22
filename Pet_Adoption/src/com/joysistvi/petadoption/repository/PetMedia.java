package com.joysistvi.petadoption.repository;

public class PetMedia {
    private int petMediaId;
    private int petId;
    private String petMediaName;
    private String petMediaUrl;

    public int getPetMediaId() { return petMediaId; }
    public void setPetMediaId(int petMediaId) { this.petMediaId = petMediaId; }
    public int getPetId() { return petId; }
    public void setPetId(int petId) { this.petId = petId; }
    public String getPetMediaName() { return petMediaName; }
    public void setPetMediaName(String petMediaName) { this.petMediaName = petMediaName; }
    public String getPetMediaUrl() { return petMediaUrl; }
    public void setPetMediaUrl(String petMediaUrl) { this.petMediaUrl = petMediaUrl; }
}
