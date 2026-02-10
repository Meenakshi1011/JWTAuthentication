package com.reena.Auth.repo;

import com.reena.Auth.model.Users;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class RegisterRepo {

    private final JdbcTemplate jdbcTemplate;

    public RegisterRepo(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    public int save(Users user,String token) {

        String sql = """
            INSERT INTO users
            (user_name, user_email, user_password, verification_token, enabled, account_non_locked)
            VALUES (?, ?, ?, ?, ?, ?)
        """;

        return jdbcTemplate.update(
                sql,
                user.getUserName(),
                user.getUserEmail(),
                user.getUserPassword(),
                token,
                false,
                true
        );
    }

    public Users findByUserName(String userName) {

        String sql = "SELECT * FROM users WHERE user_name = ?";

        List<Users> list = jdbcTemplate.query(sql, (rs, rowNum) -> {
            Users u = new Users();
            u.setUserId(rs.getInt("user_id"));
            u.setUserName(rs.getString("user_name"));
            u.setUserEmail(rs.getString("user_email"));
            u.setUserPassword(rs.getString("user_password"));
            u.setVerificationToken(rs.getString("verification_token"));
            u.setEnabled(rs.getBoolean("enabled"));
            u.setAccountNonLocked(rs.getBoolean("account_non_locked"));
            u.setCreatedAt(rs.getTimestamp("created_at"));
            return u;
        }, userName);

        return list.isEmpty() ? null : list.get(0);
    }



    public List<Users> findAll() {
        return jdbcTemplate.query("SELECT * FROM users", (rs, rowNum) -> {
            Users u = new Users();
            u.setUserId(rs.getInt("user_id"));
            u.setUserName(rs.getString("user_name"));
            u.setUserEmail(rs.getString("user_email"));
            u.setEnabled(rs.getBoolean("enabled"));
            return u;
        });
    }

    public void enableUserByToken(String token) {
        String sql = """
            UPDATE users
            SET enabled = true, verification_token = null
            WHERE verification_token = ?
        """;

        jdbcTemplate.update(sql, token);
    }
}
