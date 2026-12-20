package com.example.demo.model;

import java.util.Objects;

/** Composition: a plan cannot exist without its project. */
public class ProjectPlan {
    private final String description;
    private final int numberOfTasks;

    public ProjectPlan(String description, int numberOfTasks) {
        this.description = description;
        this.numberOfTasks = numberOfTasks;
    }

    public String getDescription() { return description; }
    public int getNumberOfTasks() { return numberOfTasks; }

    @Override public boolean equals(Object o) { return o instanceof ProjectPlan p && Objects.equals(description, p.description); }
    @Override public int hashCode() { return Objects.hash(description); }
    @Override public String toString() { return description + " (" + numberOfTasks + " tasks)"; }
}
