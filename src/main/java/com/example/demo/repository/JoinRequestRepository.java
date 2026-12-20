package com.example.demo.repository;

import com.example.demo.model.JoinRequest;
import com.example.demo.model.RequestStatus;
import java.util.List;

public interface JoinRequestRepository extends BaseRepository<JoinRequest> {
    void insert(JoinRequest r);
    /** ORDER BY priority DESC, id ASC (replaces the old PriorityQueue). */
    List<JoinRequest> findPending();
    void updateStatus(int id, RequestStatus status);
}
