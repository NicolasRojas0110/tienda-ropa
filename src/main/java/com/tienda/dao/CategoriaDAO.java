/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tienda.dao;
import com.tienda.model.Categoria;
import com.tienda.util.ConnectionUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author rojas
 */
public class CategoriaDAO {
     public int insertar(Categoria c) throws Exception {
        String sql = "INSERT INTO Categoria (nombre, descripcion) VALUES (?, ?)";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getDescripcion());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    c.setCategoriaId(rs.getInt(1));
                    return c.getCategoriaId();
                }
            }
        }
        return 0;
    }

    public Categoria buscarPorId(int id) throws Exception {
        String sql = "SELECT * FROM Categoria WHERE categoria_id=?";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Categoria c = new Categoria();
                    c.setCategoriaId(rs.getInt("categoria_id"));
                    c.setNombre(rs.getString("nombre"));
                    c.setDescripcion(rs.getString("descripcion"));
                    return c;
                }
            }
        }
        return null;
    }

    public List<Categoria> listar() throws Exception {
        String sql = "SELECT * FROM Categoria";
        List<Categoria> lista = new ArrayList<>();
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Categoria c = new Categoria();
                c.setCategoriaId(rs.getInt("categoria_id"));
                c.setNombre(rs.getString("nombre"));
                c.setDescripcion(rs.getString("descripcion"));
                lista.add(c);
            }
        }
        return lista;
    }

    public boolean actualizar(Categoria c) throws Exception {
        String sql = "UPDATE Categoria SET nombre=?, descripcion=? WHERE categoria_id=?";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getDescripcion());
            ps.setInt(3, c.getCategoriaId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int id) throws Exception {
        String sql = "DELETE FROM Categoria WHERE categoria_id=?";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
  }

