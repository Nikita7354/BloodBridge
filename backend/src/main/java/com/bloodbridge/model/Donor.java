package com.bloodbridge.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Entity
@Table(name = "donors")
public class Donor {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank @Size(max = 100) private String fullName;
    @Email @NotBlank @Column(unique = true) private String email;
    @NotBlank private String phone;
    @NotBlank private String bloodGroup;
    @NotBlank private String city;
    private boolean available = true;
    // Used for the whole-blood donation interval estimate. Medical screening is still required.
    private String gender;
    private LocalDate lastDonationDate;
    private LocalDateTime createdAt = LocalDateTime.now();

    public Donor() {}
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getFullName(){return fullName;} public void setFullName(String v){this.fullName=v;}
    public String getEmail(){return email;} public void setEmail(String v){this.email=v;}
    public String getPhone(){return phone;} public void setPhone(String v){this.phone=v;}
    public String getBloodGroup(){return bloodGroup;} public void setBloodGroup(String v){this.bloodGroup=v;}
    public String getCity(){return city;} public void setCity(String v){this.city=v;}
    public boolean isAvailable(){return available;} public void setAvailable(boolean v){this.available=v;}
    public String getGender(){return gender;} public void setGender(String v){this.gender=v;}
    public LocalDate getLastDonationDate(){return lastDonationDate;} public void setLastDonationDate(LocalDate v){this.lastDonationDate=v;}
    public LocalDate getNextEligibleDate(){
        if (lastDonationDate == null || gender == null) return null;
        int intervalDays = "female".equalsIgnoreCase(gender) ? 120 : "male".equalsIgnoreCase(gender) ? 90 : 0;
        return intervalDays == 0 ? null : lastDonationDate.plusDays(intervalDays);
    }
    public String getEligibilityStatus(){
        if (lastDonationDate == null) return "SCREENING_REQUIRED";
        LocalDate next = getNextEligibleDate();
        if (next == null) return "SCREENING_REQUIRED";
        return LocalDate.now().isBefore(next) ? "WAITING_PERIOD" : "INTERVAL_COMPLETED_SCREENING_REQUIRED";
    }
    public long getDaysUntilEligible(){
        LocalDate next = getNextEligibleDate();
        return next == null || !LocalDate.now().isBefore(next) ? 0 : ChronoUnit.DAYS.between(LocalDate.now(), next);
    }
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){this.createdAt=v;}
}
