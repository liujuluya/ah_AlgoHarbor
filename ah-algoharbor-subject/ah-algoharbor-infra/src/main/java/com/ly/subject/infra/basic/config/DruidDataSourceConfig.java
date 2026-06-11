package com.ly.subject.infra.basic.config;

import com.alibaba.druid.pool.DruidDataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.context.annotation.Bean;

import javax.sql.DataSource;
import java.sql.SQLException;

public class DruidDataSourceConfig {
//    @Value("${spring.datasource.druid.initial-size:20}")
//    private int initialSize;
//
//    @Value("${spring.datasource.druid.min-idle:20}")
//    private int minIdle;
//
//    @Value("${spring.datasource.druid.max-active:100}")
//    private int maxActive;
//
//    @Value("${spring.datasource.druid.max-wait:60000}")
//    private long maxWait;
//
//    @Value("${publicKey}")
//    private String publicKey;
//
//    @Bean(initMethod = "init", destroyMethod = "close")
//    public DataSource dataSource(DataSourceProperties dataSourceProperties) throws SQLException {
//        DruidDataSource dataSource = new DruidDataSource();
//        dataSource.setUrl(dataSourceProperties.getUrl());
//        dataSource.setUsername(dataSourceProperties.getUsername());
//        dataSource.setPassword(dataSourceProperties.getPassword());
//        dataSource.setDriverClassName(dataSourceProperties.getDriverClassName());
//        dataSource.setInitialSize(initialSize);
//        dataSource.setMinIdle(minIdle);
//        dataSource.setMaxActive(maxActive);
//        dataSource.setMaxWait(maxWait);
//        dataSource.setFilters("config,stat,wall");
//        dataSource.setConnectionProperties("config.decrypt=true;config.decrypt.key=" + publicKey);
//        return dataSource;
//    }
}
