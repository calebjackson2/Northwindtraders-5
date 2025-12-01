package com.pluralsight;

import org.apache.commons.dbcp2.BasicDataSource;

public class DataSourceManager {

    private static BasicDataSource dataSource;

    static {
        dataSource = new BasicDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        dataSource.setUsername("YOUR_USERNAME");   // ← optional (remove if passing through args)
        dataSource.setPassword("YOUR_PASSWORD");   // ← optional
        dataSource.setMinIdle(5);
        dataSource.setMaxIdle(10);
        dataSource.setMaxTotal(20);
    }

    public static BasicDataSource getDataSource() {
        return dataSource;
    }

    public static void configureCredentials(String username, String password) {
        dataSource.setUsername(username);
        dataSource.setPassword(password);
    }
}