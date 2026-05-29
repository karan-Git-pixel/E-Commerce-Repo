package com.ecommerce.demo.repository;

import com.ecommerce.demo.model.User;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;

import java.sql.PreparedStatement;
import java.sql.Statement;

@Repository
public class UserRepository {

    private final JdbcTemplate jdbcTemplate;

    public UserRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // =========================
    // ✅ SAVE USER (RETURN USER WITH ID)
    // =========================
    public User saveUser(User user) {

        String sql = "INSERT INTO users (username, email, password) VALUES (?, ?, ?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            return ps;
        }, keyHolder);

        // ✅ GET GENERATED ID
        Number key = keyHolder.getKey();
        if (key != null) {
            user.setId(key.longValue());
        }

        return user; // 🔥 VERY IMPORTANT
    }

    // =========================
    // ✅ LOGIN USER
    // =========================
    @SuppressWarnings("deprecation")
    public User findByUsernameAndPassword(String username, String password) {

        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";

        try {
            return jdbcTemplate.queryForObject(sql, new Object[]{username, password}, userRowMapper());
        } catch (Exception e) {
            return null;
        }
    }
    @SuppressWarnings("deprecation")
    public User findByUsername(String username) {

        String sql = "SELECT * FROM users WHERE username = ?";

        try {
            return jdbcTemplate.queryForObject(sql, new Object[]{username}, userRowMapper());
        } catch (Exception e) {
            return null;
        }
    }

    // =========================
    // ✅ ROW MAPPER
    // =========================
    private RowMapper<User> userRowMapper() {
        return (rs, rowNum) -> {
            User user = new User();

            user.setId(rs.getLong("id")); // 🔥 IMPORTANT
            user.setUsername(rs.getString("username"));
            user.setEmail(rs.getString("email"));
            user.setPassword(rs.getString("password"));
            user.setAddress(rs.getString("address"));

            return user;
        };
    }
}