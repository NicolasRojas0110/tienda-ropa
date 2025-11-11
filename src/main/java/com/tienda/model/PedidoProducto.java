/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tienda.model;
import java.math.BigDecimal;

/**
 *
 * @author rojas
 */
public class PedidoProducto {
   private int pedidoProductoId;
    private int pedidoId;
    private int productoId;
    private int cantidad;
    private BigDecimal precioUnitario;

    public PedidoProducto() {}

    public PedidoProducto(int pedidoId, int productoId, int cantidad, BigDecimal precioUnitario) {
        this.pedidoId = pedidoId;
        this.productoId = productoId;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public int getPedidoProductoId() { return pedidoProductoId; }
    public void setPedidoProductoId(int pedidoProductoId) { this.pedidoProductoId = pedidoProductoId; }

    public int getPedidoId() { return pedidoId; }
    public void setPedidoId(int pedidoId) { this.pedidoId = pedidoId; }

    public int getProductoId() { return productoId; }
    public void setProductoId(int productoId) { this.productoId = productoId; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public BigDecimal getPrecioUnitario() { return precioUnitario; }
    public void setPrecioUnitario(BigDecimal precioUnitario) { this.precioUnitario = precioUnitario; }
}
