package com.tienda.excepciones;

/**
 * Se lanza cuando se intenta vender más unidades de las disponibles.
 */
public class StockInsuficienteException extends Exception {

    public StockInsuficienteException(String nombreProducto, int disponible, int solicitado) {
        super(String.format("Stock insuficiente de '%s': disponible %d, solicitado %d",
                nombreProducto, disponible, solicitado));
    }
}
