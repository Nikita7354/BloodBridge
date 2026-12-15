package com.bloodbridge.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "blood_requests")
public class BloodRequest {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @NotBlank private String patientName;
    @NotBlank private String bloodGroup;
    @Min(1) @Max(20) private int units;
    @NotBlank private String hospital;
    @NotBlank private String city;
    @NotBlank private String contactPhone;
    @NotBlank private String urgency;
    private String status = "OPEN";
    private LocalDateTime createdAt = LocalDateTime.now();
    public BloodRequest() {}
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public String getPatientName(){return patientName;} public void setPatientName(String v){patientName=v;}
    public String getBloodGroup(){return bloodGroup;} public void setBloodGroup(String v){bloodGroup=v;}
    public int getUnits(){return units;} public void setUnits(int v){units=v;}
    public String getHospital(){return hospital;} public void setHospital(String v){hospital=v;}
    public String getCity(){return city;} public void setCity(String v){city=v;}
    public String getContactPhone(){return contactPhone;} public void setContactPhone(String v){contactPhone=v;}
    public String getUrgency(){return urgency;} public void setUrgency(String v){urgency=v;}
    public String getStatus(){return status;} public void setStatus(String v){status=v;}
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){createdAt=v;}
}
