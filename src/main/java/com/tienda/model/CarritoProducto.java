/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tienda.model;

/**
 *
 * @author rojas
 */
public class CarritoProducto {
     private int carritoProductoId;
    private int carritoId;
    private int productoId;
    private int cantidad;

    public CarritoProducto() {}

    public CarritoProducto(int carritoId, int productoId, int cantidad) {
        this.carritoId = carritoId;
        this.productoId = productoId;
        this.cantidad = cantidad;
    }

    public int getCarritoProductoId() { return carritoProductoId; }
    public void setCarritoProductoId(int carritoProductoId) { this.carritoProductoId = carritoProductoId; }

    public int getCarritoId() { return carritoId; }
    public void setCarritoId(int carritoId) { this.carritoId = carritoId; }

    public int getProductoId() { return productoId; }
    public void setProductoId(int productoId) { this.productoId = productoId; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
}

