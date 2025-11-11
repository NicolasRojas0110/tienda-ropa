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
public class Producto {
private int productoId;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private int stock;
    private String imagen;
    private Integer categoriaId; // nullable
    private Integer descuentoId; // nullable

    // Constructor vacío
    public Producto() {}

    // Constructor con parámetros (sin id)
    public Producto(String nombre, String descripcion, BigDecimal precio, int stock, String imagen, Integer categoriaId, Integer descuentoId) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.stock = stock;
        this.imagen = imagen;
        this.categoriaId = categoriaId;
        this.descuentoId = descuentoId;
    }

    // getters y setters
    public int getProductoId() { return productoId; }
    public void setProductoId(int productoId) { this.productoId = productoId; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) { this.precio = precio; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    public String getImagen() { return imagen; }
    public void setImagen(String imagen) { this.imagen = imagen; }
    public Integer getCategoriaId() { return categoriaId; }
    public void setCategoriaId(Integer categoriaId) { this.categoriaId = categoriaId; }
    public Integer getDescuentoId() { return descuentoId; }
    public void setDescuentoId(Integer descuentoId) { this.descuentoId = descuentoId; }
}
 