/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tienda.dao;
import com.tienda.model.CarritoProducto;
import com.tienda.util.ConnectionUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author rojas
 */
public class CarritoProductoDAO {
   public int insertar(CarritoProducto cp) throws Exception {
        String sql = "INSERT INTO carrito_producto (carrito_id, producto_id, cantidad) VALUES (?, ?, ?)";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, cp.getCarritoId());
            ps.setInt(2, cp.getProductoId());
            ps.setInt(3, cp.getCantidad());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return 0;
    }

    public List<CarritoProducto> listarPorCarrito(int carritoId) throws Exception {
        String sql = "SELECT carrito_producto_id, carrito_id, producto_id, cantidad FROM carrito_producto WHERE carrito_id = ?";
        List<CarritoProducto> lista = new ArrayList<>();
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, carritoId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    CarritoProducto cp = new CarritoProducto();
                    cp.setCarritoProductoId(rs.getInt("carrito_producto_id"));
                    cp.setCarritoId(rs.getInt("carrito_id"));
                    cp.setProductoId(rs.getInt("producto_id"));
                    cp.setCantidad(rs.getInt("cantidad"));
                    lista.add(cp);
                }
            }
        }
        return lista;
    }

    public boolean actualizarCantidad(int carritoProductoId, int nuevaCantidad) throws Exception {
        String sql = "UPDATE carrito_producto SET cantidad = ? WHERE carrito_producto_id = ?";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, nuevaCantidad);
            ps.setInt(2, carritoProductoId);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int carritoProductoId) throws Exception {
        String sql = "DELETE FROM carrito_producto WHERE carrito_producto_id = ?";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, carritoProductoId);
            return ps.executeUpdate() > 0;
        }
    }
}
