/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tienda.dao;
import com.tienda.model.Descuento;
import com.tienda.util.ConnectionUtil;
import java.math.BigDecimal;
import java.sql.*;
import java.util.*;
/**
 *
 * @author rojas
 */
public class DescuentoDAO {
    
    public int insertar(Descuento d) throws Exception {
        String sql = "INSERT INTO descuento (nombre, descripcion, porcentaje, fecha_inicio, fecha_fin, activo) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            ps.setString(1, d.getNombre());
            ps.setString(2, d.getDescripcion());
            ps.setBigDecimal(3, d.getPorcentaje()); 
            ps.setDate(4, new java.sql.Date(d.getFechaInicio().getTime()));
            ps.setDate(5, new java.sql.Date(d.getFechaFin().getTime()));
            ps.setBoolean(6, d.isActivo());
            
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return 0;
    }

    // ---

    public List<Descuento> listarTodos() throws Exception {
        String sql = "SELECT * FROM descuento";
        List<Descuento> lista = new ArrayList<>();
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Descuento d = new Descuento();
                d.setDescuentoId(rs.getInt("descuento_id"));
                d.setNombre(rs.getString("nombre"));
                d.setDescripcion(rs.getString("descripcion"));
          
                BigDecimal porcentaje = rs.getBigDecimal("porcentaje");
                d.setPorcentaje(porcentaje); 
                
                d.setFechaInicio(rs.getDate("fecha_inicio"));
                d.setFechaFin(rs.getDate("fecha_fin"));
                d.setActivo(rs.getBoolean("activo"));
                lista.add(d);
            }
        }
        return lista;
    }
   
    public Descuento buscarPorId(int id) throws Exception {
        String sql = "SELECT * FROM descuento WHERE descuento_id = ?";
        Descuento d = null;
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
        
            ps.setInt(1, id);
        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                d = new Descuento();
                d.setDescuentoId(rs.getInt("descuento_id"));
                d.setNombre(rs.getString("nombre"));
                d.setDescripcion(rs.getString("descripcion"));
                
                // IMPORTANTE: Usar getBigDecimal para el porcentaje
                d.setPorcentaje(rs.getBigDecimal("porcentaje")); 
                
                d.setFechaInicio(rs.getDate("fecha_inicio"));
                d.setFechaFin(rs.getDate("fecha_fin"));
                d.setActivo(rs.getBoolean("activo"));
            }
        }
    }
    return d;
}
    
    // ---

    public boolean actualizar(Descuento d) throws Exception {
        String sql = "UPDATE descuento SET nombre=?, descripcion=?, porcentaje=?, fecha_inicio=?, fecha_fin=?, activo=? WHERE descuento_id=?";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, d.getNombre());
            ps.setString(2, d.getDescripcion());
            ps.setBigDecimal(3, d.getPorcentaje());
            ps.setDate(4, new java.sql.Date(d.getFechaInicio().getTime()));
            ps.setDate(5, new java.sql.Date(d.getFechaFin().getTime()));
            ps.setBoolean(6, d.isActivo());
            ps.setInt(7, d.getDescuentoId());
            
            return ps.executeUpdate() > 0;
        }
    }

    // ---

    public boolean eliminar(int descuentoId) throws Exception {
        String sql = "DELETE FROM descuento WHERE descuento_id = ?";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, descuentoId);
            return ps.executeUpdate() > 0;
        }
    }
}