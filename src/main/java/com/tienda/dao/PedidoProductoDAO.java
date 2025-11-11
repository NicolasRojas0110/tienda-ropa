/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tienda.dao;
import com.tienda.model.PedidoProducto;
import com.tienda.util.ConnectionUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author rojas
 */
public class PedidoProductoDAO {
  // INSERTAR
    public int insertar(PedidoProducto pp) throws Exception {
        String sql = "INSERT INTO Pedido_Producto (pedido_id, producto_id, cantidad, precio_unitario) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, pp.getPedidoId());
            ps.setInt(2, pp.getProductoId());
            ps.setInt(3, pp.getCantidad());
            ps.setBigDecimal(4, pp.getPrecioUnitario());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    pp.setPedidoProductoId(rs.getInt(1));
                    return pp.getPedidoProductoId();
                }
            }
        }
        return 0;
    }

    // BUSCAR POR ID
    public PedidoProducto buscarPorId(int id) throws Exception {
        String sql = "SELECT * FROM Pedido_Producto WHERE pedido_producto_id=?";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    PedidoProducto pp = new PedidoProducto();
                    pp.setPedidoProductoId(rs.getInt("pedido_producto_id"));
                    pp.setPedidoId(rs.getInt("pedido_id"));
                    pp.setProductoId(rs.getInt("producto_id"));
                    pp.setCantidad(rs.getInt("cantidad"));
                    pp.setPrecioUnitario(rs.getBigDecimal("precio_unitario"));
                    return pp;
                }
            }
        }
        return null;
    }

    // LISTAR TODOS
    public List<PedidoProducto> listar() throws Exception {
        String sql = "SELECT * FROM Pedido_Producto";
        List<PedidoProducto> lista = new ArrayList<>();
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                PedidoProducto pp = new PedidoProducto();
                pp.setPedidoProductoId(rs.getInt("pedido_producto_id"));
                pp.setPedidoId(rs.getInt("pedido_id"));
                pp.setProductoId(rs.getInt("producto_id"));
                pp.setCantidad(rs.getInt("cantidad"));
                pp.setPrecioUnitario(rs.getBigDecimal("precio_unitario"));
                lista.add(pp);
            }
        }
        return lista;
    }

    // ACTUALIZAR
    public boolean actualizar(PedidoProducto pp) throws Exception {
        String sql = "UPDATE Pedido_Producto SET pedido_id=?, producto_id=?, cantidad=?, precio_unitario=? WHERE pedido_producto_id=?";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, pp.getPedidoId());
            ps.setInt(2, pp.getProductoId());
            ps.setInt(3, pp.getCantidad());
            ps.setBigDecimal(4, pp.getPrecioUnitario());
            ps.setInt(5, pp.getPedidoProductoId());
            return ps.executeUpdate() > 0;
        }
    }

    // ELIMINAR
    public boolean eliminar(int id) throws Exception {
        String sql = "DELETE FROM Pedido_Producto WHERE pedido_producto_id=?";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}
