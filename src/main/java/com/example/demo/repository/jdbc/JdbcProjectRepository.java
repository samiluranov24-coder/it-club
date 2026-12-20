package com.example.demo.repository.jdbc;

import com.example.demo.model.ClubProject;
import com.example.demo.model.ProjectPlan;
import com.example.demo.repository.ProjectRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public class JdbcProjectRepository implements ProjectRepository {
    private final JdbcTemplate jdbc;

    public JdbcProjectRepository(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    private static ClubProject map(ResultSet rs, int n) throws SQLException {
        return new ClubProject(rs.getInt("id"), rs.getString("name"),
            rs.getObject("deadline", LocalDate.class),
            new ProjectPlan(rs.getString("description"), rs.getInt("number_of_tasks")));
    }

    @Override public List<ClubProject> findAll() {
        return jdbc.query("SELECT * FROM club_project ORDER BY deadline", JdbcProjectRepository::map);
    }
    @Override public Optional<ClubProject> findById(int id) {
        return jdbc.query("SELECT * FROM club_project WHERE id = ?", JdbcProjectRepository::map, id).stream().findFirst();
    }
    @Override public Optional<ClubProject> findByName(String name) {
        return jdbc.query("SELECT * FROM club_project WHERE name = ?", JdbcProjectRepository::map, name).stream().findFirst();
    }
    @Override public List<ClubProject> findByMemberId(int memberId) {
        return jdbc.query("SELECT p.* FROM club_project p JOIN member_project mp ON mp.project_id = p.id "
            + "WHERE mp.member_id = ?", JdbcProjectRepository::map, memberId);
    }
    @Override public void insert(ClubProject p) {
        jdbc.update("INSERT INTO club_project (name, deadline, description, number_of_tasks) VALUES (?,?,?,?)",
            p.getName(), p.getDeadline(), p.getPlan().getDescription(), p.getPlan().getNumberOfTasks());
    }
    @Override public boolean update(ClubProject p) {
        return jdbc.update("UPDATE club_project SET name=?, deadline=?, description=?, number_of_tasks=? WHERE id=?",
            p.getName(), p.getDeadline(), p.getPlan().getDescription(), p.getPlan().getNumberOfTasks(), p.getId()) > 0;
    }
    @Override public boolean deleteById(int id) {
        return jdbc.update("DELETE FROM club_project WHERE id = ?", id) > 0;
    }
    @Override public boolean existsMembership(int memberId, int projectId) {
        Integer c = jdbc.queryForObject(
            "SELECT COUNT(*) FROM member_project WHERE member_id = ? AND project_id = ?",
            Integer.class, memberId, projectId);
        return c != null && c > 0;
    }
    @Override public void addMember(int memberId, int projectId) {
        jdbc.update("INSERT INTO member_project (member_id, project_id) VALUES (?, ?)", memberId, projectId);
    }
}
