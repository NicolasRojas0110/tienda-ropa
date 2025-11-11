/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tienda.dao;
import com.tienda.model.Producto;
import com.tienda.util.ConnectionUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;
/**
 *
 * @author rojas
 */
public class ProductoDAO {
   public int insertar(Producto p) throws Exception {
        String sql = "INSERT INTO Producto (nombre, descripcion, precio, stock, imagen, categoria_id, descuento_id) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getDescripcion());
            ps.setBigDecimal(3, p.getPrecio());
            ps.setInt(4, p.getStock());
            ps.setString(5, p.getImagen());
            if (p.getCategoriaId() != null) ps.setInt(6, p.getCategoriaId()); else ps.setNull(6, Types.INTEGER);
            if (p.getDescuentoId() != null) ps.setInt(7, p.getDescuentoId()); else ps.setNull(7, Types.INTEGER);
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    p.setProductoId(rs.getInt(1));
                    return p.getProductoId();
                }
            }
        }
        return 0;
    }

    public Producto buscarPorId(int id) throws Exception {
        String sql = "SELECT * FROM Producto WHERE producto_id=?";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Producto p = new Producto();
                    p.setProductoId(rs.getInt("producto_id"));
                    p.setNombre(rs.getString("nombre"));
                    p.setDescripcion(rs.getString("descripcion"));
                    p.setPrecio(rs.getBigDecimal("precio"));
                    p.setStock(rs.getInt("stock"));
                    p.setImagen(rs.getString("imagen"));
                    p.setCategoriaId((Integer) rs.getObject("categoria_id"));
                    p.setDescuentoId((Integer) rs.getObject("descuento_id"));
                    return p;
                }
            }
        }
        return null;
    }

    public List<Producto> listar() throws Exception {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM Producto";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Producto p = new Producto();
                p.setProductoId(rs.getInt("producto_id"));
                p.setNombre(rs.getString("nombre"));
                p.setDescripcion(rs.getString("descripcion"));
                p.setPrecio(rs.getBigDecimal("precio"));
                p.setStock(rs.getInt("stock"));
                p.setImagen(rs.getString("imagen"));
                p.setCategoriaId((Integer) rs.getObject("categoria_id"));
                p.setDescuentoId((Integer) rs.getObject("descuento_id"));
                lista.add(p);
            }
        }
        return lista;
    }

    public boolean actualizar(Producto p) throws Exception {
        String sql = "UPDATE Producto SET nombre=?, descripcion=?, precio=?, stock=?, imagen=?, categoria_id=?, descuento_id=? WHERE producto_id=?";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getDescripcion());
            ps.setBigDecimal(3, p.getPrecio());
            ps.setInt(4, p.getStock());
            ps.setString(5, p.getImagen());
            if (p.getCategoriaId() != null) ps.setInt(6, p.getCategoriaId()); else ps.setNull(6, Types.INTEGER);
            if (p.getDescuentoId() != null) ps.setInt(7, p.getDescuentoId()); else ps.setNull(7, Types.INTEGER);
            ps.setInt(8, p.getProductoId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int id) throws Exception {
        String sql = "DELETE FROM Producto WHERE producto_id=?";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}

