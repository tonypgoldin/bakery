package com.cakefactory;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class DatabaseDiagnostic implements CommandLineRunner {
    private static Logger LOGGER = LoggerFactory.getLogger(DatabaseDiagnostic.class);

    private final JdbcTemplate jdbcTemplate;

    public DatabaseDiagnostic(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void run(String... args) {
        jdbcTemplate.queryForList("""
            SELECT
                current_database() AS database_name,
                current_schema() AS schema_name,
                current_user AS username,
                to_regclass('cf.items') AS reg_class
            """).forEach(s -> LOGGER.info("{}", s));

        jdbcTemplate.queryForList("""
                SELECT
                    inet_server_addr() AS server_address,
                    inet_server_port() AS server_port,
                    current_database() AS database_name,
                    current_schema() AS schema_name,
                    current_user AS username,
                    current_setting('search_path') AS search_path""")
        .forEach(s -> LOGGER.info("{}", s));

        jdbcTemplate.queryForList("""
            SELECT COUNT(*) FROM cf.items
            """).forEach(s -> LOGGER.info("{}", s));
    }}
