package com.tienda.modelo;

/**
 * Producto electrónico. Su precio aumenta según los meses
 * de garantía que incluye (1% del precio base por cada mes).
 */
public class Electronico extends Producto {

    private static final double IVA = 0.19;
    private static final double RECARGO_POR_MES = 0.01;

    private String marca;
    private int mesesGarantia;

    public Electronico(String codigo, String nombre, double precioBase, int stock,
                       String marca, int mesesGarantia) {
        super(codigo, nombre, precioBase, stock);
        this.marca = marca;
        setMesesGarantia(mesesGarantia);
    }

    @Override
    public double calcularPrecioVenta() {
        return getPrecioBase() * (1 + mesesGarantia * RECARGO_POR_MES);
    }

    @Override
    public String getCategoria() {
        return "Electronico";
    }

    @Override
    public double getPorcentajeImpuesto() {
        return IVA;
    }

    @Override
    public String mostrarInfo() {
        return super.mostrarInfo()
                + String.format("  | Marca: %s, Garantia: %d meses", marca, mesesGarantia);
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getMesesGarantia() {
        return mesesGarantia;
    }

    public void setMesesGarantia(int mesesGarantia) {
        if (mesesGarantia < 0) {
            throw new IllegalArgumentException("La garantía no puede ser negativa");
        }
        this.mesesGarantia = mesesGarantia;
    }
}
