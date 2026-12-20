package com.example.demo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;

public class ProjectForm {
    private Integer id;
    @NotBlank private String name;
    @NotNull @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) private LocalDate deadline;
    private String description;
    @Min(0) private int numberOfTasks;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public LocalDate getDeadline() { return deadline; }
    public void setDeadline(LocalDate deadline) { this.deadline = deadline; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public int getNumberOfTasks() { return numberOfTasks; }
    public void setNumberOfTasks(int numberOfTasks) { this.numberOfTasks = numberOfTasks; }
}
