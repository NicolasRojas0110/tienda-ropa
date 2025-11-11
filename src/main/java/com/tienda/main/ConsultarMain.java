/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tienda.main;

import com.tienda.dao.*;
import com.tienda.model.*;
import java.util.List;
/**
 *
 * @author rojas
 */
    public class ConsultarMain {
    public static void main(String[] args) {
        try {
            UsuarioDAO usuarioDAO = new UsuarioDAO();
            List<Usuario> usuarios = usuarioDAO.listar();
            usuarios.forEach(u -> System.out.println("Usuario: " + u.getNombre() + " " + u.getApellido()));

            CategoriaDAO categoriaDAO = new CategoriaDAO();
            List<Categoria> categorias = categoriaDAO.listar();
            categorias.forEach(c -> System.out.println("Categoría: " + c.getNombre()));

            DescuentoDAO descuentoDAO = new DescuentoDAO();
            List<Descuento> descuentos = descuentoDAO.listarTodos();
            descuentos.forEach(d -> System.out.println("Descuento: " + d.getDescripcion() + " - " + d.getPorcentaje() + "%"));

            ProductoDAO productoDAO = new ProductoDAO();
            List<Producto> productos = productoDAO.listar();
            productos.forEach(p -> System.out.println("Producto: " + p.getNombre() + " - $" + p.getPrecio()));

            PedidoDAO pedidoDAO = new PedidoDAO();
            List<Pedido> pedidos = pedidoDAO.listar();
            pedidos.forEach(p -> System.out.println("Pedido ID: " + p.getPedidoId() + " Estado: " + p.getEstado()));

            PedidoProductoDAO pedidoProdDAO = new PedidoProductoDAO();
            List<PedidoProducto> pedidoProductos = pedidoProdDAO.listar();
            pedidoProductos.forEach(pp -> System.out.println("PedidoProducto ID: " + pp.getPedidoProductoId()));

            ResenaDAO resenaDAO = new ResenaDAO();
            List<Resena> resenas = resenaDAO.listarPorProducto(1);
            resenas.forEach(r -> System.out.println("Reseña: " + r.getComentario() + " (" + r.getCalificacion() + "/5)"));

            CarritoDAO carritoDAO = new CarritoDAO();
            List<Carrito> carritos = carritoDAO.listarTodos();
            carritos.forEach(c -> System.out.println(" Carrito ID: " + c.getCarritoId() + " Usuario ID: " + c.getUsuarioId()));

            CarritoProductoDAO carritoProdDAO = new CarritoProductoDAO();
            List<CarritoProducto> carritoProductos = carritoProdDAO.listarPorCarrito(1);
            carritoProductos.forEach(cp -> System.out.println("🧾 CarritoProducto ID: " + cp.getCarritoProductoId() + " Cantidad: " + cp.getCantidad()));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}