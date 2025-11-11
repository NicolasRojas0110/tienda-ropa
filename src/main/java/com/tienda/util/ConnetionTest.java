/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tienda.util;
import java.sql.Connection;
/**
 *
 * @author rojas
 */
public class ConnetionTest {
    public static void main(String[] args) {
        try (Connection conn = ConnectionUtil.getConnection()) {
            if (conn != null) {
                System.out.println("✅ Conexión exitosa a la base de datos 'tienda_ropa'!");
            } else {
                System.out.println("⚠️ Conexión nula. Revisa tu configuración.");
            }
        } catch (Exception e) {
            System.out.println("❌ Error al conectar a la base de datos:");
            e.printStackTrace();
        }
    }
}
