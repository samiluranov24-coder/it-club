package com.example.demo.repository.jdbc;

import com.example.demo.model.ClubGroup;
import com.example.demo.model.ClubMember;
import com.example.demo.model.MemberFactory;
import com.example.demo.repository.MemberRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public class JdbcMemberRepository implements MemberRepository {
    private static final String SELECT =
        "SELECT m.*, g.name AS group_name FROM club_member m LEFT JOIN club_group g ON g.id = m.group_id ";

    private final JdbcTemplate jdbc;

    public JdbcMemberRepository(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    private static ClubMember map(ResultSet rs, int rowNum) throws SQLException {
        ClubMember m = MemberFactory.create(rs.getString("direction"), rs.getString("code"),
            rs.getString("name"), rs.getInt("course"), rs.getString("department"),
            rs.getString("skill"), rs.getString("prog_language"),
            rs.getString("extra1"), rs.getString("extra2"));
        m.setId(rs.getInt("id"));
        m.setMembershipFee(rs.getBigDecimal("membership_fee"));
        m.setJoinDate(rs.getObject("join_date", LocalDate.class));
        Integer gid = rs.getObject("group_id", Integer.class);
        if (gid != null) m.setGroup(new ClubGroup(gid, rs.getString("group_name")));
        return m;
    }

    @Override public List<ClubMember> findAll() {
        return jdbc.query(SELECT + "ORDER BY m.id", JdbcMemberRepository::map);
    }
    @Override public Optional<ClubMember> findById(int id) {
        return jdbc.query(SELECT + "WHERE m.id = ?", JdbcMemberRepository::map, id).stream().findFirst();
    }
    @Override public Optional<ClubMember> findByCode(String code) {
        return jdbc.query(SELECT + "WHERE m.code = ?", JdbcMemberRepository::map, code).stream().findFirst();
    }
    @Override public List<ClubMember> findByDepartment(String d) {
        return jdbc.query(SELECT + "WHERE m.department = ? ORDER BY m.id", JdbcMemberRepository::map, d);
    }
    @Override public List<ClubMember> findByProjectId(int projectId) {
        return jdbc.query(SELECT + "JOIN member_project mp ON mp.member_id = m.id WHERE mp.project_id = ?",
            JdbcMemberRepository::map, projectId);
    }
    @Override public void insert(ClubMember m) {
        jdbc.update("INSERT INTO club_member (code,name,direction,course,department,skill,prog_language,"
            + "extra1,extra2,membership_fee,join_date,group_id) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)",
            m.getCode(), m.getName(), m.getDirection(), m.getCourse(), m.getDepartment(), m.getSkill(),
            m.getLanguage(), m.getExtra1(), m.getExtra2(), m.getMembershipFee(), m.getJoinDate(),
            m.getGroup() == null ? null : m.getGroup().getId());
    }
    @Override public boolean update(ClubMember m) {
        return jdbc.update("UPDATE club_member SET code=?,name=?,direction=?,course=?,department=?,skill=?,"
            + "prog_language=?,extra1=?,extra2=?,membership_fee=?,join_date=?,group_id=? WHERE id=?",
            m.getCode(), m.getName(), m.getDirection(), m.getCourse(), m.getDepartment(), m.getSkill(),
            m.getLanguage(), m.getExtra1(), m.getExtra2(), m.getMembershipFee(), m.getJoinDate(),
            m.getGroup() == null ? null : m.getGroup().getId(), m.getId()) > 0;
    }
    @Override public boolean deleteById(int id) {
        return jdbc.update("DELETE FROM club_member WHERE id = ?", id) > 0;
    }
}
