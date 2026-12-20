package com.example.demo.repository.jdbc;

import com.example.demo.model.ClubGroup;
import com.example.demo.repository.GroupRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public class JdbcGroupRepository implements GroupRepository {
    private final JdbcTemplate jdbc;

    public JdbcGroupRepository(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    private static ClubGroup map(ResultSet rs, int n) throws SQLException {
        return new ClubGroup(rs.getInt("id"), rs.getString("name"));
    }

    @Override public List<ClubGroup> findAll() {
        return jdbc.query("SELECT * FROM club_group ORDER BY id", JdbcGroupRepository::map);
    }
    @Override public Optional<ClubGroup> findById(int id) {
        return jdbc.query("SELECT * FROM club_group WHERE id = ?", JdbcGroupRepository::map, id).stream().findFirst();
    }
}
