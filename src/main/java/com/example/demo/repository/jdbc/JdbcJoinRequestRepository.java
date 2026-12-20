package com.example.demo.repository.jdbc;

import com.example.demo.model.JoinRequest;
import com.example.demo.model.RequestStatus;
import com.example.demo.repository.JoinRequestRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public class JdbcJoinRequestRepository implements JoinRequestRepository {
    private final JdbcTemplate jdbc;

    public JdbcJoinRequestRepository(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    private static JoinRequest map(ResultSet rs, int n) throws SQLException {
        JoinRequest r = new JoinRequest();
        r.setId(rs.getInt("id"));
        r.setApplicantName(rs.getString("applicant_name"));
        r.setCourse(rs.getInt("course"));
        r.setDirection(rs.getString("direction"));
        r.setSkill(rs.getString("skill"));
        r.setLanguage(rs.getString("prog_language"));
        r.setPriority(rs.getInt("priority"));
        r.setStatus(RequestStatus.valueOf(rs.getString("status")));
        return r;
    }

    @Override public List<JoinRequest> findAll() {
        return jdbc.query("SELECT * FROM join_request ORDER BY id DESC", JdbcJoinRequestRepository::map);
    }
    @Override public Optional<JoinRequest> findById(int id) {
        return jdbc.query("SELECT * FROM join_request WHERE id = ?", JdbcJoinRequestRepository::map, id).stream().findFirst();
    }
    @Override public List<JoinRequest> findPending() {
        return jdbc.query("SELECT * FROM join_request WHERE status = 'PENDING' ORDER BY priority DESC, id ASC",
            JdbcJoinRequestRepository::map);
    }
    @Override public void insert(JoinRequest r) {
        jdbc.update("INSERT INTO join_request (applicant_name, course, direction, skill, prog_language, priority) "
            + "VALUES (?,?,?,?,?,?)", r.getApplicantName(), r.getCourse(), r.getDirection(),
            r.getSkill(), r.getLanguage(), r.getPriority());
    }
    @Override public void updateStatus(int id, RequestStatus status) {
        jdbc.update("UPDATE join_request SET status = ? WHERE id = ?", status.name(), id);
    }
    @Override public boolean deleteById(int id) {
        return jdbc.update("DELETE FROM join_request WHERE id = ?", id) > 0;
    }
}
