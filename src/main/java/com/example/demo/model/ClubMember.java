package com.example.demo.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/** Abstract base class of all club members (former ITClub). */
public abstract class ClubMember implements Comparable<ClubMember> {
    private int id;
    private String code;          // business key, e.g. P001
    private String name;
    private int course;
    private String department;
    private String skill;
    private String language;
    private BigDecimal membershipFee = BigDecimal.ZERO;
    private LocalDate joinDate = LocalDate.now();
    private ClubGroup group;                                    // N:1 (group 1:N members)
    private final Set<ClubProject> projects = new HashSet<>();  // N:M

    protected ClubMember(String code, String name, int course, String department,
                         String skill, String language) {
        this.code = code;
        this.name = name;
        setCourse(course);
        this.department = department;
        this.skill = skill;
        this.language = language;
    }

    // Polymorphism: every subclass describes itself
    public abstract String getDirection();
    public abstract String getExtra1();
    public abstract String getExtra2();
    public abstract String learnSkill();
    public abstract String doProject();

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getCourse() { return course; }
    public void setCourse(int course) {
        if (course < 1) throw new IllegalArgumentException("Course must be >= 1");
        this.course = course;
    }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getSkill() { return skill; }
    public void setSkill(String skill) { this.skill = skill; }

    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }

    public BigDecimal getMembershipFee() { return membershipFee; }
    public void setMembershipFee(BigDecimal fee) {
        if (fee == null || fee.signum() < 0) throw new IllegalArgumentException("Fee must be >= 0");
        this.membershipFee = fee;
    }

    public LocalDate getJoinDate() { return joinDate; }
    public void setJoinDate(LocalDate joinDate) { if (joinDate != null) this.joinDate = joinDate; }

    public ClubGroup getGroup() { return group; }
    public void setGroup(ClubGroup group) { this.group = group; }

    public Set<ClubProject> getProjects() { return projects; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ClubMember m)) return false;
        return Objects.equals(code, m.code);
    }

    @Override
    public int hashCode() { return Objects.hash(code); }

    @Override
    public int compareTo(ClubMember o) { return code.compareTo(o.code); }

    // projects are NOT printed, otherwise infinite recursion (member <-> project)
    @Override
    public String toString() {
        return name + "(" + code + ", " + department + ", course " + course + ")";
    }
}
