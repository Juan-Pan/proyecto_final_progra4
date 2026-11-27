package com.tienda.modelo;

/**
 * Prenda de vestir. Las tallas grandes (XL y XXL) tienen
 * un recargo del 10% por uso de más material.
 */
public class Ropa extends Producto {

    private static final double IVA = 0.19;
    private static final double RECARGO_TALLA_GRANDE = 0.10;

    private String talla;
    private String material;

    public Ropa(String codigo, String nombre, double precioBase, int stock,
                String talla, String material) {
        super(codigo, nombre, precioBase, stock);
        this.talla = talla.toUpperCase();
        this.material = material;
    }

    public boolean esTallaGrande() {
        return talla.equals("XL") || talla.equals("XXL");
    }

    @Override
    public double calcularPrecioVenta() {
        if (esTallaGrande()) {
            return getPrecioBase() * (1 + RECARGO_TALLA_GRANDE);
        }
        return getPrecioBase();
    }

    @Override
    public String getCategoria() {
        return "Ropa";
    }

    @Override
    public double getPorcentajeImpuesto() {
        return IVA;
    }

    @Override
    public String mostrarInfo() {
        return super.mostrarInfo()
                + String.format("  | Talla: %s, Material: %s", talla, material);
    }

    public String getTalla() {
        return talla;
    }

    public void setTalla(String talla) {
        this.talla = talla.toUpperCase();
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }
}
