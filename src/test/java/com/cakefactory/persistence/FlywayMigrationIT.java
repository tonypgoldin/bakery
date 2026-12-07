package com.cakefactory.persistence;

import org.flywaydb.core.Flyway;
import org.flywaydb.core.api.MigrationInfo;
import org.flywaydb.core.api.MigrationState;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

@ActiveProfiles("local")
@SpringBootTest
@Testcontainers
@Import(TestDatabaseConfiguration.class)
public class FlywayMigrationIT {
    @Autowired
    private Flyway flyway;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    public void givenFlyway_whenMigrationsAreApplied_thenMigrationsAreCarriedOut() {
        MigrationInfo[] migrations = flyway.info().applied();

        assertThat(migrations).isNotEmpty();

        assertThat(migrations)
                .allSatisfy(m -> assertThat(m.getState()
                ).isEqualTo(MigrationState.SUCCESS));

        assertThat(tableExists("items")).isTrue();

        Set<String> names = new HashSet<>(Arrays.asList("id", "name", "code", "description", "price", "created_at"));

        assertThat(names)
            .allSatisfy(n -> assertThat(columnExists("items", n)).isTrue());

        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM flyway_schema_history",
                Integer.class
        );

        assertThat(count).isGreaterThan(0);

    }

    private boolean tableExists(String tableName) {
        String sqlStatement = """
                    SELECT COUNT(*) 
                    FROM information_schema.tables
                    WHERE table_schema = 'cf' AND table_name = ?;
                """;

        Integer count = jdbcTemplate.queryForObject(sqlStatement, Integer.class, tableName);

        return count != null && count > 0;
    }

    private boolean columnExists(String tableName, String columnName) {
        String sqlStatement = """
                SELECT COUNT(*)
                FROM information_schema.columns
                WHERE table_schema = 'cf'
                AND table_name = ?
                AND column_name = ?
                """;

        Integer count = jdbcTemplate.queryForObject(sqlStatement, Integer.class, tableName, columnName);

        return count != null && count > 0;
    }
}
