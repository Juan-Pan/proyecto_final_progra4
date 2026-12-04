package com.tienda.excepciones;

public class StockInsuficienteException extends Exception {
    public StockInsuficienteException(String nombreProducto, int disponible, int solicitado) {
        super(String.format("Stock insuficiente de '%s': disponible %d, solicitado %d",
                nombreProducto, disponible, solicitado));
    }
}
