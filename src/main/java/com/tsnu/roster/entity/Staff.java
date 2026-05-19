package com.tsnu.roster.entity;

import java.time.LocalDate;

public class Staff {
    private Long id;
    private String unit;
    private String department;
    private String name;
    private String gender;
    private String ethnicity;
    private LocalDate birthDate;
    private LocalDate workDate;
    private String education;
    private String graduateSchool;
    private String major;
    private String degree;
    private String title;
    private LocalDate titleDate;
    private String politicalPost;
    private LocalDate postDate;
    private String adminLevel;
    private LocalDate levelDate;
    private String staffType;
    private String politicalStatus;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getEthnicity() { return ethnicity; }
    public void setEthnicity(String ethnicity) { this.ethnicity = ethnicity; }
    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }
    public LocalDate getWorkDate() { return workDate; }
    public void setWorkDate(LocalDate workDate) { this.workDate = workDate; }
    public String getEducation() { return education; }
    public void setEducation(String education) { this.education = education; }
    public String getGraduateSchool() { return graduateSchool; }
    public void setGraduateSchool(String graduateSchool) { this.graduateSchool = graduateSchool; }
    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }
    public String getDegree() { return degree; }
    public void setDegree(String degree) { this.degree = degree; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public LocalDate getTitleDate() { return titleDate; }
    public void setTitleDate(LocalDate titleDate) { this.titleDate = titleDate; }
    public String getPoliticalPost() { return politicalPost; }
    public void setPoliticalPost(String politicalPost) { this.politicalPost = politicalPost; }
    public LocalDate getPostDate() { return postDate; }
    public void setPostDate(LocalDate postDate) { this.postDate = postDate; }
    public String getAdminLevel() { return adminLevel; }
    public void setAdminLevel(String adminLevel) { this.adminLevel = adminLevel; }
    public LocalDate getLevelDate() { return levelDate; }
    public void setLevelDate(LocalDate levelDate) { this.levelDate = levelDate; }
    public String getStaffType() { return staffType; }
    public void setStaffType(String staffType) { this.staffType = staffType; }
    public String getPoliticalStatus() { return politicalStatus; }
    public void setPoliticalStatus(String politicalStatus) { this.politicalStatus = politicalStatus; }
}