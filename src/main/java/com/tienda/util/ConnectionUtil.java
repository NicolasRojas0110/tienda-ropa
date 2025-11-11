/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tienda.util;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;
import java.io.InputStream;
/**
 *
 * @author rojas
 */
public class ConnectionUtil {
    private static final String PROPS = "/db.properties";
    private static String url;
    private static String user;
    private static String password;
    private static String driver;

    static {
        try (InputStream is = ConnectionUtil.class.getResourceAsStream(PROPS)) {
            Properties p = new Properties();
            p.load(is);
            url = p.getProperty("jdbc.url");
            user = p.getProperty("jdbc.user");
            password = p.getProperty("jdbc.password");
            driver = p.getProperty("jdbc.driver");
            Class.forName(driver);
        } catch (Exception e) {
            throw new ExceptionInInitializerError("Error cargando configuración DB: " + e.getMessage());
        }
    }

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(url, user, password);
    }
}
