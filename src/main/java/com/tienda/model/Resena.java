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
public class Resena {
private int resenaId;
    private int usuarioId;
    private int productoId;
    private String comentario;
    private int calificacion;
    private Date fecha;

    public Resena() {}

    public Resena(int usuarioId, int productoId, String comentario, int calificacion, Date fecha) {
        this.usuarioId = usuarioId;
        this.productoId = productoId;
        this.comentario = comentario;
        this.calificacion = calificacion;
        this.fecha = fecha;
    }

    public int getResenaId() {
        return resenaId;
    }

    public void setResenaId(int resenaId) {
        this.resenaId = resenaId;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public int getProductoId() {
        return productoId;
    }

    public void setProductoId(int productoId) {
        this.productoId = productoId;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public int getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(int calificacion) {
        this.calificacion = calificacion;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }
}
