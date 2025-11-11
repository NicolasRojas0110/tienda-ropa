/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tienda.model;
import java.util.Date;
/**
 *
 * @author rojas
 */
public class Carrito {
  private int carritoId;
    private int usuarioId;
    private Date fechaCreacion;
    private String estado;

    public Carrito() {}

    public Carrito(int usuarioId, Date fechaCreacion, String estado) {
        this.usuarioId = usuarioId;
        this.fechaCreacion = fechaCreacion;
        this.estado = estado;
    }

    public int getCarritoId() {
        return carritoId;
    }

    public void setCarritoId(int carritoId) {
        this.carritoId = carritoId;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
