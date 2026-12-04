package com.tienda.modelo;

import com.tienda.interfaces.Gravable;
import com.tienda.interfaces.Mostrable;

public abstract class Producto implements Mostrable, Gravable {
    private String codigo;
    private String nombre;
    private double precioBase;
    private int stock;

    public Producto(String codigo, String nombre, double precioBase, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        setPrecioBase(precioBase);
        setStock(stock);
    }

    public abstract double calcularPrecioVenta();

    public abstract String getCategoria();

    @Override
    public double calcularImpuesto() {
        return calcularPrecioVenta() * getPorcentajeImpuesto();
    }

    public double calcularPrecioFinal() {
        return calcularPrecioVenta() + calcularImpuesto();
    }

    public boolean hayStock(int cantidad) {
        return cantidad > 0 && cantidad <= stock;
    }

    public void reducirStock(int cantidad) {
        if (!hayStock(cantidad)) {
            throw new IllegalArgumentException("Stock insuficiente para " + nombre);
        }
        stock -= cantidad;
    }

    public void aumentarStock(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero");
        }
        stock += cantidad;
    }

    @Override
    public String mostrarInfo() {
        return String.format("[%s] %-12s %-20s Precio: $%,12.2f  IVA: %2.0f%%  Stock: %d",
                codigo, getCategoria(), nombre, calcularPrecioFinal(),
                getPorcentajeImpuesto() * 100, stock);
    }

    @Override
    public String toString() {
        return mostrarInfo();
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        this.precioBase = precioBase;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }
        this.stock = stock;
    }
}
