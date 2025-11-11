/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tienda.model;
import java.math.BigDecimal;
import java.util.Date;
/**
 *
 * @author rojas
 */
public class Descuento {
    private int descuentoId;
    private String nombre;
    private String descripcion;
    private BigDecimal porcentaje; // <-- ¡Cambiado a BigDecimal!
    private Date fechaInicio;
    private Date fechaFin;
    private boolean activo;

    public Descuento() {}

    public Descuento(String nombre, String descripcion, BigDecimal porcentaje, Date fechaInicio, Date fechaFin, boolean activo) { // <-- ¡Cambiado a BigDecimal!
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.porcentaje = porcentaje;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.activo = activo;
    }

    public int getDescuentoId() {
        return descuentoId;
    }

    public void setDescuentoId(int descuentoId) {
        this.descuentoId = descuentoId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getPorcentaje() { // <-- ¡Cambiado a BigDecimal!
        return porcentaje;
    }

    public void setPorcentaje(BigDecimal porcentaje) { // <-- ¡Cambiado a BigDecimal!
        this.porcentaje = porcentaje;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
