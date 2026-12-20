package com.example.demo.service;

import com.example.demo.dto.ProjectForm;
import com.example.demo.exception.NotFoundException;
import com.example.demo.exception.ValidationException;
import com.example.demo.model.ClubMember;
import com.example.demo.model.ClubProject;
import com.example.demo.model.ProjectPlan;
import com.example.demo.repository.MemberRepository;
import com.example.demo.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {
    private final ProjectRepository projects;
    private final MemberRepository members;

    public ProjectService(ProjectRepository projects, MemberRepository members) {
        this.projects = projects;
        this.members = members;
    }

    public List<ClubProject> getAll() { return projects.findAll(); }

    public ClubProject getById(int id) {
        ClubProject p = projects.findById(id)
            .orElseThrow(() -> new NotFoundException("Project with id " + id + " not found"));
        members.findByProjectId(id).forEach(p::addParticipant);
        return p;
    }

    public ProjectForm getForm(int id) {
        ClubProject p = getById(id);
        ProjectForm f = new ProjectForm();
        f.setId(p.getId());
        f.setName(p.getName());
        f.setDeadline(p.getDeadline());
        f.setDescription(p.getPlan().getDescription());
        f.setNumberOfTasks(p.getPlan().getNumberOfTasks());
        return f;
    }

    public void create(ProjectForm f) {
        if (projects.findByName(f.getName()).isPresent())
            throw new ValidationException("Project " + f.getName() + " already exists");
        projects.insert(fromForm(f));
    }

    public void update(int id, ProjectForm f) {
        getById(id);
        projects.findByName(f.getName()).filter(o -> o.getId() != id)
            .ifPresent(o -> { throw new ValidationException("Project " + f.getName() + " already exists"); });
        ClubProject p = fromForm(f);
        p.setId(id);
        projects.update(p);
    }

    public void delete(int id) {
        if (!projects.deleteById(id)) throw new NotFoundException("Project with id " + id + " not found");
    }

    /** A member joins a project (business rules). */
    public void join(int projectId, String memberCode) {
        ClubProject p = projects.findById(projectId)
            .orElseThrow(() -> new NotFoundException("Project with id " + projectId + " not found"));
        ClubMember m = members.findByCode(memberCode)
            .orElseThrow(() -> new NotFoundException("No member with code " + memberCode));
        if (p.isExpired()) throw new ValidationException("Project deadline has passed");
        if (projects.existsMembership(m.getId(), projectId))
            throw new ValidationException(m.getName() + " already participates in this project");
        projects.addMember(m.getId(), projectId);
    }

    private ClubProject fromForm(ProjectForm f) {
        return new ClubProject(0, f.getName(), f.getDeadline(),
            new ProjectPlan(f.getDescription(), f.getNumberOfTasks()));
    }
}
