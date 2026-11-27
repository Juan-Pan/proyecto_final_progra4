package com.tienda.interfaces;

/**
 * Contrato para los elementos a los que se les cobra impuesto.
 * Cada clase decide qué porcentaje de impuesto le corresponde.
 */
public interface Gravable {

    /**
     * Porcentaje de impuesto expresado como decimal (ej: 0.19 = 19%).
     */
    double getPorcentajeImpuesto();

    /**
     * Valor del impuesto para una unidad.
     */
    double calcularImpuesto();
}
