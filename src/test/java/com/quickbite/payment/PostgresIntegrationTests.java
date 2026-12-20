package com.quickbite.payment;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@EnabledIfEnvironmentVariable(named = "POSTGRES_INTEGRATION_TEST", matches = "true")
class PostgresIntegrationTests {

    @Autowired
    private JdbcTemplate jdbc;

    @Test
    @Transactional
    void writesAndReadsPaymentInPostgres() {
        assertEquals(
            System.getenv("POSTGRES_DB"),
            jdbc.queryForObject("select current_database()", String.class)
        );

        jdbc.execute("create temporary table payment_ci_check (amount_cents integer not null) on commit drop");
        jdbc.update("insert into payment_ci_check (amount_cents) values (?)", 1250);

        assertEquals(1250, jdbc.queryForObject("select amount_cents from payment_ci_check", Integer.class));
    }
}
