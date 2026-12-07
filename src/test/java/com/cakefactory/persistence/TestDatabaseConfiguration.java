package com.cakefactory.persistence;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.testcontainers.containers.PostgreSQLContainer;

import static org.apache.commons.lang3.SystemUtils.getEnvironmentVariable;

@TestConfiguration
public class TestDatabaseConfiguration {
    private static String getDbImage() {
        return System.getenv().getOrDefault("DB_IMAGE", String.format("%s:%s", PostgreSQLContainer.IMAGE, "16-alpine"));
    }

    private static String getDbSchema() {
        return getEnvironmentVariable("DB_SCHEMA", "cf");
    }

    private static String getDbName() {
        return getEnvironmentVariable("DB_NAME", "dev_cake_factory");
    }

    private static String getDbUsername() {
        return getEnvironmentVariable("DB_USERNAME", "dev");
    }

    private static String getDbPassword() {
        return getEnvironmentVariable("DB_PASSWORD", "");
    }

    @Bean
    @ServiceConnection
    public PostgreSQLContainer postgresContainer() {
        return new PostgreSQLContainer<>(getDbImage())
                .withDatabaseName(getDbName())
                .withUsername(getDbUsername())
                .withPassword(getDbPassword())
                .withUrlParam("DB_SCHEMA", getDbSchema())
                .withInitScript("sql/schema.sql");
    }

}
