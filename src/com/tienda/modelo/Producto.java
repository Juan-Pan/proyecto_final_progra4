package com.tienda.modelo;

import com.tienda.interfaces.Gravable;
import com.tienda.interfaces.Mostrable;

/**
 * Clase abstracta que representa un producto de la tienda.
 * Define los atributos comunes y obliga a las clases hijas
 * a implementar cómo se calcula su precio y su categoría.
 */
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

    // ---------- Métodos abstractos ----------

    /**
     * Precio de venta de una unidad antes de impuestos.
     * Cada tipo de producto lo calcula de forma diferente.
     */
    public abstract double calcularPrecioVenta();

    /**
     * Nombre de la categoría del producto.
     */
    public abstract String getCategoria();

    // ---------- Métodos concretos ----------

    @Override
    public double calcularImpuesto() {
        return calcularPrecioVenta() * getPorcentajeImpuesto();
    }

    /**
     * Precio final de una unidad incluyendo impuestos.
     */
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

    // ---------- Getters y setters ----------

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
