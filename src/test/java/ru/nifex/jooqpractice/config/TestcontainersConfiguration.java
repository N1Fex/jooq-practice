package ru.nifex.jooqpractice.config;

import org.springframework.boot.test.context.*;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.*;
import org.testcontainers.containers.*;

@TestConfiguration(proxyBeanMethods = false)
public class TestcontainersConfiguration {

    @Bean
    @ServiceConnection
    public PostgreSQLContainer postgreSQLContainer() {
        return new PostgreSQLContainer("postgres:16")
            .withDatabaseName("library_test")
            .withUsername("test")
            .withPassword("test");
    }
}
