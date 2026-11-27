package com.tienda.modelo;

import com.tienda.interfaces.Mostrable;

/**
 * Cliente de la tienda. Los clientes frecuentes reciben
 * un descuento sobre el total de sus compras.
 */
public class Cliente implements Mostrable {

    private static final double DESCUENTO_FRECUENTE = 0.10;

    private String cedula;
    private String nombre;
    private String telefono;
    private boolean frecuente;

    public Cliente(String cedula, String nombre, String telefono, boolean frecuente) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.telefono = telefono;
        this.frecuente = frecuente;
    }

    /**
     * Porcentaje de descuento que le corresponde al cliente.
     */
    public double getPorcentajeDescuento() {
        return frecuente ? DESCUENTO_FRECUENTE : 0.0;
    }

    @Override
    public String mostrarInfo() {
        return String.format("CC %-12s %-22s Tel: %-12s %s",
                cedula, nombre, telefono, frecuente ? "(Frecuente -10%)" : "");
    }

    @Override
    public String toString() {
        return mostrarInfo();
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public boolean isFrecuente() {
        return frecuente;
    }

    public void setFrecuente(boolean frecuente) {
        this.frecuente = frecuente;
    }
}
