package com.example.demo.repository;

import com.example.demo.model.ClubProject;
import java.util.List;
import java.util.Optional;

public interface ProjectRepository extends BaseRepository<ClubProject> {
    void insert(ClubProject p);
    boolean update(ClubProject p);
    Optional<ClubProject> findByName(String name);
    List<ClubProject> findByMemberId(int memberId);
    boolean existsMembership(int memberId, int projectId);
    void addMember(int memberId, int projectId);
}
