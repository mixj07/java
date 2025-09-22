package com.joysistvi.petadoption.repository;

import java.sql.Date;

public class Adoption {
    private int adoptionId;
    private int petId;
    private int adopterId;
    private Date adoptionDate;
    private String uploadAdoptionDocument;
    private String remarks;
    private Integer userId;

    public int getAdoptionId() { return adoptionId; }
    public void setAdoptionId(int adoptionId) { this.adoptionId = adoptionId; }
    public int getPetId() { return petId; }
    public void setPetId(int petId) { this.petId = petId; }
    public int getAdopterId() { return adopterId; }
    public void setAdopterId(int adopterId) { this.adopterId = adopterId; }
    public Date getAdoptionDate() { return adoptionDate; }
    public void setAdoptionDate(Date adoptionDate) { this.adoptionDate = adoptionDate; }
    public String getUploadAdoptionDocument() { return uploadAdoptionDocument; }
    public void setUploadAdoptionDocument(String uploadAdoptionDocument) { this.uploadAdoptionDocument = uploadAdoptionDocument; }
    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
}