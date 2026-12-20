package com.example.demo.service;

import com.example.demo.exception.NotFoundException;
import com.example.demo.exception.ValidationException;
import com.example.demo.model.ClubMember;
import com.example.demo.model.JoinRequest;
import com.example.demo.model.MemberFactory;
import com.example.demo.model.RequestStatus;
import com.example.demo.repository.JoinRequestRepository;
import com.example.demo.repository.MemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class JoinRequestService {
    private final JoinRequestRepository requests;
    private final MemberRepository members;

    public JoinRequestService(JoinRequestRepository requests, MemberRepository members) {
        this.requests = requests;
        this.members = members;
    }

    public List<JoinRequest> getAll() { return requests.findAll(); }

    public void submit(JoinRequest r) {
        r.setPriority(r.getCourse() >= 3 ? 2 : 1); // business rule: seniors have priority
        r.setStatus(RequestStatus.PENDING);
        requests.insert(r);
    }

    @Transactional
    public void accept(int id) {
        JoinRequest r = requests.findById(id)
            .orElseThrow(() -> new NotFoundException("Request " + id + " not found"));
        if (r.getStatus() != RequestStatus.PENDING)
            throw new ValidationException("Request already processed");
        String extra2 = "WebDeveloper".equals(r.getDirection()) ? "0" : "-";
        ClubMember m = MemberFactory.create(r.getDirection(), "R" + id, r.getApplicantName(),
            r.getCourse(), r.getDirection(), r.getSkill(), r.getLanguage(), "-", extra2);
        members.insert(m);
        requests.updateStatus(id, RequestStatus.ACCEPTED);
    }

    public void reject(int id) {
        JoinRequest r = requests.findById(id)
            .orElseThrow(() -> new NotFoundException("Request " + id + " not found"));
        if (r.getStatus() != RequestStatus.PENDING)
            throw new ValidationException("Request already processed");
        requests.updateStatus(id, RequestStatus.REJECTED);
    }

    /** Process up to N pending requests by priority (former ClubService.process). */
    @Transactional
    public int processNext(int max) {
        if (max <= 0) throw new ValidationException("Count must be positive");
        int done = 0;
        for (JoinRequest r : requests.findPending()) {
            if (done >= max) break;
            accept(r.getId());
            done++;
        }
        return done;
    }
}
