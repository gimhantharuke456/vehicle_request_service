package com.vehicle_request_service.dto;

import java.time.LocalDateTime;

public class VehicleRequestResponse {

    private Long id;
    private String vehicleType;
    private String status;
    private LocalDateTime needDate;
    private Integer numberOfDays;
    private Boolean withDriver;
    private String contactEmail;
    private String contactNumber;
    private String additionalNote;
    private CabCompanyResponse cabCompany;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public VehicleRequestResponse() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getNeedDate() {
        return needDate;
    }

    public void setNeedDate(LocalDateTime needDate) {
        this.needDate = needDate;
    }

    public Integer getNumberOfDays() {
        return numberOfDays;
    }

    public void setNumberOfDays(Integer numberOfDays) {
        this.numberOfDays = numberOfDays;
    }

    public Boolean getWithDriver() {
        return withDriver;
    }

    public void setWithDriver(Boolean withDriver) {
        this.withDriver = withDriver;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getAdditionalNote() {
        return additionalNote;
    }

    public void setAdditionalNote(String additionalNote) {
        this.additionalNote = additionalNote;
    }

    public CabCompanyResponse getCabCompany() {
        return cabCompany;
    }

    public void setCabCompany(CabCompanyResponse cabCompany) {
        this.cabCompany = cabCompany;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
