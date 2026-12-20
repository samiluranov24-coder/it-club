package com.example.demo.model;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class ClubProject {
    private int id;
    private String name;
    private LocalDate deadline;
    private final ProjectPlan plan;                                // composition
    private final Set<ClubMember> participants = new HashSet<>();  // N:M

    public ClubProject(int id, String name, LocalDate deadline, ProjectPlan plan) {
        this.id = id;
        this.name = name;
        this.deadline = deadline;
        this.plan = plan;
    }

    public boolean isExpired() { return deadline.isBefore(LocalDate.now()); }

    public void addParticipant(ClubMember m) {
        participants.add(m);
        m.getProjects().add(this);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public LocalDate getDeadline() { return deadline; }
    public ProjectPlan getPlan() { return plan; }
    public Set<ClubMember> getParticipants() { return participants; }

    @Override public boolean equals(Object o) { return o instanceof ClubProject p && Objects.equals(name, p.name); }
    @Override public int hashCode() { return Objects.hash(name); }
    @Override public String toString() { return name + " (deadline " + deadline + ")"; }
}
