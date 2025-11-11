/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tienda.dao;

import com.tienda.model.Pedido;
import com.tienda.util.ConnectionUtil;
import java.sql.*;
import java.util.*;
import java.math.BigDecimal;
/**
 *
 * @author rojas
 */
public class PedidoDAO {
     public int insertar(Pedido p) throws Exception {
        String sql = "INSERT INTO Pedido (usuario_id, fecha, estado, total) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, p.getUsuarioId());
            ps.setTimestamp(2, new Timestamp(p.getFecha().getTime()));
            ps.setString(3, p.getEstado());
            ps.setBigDecimal(4, p.getTotal());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    p.setPedidoId(rs.getInt(1));
                    return p.getPedidoId();
                }
            }
        }
        return 0;
    }

    public Pedido buscarPorId(int id) throws Exception {
        String sql = "SELECT * FROM Pedido WHERE pedido_id=?";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Pedido p = new Pedido();
                    p.setPedidoId(rs.getInt("pedido_id"));
                    p.setUsuarioId(rs.getInt("usuario_id"));
                    p.setFecha(rs.getTimestamp("fecha"));
                    p.setEstado(rs.getString("estado"));
                    p.setTotal(rs.getBigDecimal("total"));
                    return p;
                }
            }
        }
        return null;
    }

    public List<Pedido> listar() throws Exception {
        List<Pedido> lista = new ArrayList<>();
        String sql = "SELECT * FROM Pedido";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Pedido p = new Pedido();
                p.setPedidoId(rs.getInt("pedido_id"));
                p.setUsuarioId(rs.getInt("usuario_id"));
                p.setFecha(rs.getTimestamp("fecha"));
                p.setEstado(rs.getString("estado"));
                p.setTotal(rs.getBigDecimal("total"));
                lista.add(p);
            }
        }
        return lista;
    }

    public boolean actualizar(Pedido p) throws Exception {
        String sql = "UPDATE Pedido SET estado=?, total=? WHERE pedido_id=?";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getEstado());
            ps.setBigDecimal(2, p.getTotal());
            ps.setInt(3, p.getPedidoId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int id) throws Exception {
        String sql = "DELETE FROM Pedido WHERE pedido_id=?";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}
