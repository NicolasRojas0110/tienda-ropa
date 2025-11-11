/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tienda.main;
import com.tienda.dao.*;
import com.tienda.model.*;
import java.math.BigDecimal;
import java.util.Date;
/**
 *
 * @author rojas
 */
public class InsercionMain {
    public static void main(String[] args) {
        try {
            // Usuario
            UsuarioDAO usuarioDAO = new UsuarioDAO();
            Usuario u = new Usuario();
            u.setNombre("Juan");
            u.setApellido("Pérez");
            u.setCorreo("juan.perez@example.com");
            u.setContrasena("12345");
            u.setRol("cliente");
            usuarioDAO.insertar(u);
            System.out.println("Usuario insertado con ID: " + u.getUsuarioId());

            // Categoría
            CategoriaDAO categoriaDAO = new CategoriaDAO();
            Categoria c = new Categoria();
            c.setNombre("Ropa");
            c.setDescripcion("Ropa de temporada");
            categoriaDAO.insertar(c);
            System.out.println("Categoría insertada con ID: " + c.getCategoriaId());

            // Descuento
            DescuentoDAO descuentoDAO = new DescuentoDAO();
            Descuento d = new Descuento();
            d.setPorcentaje(new BigDecimal("15.00"));
            d.setDescripcion("Descuento de verano");
            descuentoDAO.insertar(d);
            System.out.println("Descuento insertado con ID: " + d.getDescuentoId());

            // Producto
            ProductoDAO productoDAO = new ProductoDAO();
            Producto p = new Producto();
            p.setNombre("Camiseta");
            p.setDescripcion("Camiseta de algodón");
            p.setPrecio(new BigDecimal("49.99"));
            p.setStock(100);
            p.setImagen("camiseta.jpg");
            p.setCategoriaId(c.getCategoriaId());
            p.setDescuentoId(d.getDescuentoId());
            productoDAO.insertar(p);
            System.out.println("Producto insertado con ID: " + p.getProductoId());

            // Pedido
            PedidoDAO pedidoDAO = new PedidoDAO();
            Pedido pedido = new Pedido();
            pedido.setUsuarioId(u.getUsuarioId());
            pedido.setFecha(new Date());
            pedido.setEstado("Pendiente");
            pedido.setTotal(new BigDecimal("99.99"));
            pedidoDAO.insertar(pedido);
            System.out.println("Pedido insertado con ID: " + pedido.getPedidoId());

            // PedidoProducto
            PedidoProductoDAO pedidoProdDAO = new PedidoProductoDAO();
            PedidoProducto pp = new PedidoProducto();
            pp.setPedidoId(pedido.getPedidoId());
            pp.setProductoId(p.getProductoId());
            pp.setCantidad(2);
            pp.setPrecioUnitario(p.getPrecio());
            pedidoProdDAO.insertar(pp);
            System.out.println("PedidoProducto insertado con ID: " + pp.getPedidoProductoId());

            // Reseña
            ResenaDAO resenaDAO = new ResenaDAO();
            Resena r = new Resena();
            r.setUsuarioId(u.getUsuarioId());
            r.setProductoId(p.getProductoId());
            r.setComentario("Excelente producto!");
            r.setCalificacion(5);
            r.setFecha(new Date());
            resenaDAO.insertar(r);
            System.out.println("Reseña insertada con ID: " + r.getResenaId());

            // Carrito
            CarritoDAO carritoDAO = new CarritoDAO();
            Carrito carrito = new Carrito();
            carrito.setUsuarioId(u.getUsuarioId());
            carritoDAO.insertar(carrito);
            System.out.println("Carrito insertado con ID: " + carrito.getCarritoId());

            // CarritoProducto
            CarritoProductoDAO carritoProdDAO = new CarritoProductoDAO();
            CarritoProducto cp = new CarritoProducto();
            cp.setCarritoId(carrito.getCarritoId());
            cp.setProductoId(p.getProductoId());
            cp.setCantidad(3);
            carritoProdDAO.insertar(cp);
            System.out.println("CarritoProducto insertado con ID: " + cp.getCarritoProductoId());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
