/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tienda.dao;
import com.tienda.model.Resena;
import com.tienda.util.ConnectionUtil;
import java.sql.*;
import java.util.*;
/**
 *
 * @author rojas
 */
public class ResenaDAO {
     public int insertar(Resena r) throws Exception {
        String sql = "INSERT INTO Resena (usuario_id, producto_id, comentario, calificacion, fecha) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, r.getUsuarioId());
            ps.setInt(2, r.getProductoId());
            ps.setString(3, r.getComentario());
            ps.setInt(4, r.getCalificacion());
            ps.setTimestamp(5, new Timestamp(r.getFecha().getTime()));
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    r.setResenaId(rs.getInt(1));
                    return r.getResenaId();
                }
            }
        }
        return 0;
    }

    public List<Resena> listarPorProducto(int productoId) throws Exception {
        List<Resena> lista = new ArrayList<>();
        String sql = "SELECT * FROM Resena WHERE producto_id=?";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, productoId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Resena r = new Resena();
                    r.setResenaId(rs.getInt("resena_id"));
                    r.setUsuarioId(rs.getInt("usuario_id"));
                    r.setProductoId(rs.getInt("producto_id"));
                    r.setComentario(rs.getString("comentario"));
                    r.setCalificacion(rs.getInt("calificacion"));
                    r.setFecha(rs.getTimestamp("fecha"));
                    lista.add(r);
                }
            }
        }
        return lista;
    }

    public boolean actualizar(Resena r) throws Exception {
        String sql = "UPDATE Resena SET comentario=?, calificacion=? WHERE resena_id=?";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, r.getComentario());
            ps.setInt(2, r.getCalificacion());
            ps.setInt(3, r.getResenaId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int id) throws Exception {
        String sql = "DELETE FROM Resena WHERE resena_id=?";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}
