
package com.careerpilot.backend.config;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;

@Configuration
public class VectorDatabaseConfig {

    @Value("${app.vector-db.url}")
    private String url;

    @Value("${app.vector-db.username}")
    private String username;

    @Value("${app.vector-db.password:}")
    private String password;

    @Bean(name = "vectorDataSource")
    public DataSource vectorDataSource() {

        HikariDataSource dataSource = new HikariDataSource();

        dataSource.setJdbcUrl(url);
        dataSource.setUsername(username);
        dataSource.setPassword(password);
        dataSource.setDriverClassName("org.postgresql.Driver");

        dataSource.setPoolName("VectorDatabasePool");

        return dataSource;
    }

    @Bean(name = "vectorJdbcTemplate")
    public JdbcTemplate vectorJdbcTemplate(
            @org.springframework.beans.factory.annotation.Qualifier("vectorDataSource")
            DataSource dataSource) {

        return new JdbcTemplate(dataSource);
    }
}
