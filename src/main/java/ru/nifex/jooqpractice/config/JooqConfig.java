package ru.nifex.jooqpractice.config;

import javax.sql.*;

import org.jooq.*;
import org.jooq.impl.*;
import org.springframework.context.annotation.*;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.*;

@Configuration(proxyBeanMethods = false)
public class JooqConfig {

    @Bean
    public DSLContext create(DataSource dataSource) {
        return DSL.using(
            new TransactionAwareDataSourceProxy(dataSource),
            SQLDialect.POSTGRES
        );
    }

}
