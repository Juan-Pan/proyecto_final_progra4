package com.tienda.modelo;

/**
 * Producto alimenticio. Tiene IVA reducido (5%) y, si está
 * próximo a vencer, se vende con un 30% de descuento.
 */
public class Alimento extends Producto {

    private static final double IVA = 0.05;
    private static final double DESCUENTO_POR_VENCER = 0.30;
    private static final int DIAS_ALERTA_VENCIMIENTO = 5;

    private int diasParaVencer;
    private boolean refrigerado;

    public Alimento(String codigo, String nombre, double precioBase, int stock,
                    int diasParaVencer, boolean refrigerado) {
        super(codigo, nombre, precioBase, stock);
        setDiasParaVencer(diasParaVencer);
        this.refrigerado = refrigerado;
    }

    public boolean estaPorVencer() {
        return diasParaVencer <= DIAS_ALERTA_VENCIMIENTO;
    }

    @Override
    public double calcularPrecioVenta() {
        if (estaPorVencer()) {
            return getPrecioBase() * (1 - DESCUENTO_POR_VENCER);
        }
        return getPrecioBase();
    }

    @Override
    public String getCategoria() {
        return "Alimento";
    }

    @Override
    public double getPorcentajeImpuesto() {
        return IVA;
    }

    @Override
    public String mostrarInfo() {
        return super.mostrarInfo()
                + String.format("  | Vence en %d dias%s%s", diasParaVencer,
                refrigerado ? ", refrigerado" : "",
                estaPorVencer() ? " (OFERTA -30%)" : "");
    }

    public int getDiasParaVencer() {
        return diasParaVencer;
    }

    public void setDiasParaVencer(int diasParaVencer) {
        if (diasParaVencer < 0) {
            throw new IllegalArgumentException("Los días para vencer no pueden ser negativos");
        }
        this.diasParaVencer = diasParaVencer;
    }

    public boolean isRefrigerado() {
        return refrigerado;
    }

    public void setRefrigerado(boolean refrigerado) {
        this.refrigerado = refrigerado;
    }
}
