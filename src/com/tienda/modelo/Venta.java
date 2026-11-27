package com.tienda.modelo;

import com.tienda.excepciones.StockInsuficienteException;
import com.tienda.interfaces.Mostrable;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Venta realizada a un cliente. Contiene varios detalles
 * y calcula subtotal, impuestos, descuento y total.
 */
public class Venta implements Mostrable {

    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private static int contador = 1;

    private int numero;
    private Cliente cliente;
    private LocalDateTime fecha;
    private List<DetalleVenta> detalles;

    public Venta(Cliente cliente) {
        this.numero = contador++;
        this.cliente = cliente;
        this.fecha = LocalDateTime.now();
        this.detalles = new ArrayList<>();
    }

    /**
     * Agrega un producto a la venta y descuenta el stock.
     */
    public void agregarProducto(Producto producto, int cantidad) throws StockInsuficienteException {
        if (!producto.hayStock(cantidad)) {
            throw new StockInsuficienteException(producto.getNombre(), producto.getStock(), cantidad);
        }
        detalles.add(new DetalleVenta(producto, cantidad));
        producto.reducirStock(cantidad);
    }

    public double calcularSubtotal() {
        double subtotal = 0;
        for (DetalleVenta d : detalles) {
            subtotal += d.calcularSubtotal();
        }
        return subtotal;
    }

    public double calcularImpuestos() {
        double impuestos = 0;
        for (DetalleVenta d : detalles) {
            impuestos += d.calcularImpuesto();
        }
        return impuestos;
    }

    public double calcularDescuento() {
        return (calcularSubtotal() + calcularImpuestos()) * cliente.getPorcentajeDescuento();
    }

    public double calcularTotal() {
        return calcularSubtotal() + calcularImpuestos() - calcularDescuento();
    }

    public int getCantidadArticulos() {
        int total = 0;
        for (DetalleVenta d : detalles) {
            total += d.getCantidad();
        }
        return total;
    }

    public boolean estaVacia() {
        return detalles.isEmpty();
    }

    @Override
    public String mostrarInfo() {
        StringBuilder sb = new StringBuilder();
        sb.append("================================================================\n");
        sb.append(String.format("FACTURA No. %04d                 Fecha: %s%n", numero, fecha.format(FORMATO_FECHA)));
        sb.append("Cliente: ").append(cliente.getNombre())
          .append(" (CC ").append(cliente.getCedula()).append(")\n");
        sb.append("----------------------------------------------------------------\n");
        for (DetalleVenta d : detalles) {
            sb.append(d).append("\n");
        }
        sb.append("----------------------------------------------------------------\n");
        sb.append(String.format("%-40s $%,14.2f%n", "Subtotal:", calcularSubtotal()));
        sb.append(String.format("%-40s $%,14.2f%n", "Impuestos:", calcularImpuestos()));
        if (calcularDescuento() > 0) {
            sb.append(String.format("%-40s-$%,14.2f%n", "Descuento cliente frecuente:", calcularDescuento()));
        }
        sb.append(String.format("%-40s $%,14.2f%n", "TOTAL A PAGAR:", calcularTotal()));
        sb.append("================================================================");
        return sb.toString();
    }

    @Override
    public String toString() {
        return String.format("Venta %04d - %-22s %3d articulos  Total: $%,14.2f",
                numero, cliente.getNombre(), getCantidadArticulos(), calcularTotal());
    }

    public int getNumero() {
        return numero;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public List<DetalleVenta> getDetalles() {
        return new ArrayList<>(detalles);
    }
}
