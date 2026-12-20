package com.example.demo.dto;

import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.math.BigDecimal;
import java.time.LocalDate;

public class MemberForm {
    private Integer id;
    @NotBlank @Size(max = 10) private String code;
    @NotBlank private String name;
    @NotBlank private String direction;
    @Min(1) @Max(6) private int course = 1;
    @NotBlank private String department;
    private String skill;
    private String language;
    private String extra1;
    private String extra2;
    @NotNull @DecimalMin("0.0") private BigDecimal membershipFee;
    @NotNull @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) private LocalDate joinDate;
    private Integer groupId;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDirection() { return direction; }
    public void setDirection(String direction) { this.direction = direction; }
    public int getCourse() { return course; }
    public void setCourse(int course) { this.course = course; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getSkill() { return skill; }
    public void setSkill(String skill) { this.skill = skill; }
    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }
    public String getExtra1() { return extra1; }
    public void setExtra1(String extra1) { this.extra1 = extra1; }
    public String getExtra2() { return extra2; }
    public void setExtra2(String extra2) { this.extra2 = extra2; }
    public BigDecimal getMembershipFee() { return membershipFee; }
    public void setMembershipFee(BigDecimal membershipFee) { this.membershipFee = membershipFee; }
    public LocalDate getJoinDate() { return joinDate; }
    public void setJoinDate(LocalDate joinDate) { this.joinDate = joinDate; }
    public Integer getGroupId() { return groupId; }
    public void setGroupId(Integer groupId) { this.groupId = groupId; }
}
