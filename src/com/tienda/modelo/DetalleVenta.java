package com.tienda.modelo;

/**
 * Línea de una venta: un producto y la cantidad vendida.
 * Guarda los precios del momento de la venta para que no
 * cambien si luego se modifica el producto.
 */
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
        // Polimorfismo: cada subclase de Producto calcula su propio precio e impuesto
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
