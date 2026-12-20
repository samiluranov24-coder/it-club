package com.example.demo.repository;

import com.example.demo.model.ClubGroup;
import java.util.List;
import java.util.Optional;

public interface GroupRepository {
    List<ClubGroup> findAll();
    Optional<ClubGroup> findById(int id);
}
