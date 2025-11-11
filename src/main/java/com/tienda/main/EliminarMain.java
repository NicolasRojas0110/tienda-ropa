/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tienda.main;

import com.tienda.dao.*;

/**
 *
 * @author rojas
 */
public class EliminarMain {
    public static void main(String[] args) {
        try {
            UsuarioDAO usuarioDAO = new UsuarioDAO();
            usuarioDAO.eliminar(1);
            System.out.println("Usuario eliminado.");

            ProductoDAO productoDAO = new ProductoDAO();
            productoDAO.eliminar(1);
            System.out.println("Producto eliminado.");

            PedidoDAO pedidoDAO = new PedidoDAO();
            pedidoDAO.eliminar(1);
            System.out.println("Pedido eliminado.");

            PedidoProductoDAO pedidoProductoDAO = new PedidoProductoDAO();
            pedidoProductoDAO.eliminar(1);
            System.out.println("PedidoProducto eliminado.");

            DescuentoDAO descuentoDAO = new DescuentoDAO();
            descuentoDAO.eliminar(1);
            System.out.println("Descuento eliminado.");

            CategoriaDAO categoriaDAO = new CategoriaDAO();
            categoriaDAO.eliminar(1);
            System.out.println("Categoría eliminada.");

            ResenaDAO resenaDAO = new ResenaDAO();
            resenaDAO.eliminar(1);
            System.out.println("Reseña eliminada.");

            CarritoProductoDAO carritoProductoDAO = new CarritoProductoDAO();
            carritoProductoDAO.eliminar(1);
            System.out.println("CarritoProducto eliminado.");

            CarritoDAO carritoDAO = new CarritoDAO();
            carritoDAO.eliminar(1);
            System.out.println("Carrito eliminado.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}