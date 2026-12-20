package com.example.demo.repository;

import com.example.demo.model.ClubMember;
import java.util.List;
import java.util.Optional;

public interface MemberRepository extends BaseRepository<ClubMember> {
    void insert(ClubMember m);
    boolean update(ClubMember m);
    Optional<ClubMember> findByCode(String code);
    List<ClubMember> findByDepartment(String department);
    List<ClubMember> findByProjectId(int projectId);
}
