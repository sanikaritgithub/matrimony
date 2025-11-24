package com.example.matrimony.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Schema(description = "Profile Data Transfer Object")
public class ProfileDTO {

    @NotBlank(message = "Profile For is required")
    private String profileFor;

    @NotBlank(message = "User Type is required")
    private String userType;

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Gender is required")
    private String gender;

    @Past(message = "Date of Birth must be in the past")
    private LocalDate dob;

    @Positive(message = "Height must be a positive number")
    private Integer height;

    private String motherTongue;
    private String religion;
    private String caste;
    private String education;
    private String employmentDetails;
    private String address;

    // ✅ New fields
    @Schema(description = "Marital Status", example = "Single")
    private String maritalStatus;

    @Min(value = 0, message = "Number of children cannot be negative")
    @Schema(description = "Number of children", example = "2")
    private Integer numberOfChildren;

    // ✅ Getters and Setters
    public String getProfileFor() { return profileFor; }
    public void setProfileFor(String profileFor) { this.profileFor = profileFor; }

    public String getUserType() { return userType; }
    public void setUserType(String userType) { this.userType = userType; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public LocalDate getDob() { return dob; }
    public void setDob(LocalDate dob) { this.dob = dob; }

    public Integer getHeight() { return height; }
    public void setHeight(Integer height) { this.height = height; }

    public String getMotherTongue() { return motherTongue; }
    public void setMotherTongue(String motherTongue) { this.motherTongue = motherTongue; }

    public String getReligion() { return religion; }
    public void setReligion(String religion) { this.religion = religion; }

    public String getCaste() { return caste; }
    public void setCaste(String caste) { this.caste = caste; }

    public String getEducation() { return education; }
    public void setEducation(String education) { this.education = education; }

    public String getEmploymentDetails() { return employmentDetails; }
    public void setEmploymentDetails(String employmentDetails) { this.employmentDetails = employmentDetails; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getMaritalStatus() { return maritalStatus; }
    public void setMaritalStatus(String maritalStatus) { this.maritalStatus = maritalStatus; }

    public Integer getNumberOfChildren() { return numberOfChildren; }
    public void setNumberOfChildren(Integer numberOfChildren) { this.numberOfChildren = numberOfChildren;
    }
    }
