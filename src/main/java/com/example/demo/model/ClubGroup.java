package com.example.demo.model;

import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

/** Aggregation: a group has many members (1:N). */
public class ClubGroup {
    private int id;
    private String name;
    private final Set<ClubMember> members = new LinkedHashSet<>();

    public ClubGroup(int id, String name) { this.id = id; this.name = name; }

    public void addMember(ClubMember m) { members.add(m); }
    public int getId() { return id; }
    public String getName() { return name; }
    public Set<ClubMember> getMembers() { return members; }

    @Override public boolean equals(Object o) { return o instanceof ClubGroup g && Objects.equals(name, g.name); }
    @Override public int hashCode() { return Objects.hash(name); }
    @Override public String toString() { return name; }
}
