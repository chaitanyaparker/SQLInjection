package com.college.sqlinjectiondemo.service;

import com.college.sqlinjectiondemo.dto.LoginRequest;
import com.college.sqlinjectiondemo.dto.LoginResponse;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class LoginService {

    private final JdbcTemplate jdbcTemplate;

    public LoginService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public LoginResponse vulnerableLogin(LoginRequest request) {

        String sql = "SELECT COUNT(*) FROM users WHERE username = '"
                + request.getUsername()
                + "' AND password = '"
                + request.getPassword()
                + "'";

        Integer count = jdbcTemplate.queryForObject(sql, Integer.class);

        if (count != null && count > 0) {
            return new LoginResponse(true, "Login successful using vulnerable query", sql);
        }

        return new LoginResponse(false, "Invalid username or password", sql);
    }

    public LoginResponse secureLogin(LoginRequest request) {

        String sql = "SELECT COUNT(*) FROM users WHERE username = ? AND password = ?";

        Integer count = jdbcTemplate.queryForObject(
                sql,
                Integer.class,
                request.getUsername(),
                request.getPassword()
        );

        if (count > 0) {
            return new LoginResponse(true, "Login successful using secure query", sql);
        }

        return new LoginResponse(false, "Invalid username or password. SQL Injection failed here.", sql);
    }
}
