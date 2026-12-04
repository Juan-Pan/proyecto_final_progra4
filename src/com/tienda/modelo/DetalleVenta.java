package com.tienda.modelo;

public class DetalleVenta {
    private Producto producto;
    private int cantidad;
    private double precioUnitario;
    private double impuestoUnitario;

    public DetalleVenta(Producto producto, int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero");
        }
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = producto.calcularPrecioVenta();
        this.impuestoUnitario = producto.calcularImpuesto();
    }

    public double calcularSubtotal() {
        return precioUnitario * cantidad;
    }

    public double calcularImpuesto() {
        return impuestoUnitario * cantidad;
    }

    public double calcularTotal() {
        return calcularSubtotal() + calcularImpuesto();
    }

    @Override
    public String toString() {
        return String.format("  %-20s x%-3d  $%,12.2f  IVA $%,10.2f  = $%,12.2f",
                producto.getNombre(), cantidad, calcularSubtotal(),
                calcularImpuesto(), calcularTotal());
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public double getImpuestoUnitario() {
        return impuestoUnitario;
    }
}
