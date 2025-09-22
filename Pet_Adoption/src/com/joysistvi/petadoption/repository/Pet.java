package com.joysistvi.petadoption.repository;

import java.sql.Date;

public class Pet {
    private int petId;
    private int petOwnerId;
    private String petName;
    private int petTypeId;
    private String description;
    private int age;
    private String gender;
    private String healthStatus;
    private String uploadHealthHistory;
    private String vaccinationStatus;
    private String proofOfVaccination;
    private String adoptionStatus;
    private Date dateRegistered;

    public int getPetId() { return petId; }
    public void setPetId(int petId) { this.petId = petId; }
    public int getPetOwnerId() { return petOwnerId; }
    public void setPetOwnerId(int petOwnerId) { this.petOwnerId = petOwnerId; }
    public String getPetName() { return petName; }
    public void setPetName(String petName) { this.petName = petName; }
    public int getPetTypeId() { return petTypeId; }
    public void setPetTypeId(int petTypeId) { this.petTypeId = petTypeId; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getHealthStatus() { return healthStatus; }
    public void setHealthStatus(String healthStatus) { this.healthStatus = healthStatus; }
    public String getUploadHealthHistory() { return uploadHealthHistory; }
    public void setUploadHealthHistory(String uploadHealthHistory) { this.uploadHealthHistory = uploadHealthHistory; }
    public String getVaccinationStatus() { return vaccinationStatus; }
    public void setVaccinationStatus(String vaccinationStatus) { this.vaccinationStatus = vaccinationStatus; }
    public String getProofOfVaccination() { return proofOfVaccination; }
    public void setProofOfVaccination(String proofOfVaccination) { this.proofOfVaccination = proofOfVaccination; }
    public String getAdoptionStatus() { return adoptionStatus; }
    public void setAdoptionStatus(String adoptionStatus) { this.adoptionStatus = adoptionStatus; }
    public Date getDateRegistered() { return dateRegistered; }
    public void setDateRegistered(Date dateRegistered) { this.dateRegistered = dateRegistered; }
}