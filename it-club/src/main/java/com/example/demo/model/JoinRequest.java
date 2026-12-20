package com.example.demo.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class JoinRequest {
    private int id;
    @NotBlank(message = "Name is required")
    private String applicantName;
    @Min(1) @Max(6)
    private int course = 1;
    @NotBlank
    private String direction = "Programming";
    private String skill;
    private String language;
    private int priority;
    private RequestStatus status = RequestStatus.PENDING;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getApplicantName() { return applicantName; }
    public void setApplicantName(String applicantName) { this.applicantName = applicantName; }
    public int getCourse() { return course; }
    public void setCourse(int course) { this.course = course; }
    public String getDirection() { return direction; }
    public void setDirection(String direction) { this.direction = direction; }
    public String getSkill() { return skill; }
    public void setSkill(String skill) { this.skill = skill; }
    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }
    public int getPriority() { return priority; }
    public void setPriority(int priority) { this.priority = priority; }
    public RequestStatus getStatus() { return status; }
    public void setStatus(RequestStatus status) { this.status = status; }

    @Override public boolean equals(Object o) { return o instanceof JoinRequest r && id == r.id; }
    @Override public int hashCode() { return Integer.hashCode(id); }
    @Override public String toString() { return "Request#" + id + " " + applicantName + " [" + status + "]"; }
}
