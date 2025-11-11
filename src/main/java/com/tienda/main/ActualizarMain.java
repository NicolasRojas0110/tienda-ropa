/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tienda.main;

import com.tienda.dao.*;
import com.tienda.model.*;
import java.math.BigDecimal;

/**
 *
 * @author rojas
 */
public class ActualizarMain {
    public static void main(String[] args) {
        try {
            UsuarioDAO usuarioDAO = new UsuarioDAO();
            Usuario u = usuarioDAO.buscarPorCorreo("juan.perez@example.com");
            if (u != null) {
                u.setApellido("Gómez");
                usuarioDAO.actualizar(u);
                System.out.println("Usuario actualizado.");
            }

            ProductoDAO productoDAO = new ProductoDAO();
            Producto p = productoDAO.buscarPorId(1);
            if (p != null) {
                p.setPrecio(new BigDecimal("59.99"));
                p.setStock(150);
                productoDAO.actualizar(p);
                System.out.println("Producto actualizado.");
            }

            PedidoDAO pedidoDAO = new PedidoDAO();
            Pedido pedido = pedidoDAO.buscarPorId(1);
            if (pedido != null) {
                pedido.setEstado("Enviado");
                pedidoDAO.actualizar(pedido);
                System.out.println("Pedido actualizado.");
            }

            DescuentoDAO descuentoDAO = new DescuentoDAO();
            Descuento d = descuentoDAO.buscarPorId(1);
            if (d != null) {
                d.setPorcentaje(new BigDecimal("20.00"));
                descuentoDAO.actualizar(d);
                System.out.println("Descuento actualizado.");
            }

            CategoriaDAO categoriaDAO = new CategoriaDAO();
            Categoria c = categoriaDAO.buscarPorId(1);
            if (c != null) {
                c.setDescripcion("Ropa moderna y de temporada");
                categoriaDAO.actualizar(c);
                System.out.println("Categoría actualizada.");
            }

            ResenaDAO resenaDAO = new ResenaDAO();
            Resena r = new Resena();
            r.setResenaId(1);
            r.setComentario("Muy buena calidad.");
            r.setCalificacion(5);
            resenaDAO.actualizar(r);
            System.out.println("Reseña actualizada.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}