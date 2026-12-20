package com.example.demo.service;

import com.example.demo.dto.MemberForm;
import com.example.demo.exception.NotFoundException;
import com.example.demo.exception.ValidationException;
import com.example.demo.model.*;
import com.example.demo.repository.GroupRepository;
import com.example.demo.repository.MemberRepository;
import com.example.demo.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class MemberService {
    public record Stats(long count, BigDecimal sum, BigDecimal avg, BigDecimal min, BigDecimal max) {}

    private final MemberRepository members;
    private final GroupRepository groups;
    private final ProjectRepository projects;

    public MemberService(MemberRepository members, GroupRepository groups, ProjectRepository projects) {
        this.members = members;
        this.groups = groups;
        this.projects = projects;
    }

    public List<ClubMember> getAll(String department, String sort) {
        List<ClubMember> list = new ArrayList<>(
            (department == null || department.isBlank()) ? members.findAll() : members.findByDepartment(department.trim()));
        switch (sort == null ? "" : sort) {
            case "name"   -> list.sort(Comparators.BY_NAME);
            case "course" -> list.sort(Comparators.BY_COURSE_THEN_NAME);
            case "dept"   -> list.sort(Comparators.BY_DEPT_THEN_COURSE_DESC);
            default -> { }
        }
        return list;
    }

    public ClubMember getById(int id) {
        ClubMember m = members.findById(id)
            .orElseThrow(() -> new NotFoundException("Member with id " + id + " not found"));
        m.getProjects().addAll(projects.findByMemberId(id));
        return m;
    }

    public MemberForm getForm(int id) {
        ClubMember m = getById(id);
        MemberForm f = new MemberForm();
        f.setId(m.getId());
        f.setCode(m.getCode());
        f.setName(m.getName());
        f.setDirection(m.getDirection());
        f.setCourse(m.getCourse());
        f.setDepartment(m.getDepartment());
        f.setSkill(m.getSkill());
        f.setLanguage(m.getLanguage());
        f.setExtra1(m.getExtra1());
        f.setExtra2(m.getExtra2());
        f.setMembershipFee(m.getMembershipFee());
        f.setJoinDate(m.getJoinDate());
        f.setGroupId(m.getGroup() == null ? null : m.getGroup().getId());
        return f;
    }

    public void create(MemberForm f) {
        validate(f);
        if (members.findByCode(f.getCode()).isPresent())
            throw new ValidationException("Member code " + f.getCode() + " already exists");
        members.insert(fromForm(f));
    }

    public void update(int id, MemberForm f) {
        getById(id); // 404 if missing
        validate(f);
        members.findByCode(f.getCode()).filter(o -> o.getId() != id)
            .ifPresent(o -> { throw new ValidationException("Member code " + f.getCode() + " already exists"); });
        ClubMember m = fromForm(f);
        m.setId(id);
        members.update(m);
    }

    public void delete(int id) {
        if (!members.deleteById(id)) throw new NotFoundException("Member with id " + id + " not found");
    }

    public List<ClubGroup> getGroups() { return groups.findAll(); }

    public Stats getStatistics() {
        List<ClubMember> all = members.findAll();
        if (all.isEmpty())
            return new Stats(0, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO);
        List<BigDecimal> fees = all.stream().map(ClubMember::getMembershipFee).toList();
        BigDecimal sum = fees.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal min = fees.stream().min(Comparator.naturalOrder()).orElse(BigDecimal.ZERO);
        BigDecimal max = fees.stream().max(Comparator.naturalOrder()).orElse(BigDecimal.ZERO);
        BigDecimal avg = sum.divide(BigDecimal.valueOf(all.size()), 2, RoundingMode.HALF_UP);
        return new Stats(all.size(), sum, avg, min, max);
    }

    private void validate(MemberForm f) {
        if (f.getJoinDate() != null && f.getJoinDate().isAfter(LocalDate.now()))
            throw new ValidationException("Join date cannot be in the future");
    }

    private ClubMember fromForm(MemberForm f) {
        ClubMember m = MemberFactory.create(f.getDirection(), f.getCode(), f.getName(), f.getCourse(),
            f.getDepartment(), f.getSkill(), f.getLanguage(), f.getExtra1(), f.getExtra2());
        m.setMembershipFee(f.getMembershipFee());
        m.setJoinDate(f.getJoinDate());
        if (f.getGroupId() != null)
            m.setGroup(groups.findById(f.getGroupId())
                .orElseThrow(() -> new NotFoundException("Group not found")));
        return m;
    }
}
