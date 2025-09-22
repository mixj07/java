package com.joysistvi.petadoption.repository;

import java.sql.Date;

public class AdoptionRequest {
    private int adoptionRequestId;
    private int petId;
    private int adopterId;
    private Date requestDate;
    private String status;
    private Date approvalDate;
    private String remarks;
    private Integer userId;

    public int getAdoptionRequestId() { return adoptionRequestId; }
    public void setAdoptionRequestId(int adoptionRequestId) { this.adoptionRequestId = adoptionRequestId; }
    public int getPetId() { return petId; }
    public void setPetId(int petId) { this.petId = petId; }
    public int getAdopterId() { return adopterId; }
    public void setAdopterId(int adopterId) { this.adopterId = adopterId; }
    public Date getRequestDate() { return requestDate; }
    public void setRequestDate(Date requestDate) { this.requestDate = requestDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Date getApprovalDate() { return approvalDate; }
    public void setApprovalDate(Date approvalDate) { this.approvalDate = approvalDate; }
    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
}
