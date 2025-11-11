/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tienda.dao;
import com.tienda.model.Carrito;
import com.tienda.util.ConnectionUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author rojas
 */
public class CarritoDAO {
      public int insertar(Carrito carrito) throws Exception {
        String sql = "INSERT INTO carrito (usuario_id, fecha_creacion, estado) VALUES (?, ?, ?)";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, carrito.getUsuarioId());
            ps.setTimestamp(2, new Timestamp(carrito.getFechaCreacion().getTime()));
            ps.setString(3, carrito.getEstado());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return 0;
    }

    public List<Carrito> listarTodos() throws Exception {
        String sql = "SELECT carrito_id, usuario_id, fecha_creacion, estado FROM carrito";
        List<Carrito> lista = new ArrayList<>();
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Carrito c = new Carrito();
                c.setCarritoId(rs.getInt("carrito_id"));
                c.setUsuarioId(rs.getInt("usuario_id"));
                c.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
                c.setEstado(rs.getString("estado"));
                lista.add(c);
            }
        }
        return lista;
    }

    public boolean actualizar(Carrito carrito) throws Exception {
        String sql = "UPDATE carrito SET estado = ? WHERE carrito_id = ?";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, carrito.getEstado());
            ps.setInt(2, carrito.getCarritoId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int carritoId) throws Exception {
        String sql = "DELETE FROM carrito WHERE carrito_id = ?";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, carritoId);
            return ps.executeUpdate() > 0;
        }
    }
}
