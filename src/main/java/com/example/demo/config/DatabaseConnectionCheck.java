package com.example.demo.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
@Profile("!test")
public class DatabaseConnectionCheck implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DatabaseConnectionCheck.class);
    private final JdbcTemplate jdbcTemplate;

    public DatabaseConnectionCheck(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void run(String... args) {
        try {
            Integer result = jdbcTemplate.queryForObject("SELECT 1", Integer.class);
            log.info("Database connection verified (SELECT 1 -> {})", result);
        } catch (Exception e) {
            log.warn("Database connection check failed: {}", e.getMessage());
        }
    }
}
