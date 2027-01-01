
package com.careerpilot.backend.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

@Configuration
public class VectorDatabaseConnectionTest {

    private static final Logger log =
            LoggerFactory.getLogger(VectorDatabaseConnectionTest.class);

    @Bean
    public ApplicationRunner testDatabases(
            @Qualifier("mysqlJdbcTemplate") JdbcTemplate mysql,
            @Qualifier("vectorJdbcTemplate") JdbcTemplate postgres) {

        return args -> {

            String mysqlDatabase = mysql.queryForObject(
                    "SELECT DATABASE()", String.class);

            String mysqlVersion = mysql.queryForObject(
                    "SELECT VERSION()", String.class);

            String postgresDatabase = postgres.queryForObject(
                    "SELECT current_database()", String.class);

            String vectorVersion = postgres.queryForObject(
                    "SELECT extversion FROM pg_extension WHERE extname = 'vector'",
                    String.class);

            String vectorTest = postgres.queryForObject(
                    "SELECT '[1,2,3]'::vector::text",
                    String.class);

            log.info("MySQL connected: database={}, version={}",
                    mysqlDatabase, mysqlVersion);

            log.info("PostgreSQL connected: database={}, pgvector={}, test={}",
                    postgresDatabase, vectorVersion, vectorTest);
        };
    }
}
