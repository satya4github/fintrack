package com.fintrack.config;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
public class DataSourceConfig {

    @Value("${fintrack.data.dir:${user.home}/.fintrack}")
    private String dataDir;

    @Bean
    public DataSource dataSource() throws IOException {
        Path dataDirPath = Paths.get(dataDir);
        if (!Files.exists(dataDirPath)) {
            Files.createDirectories(dataDirPath);
        }

        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("org.sqlite.JDBC");
        dataSource.setUrl("jdbc:sqlite:" + dataDirPath.resolve("fintrack.db"));
        return dataSource;
    }
}
