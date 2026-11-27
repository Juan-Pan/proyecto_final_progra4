package com.tienda.servicio;

import com.tienda.interfaces.Mostrable;
import com.tienda.modelo.Alimento;
import com.tienda.modelo.Cliente;
import com.tienda.modelo.Producto;
import com.tienda.modelo.Venta;

import java.util.ArrayList;
import java.util.List;

/**
 * Administra los productos, clientes y ventas de la tienda.
 * Contiene las operaciones lógicas del sistema (reportes y totales).
 */
public class Tienda {

    private static final int STOCK_MINIMO = 5;

    private String nombre;
    private List<Producto> productos;
    private List<Cliente> clientes;
    private List<Venta> ventas;

    public Tienda(String nombre) {
        this.nombre = nombre;
        this.productos = new ArrayList<>();
        this.clientes = new ArrayList<>();
        this.ventas = new ArrayList<>();
    }

    // ================= Agregar registros =================

    public void agregarProducto(Producto producto) {
        if (buscarProducto(producto.getCodigo()) != null) {
            throw new IllegalArgumentException("Ya existe un producto con el código " + producto.getCodigo());
        }
        productos.add(producto);
    }

    public void agregarCliente(Cliente cliente) {
        if (buscarCliente(cliente.getCedula()) != null) {
            throw new IllegalArgumentException("Ya existe un cliente con la cédula " + cliente.getCedula());
        }
        clientes.add(cliente);
    }

    public void registrarVenta(Venta venta) {
        if (venta.estaVacia()) {
            throw new IllegalArgumentException("No se puede registrar una venta sin productos");
        }
        ventas.add(venta);
    }

    // ================= Búsquedas =================

    public Producto buscarProducto(String codigo) {
        for (Producto p : productos) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) {
                return p;
            }
        }
        return null;
    }

    public Cliente buscarCliente(String cedula) {
        for (Cliente c : clientes) {
            if (c.getCedula().equals(cedula)) {
                return c;
            }
        }
        return null;
    }

    // ================= Mostrar información =================

    /**
     * Muestra cualquier lista de objetos Mostrable.
     * Polimorfismo: cada objeto ejecuta su propia versión de mostrarInfo().
     */
    public void mostrarLista(String titulo, List<? extends Mostrable> elementos) {
        System.out.println("\n--- " + titulo + " (" + elementos.size() + ") ---");
        if (elementos.isEmpty()) {
            System.out.println("  (sin registros)");
            return;
        }
        for (Mostrable m : elementos) {
            System.out.println(m.mostrarInfo());
        }
    }

    public void mostrarProductos() {
        mostrarLista("PRODUCTOS", productos);
    }

    public void mostrarClientes() {
        mostrarLista("CLIENTES", clientes);
    }

    public void mostrarVentas() {
        System.out.println("\n--- VENTAS (" + ventas.size() + ") ---");
        if (ventas.isEmpty()) {
            System.out.println("  (sin registros)");
            return;
        }
        for (Venta v : ventas) {
            System.out.println(v);
        }
    }

    // ================= Operaciones lógicas =================

    public double calcularTotalVendido() {
        double total = 0;
        for (Venta v : ventas) {
            total += v.calcularTotal();
        }
        return total;
    }

    public double calcularTotalImpuestos() {
        double total = 0;
        for (Venta v : ventas) {
            total += v.calcularImpuestos();
        }
        return total;
    }

    /**
     * Valor del inventario a precio final. Cada producto calcula su
     * precio de forma distinta (polimorfismo en tiempo de ejecución).
     */
    public double calcularValorInventario() {
        double total = 0;
        for (Producto p : productos) {
            total += p.calcularPrecioFinal() * p.getStock();
        }
        return total;
    }

    public List<Producto> getProductosConStockBajo() {
        List<Producto> resultado = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getStock() <= STOCK_MINIMO) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public List<Alimento> getAlimentosPorVencer() {
        List<Alimento> resultado = new ArrayList<>();
        for (Producto p : productos) {
            if (p instanceof Alimento && ((Alimento) p).estaPorVencer()) {
                resultado.add((Alimento) p);
            }
        }
        return resultado;
    }

    public Cliente getMejorCliente() {
        Cliente mejor = null;
        double mayorCompra = 0;
        for (Cliente c : clientes) {
            double compras = calcularComprasDeCliente(c);
            if (compras > mayorCompra) {
                mayorCompra = compras;
                mejor = c;
            }
        }
        return mejor;
    }

    public double calcularComprasDeCliente(Cliente cliente) {
        double total = 0;
        for (Venta v : ventas) {
            if (v.getCliente() == cliente) {
                total += v.calcularTotal();
            }
        }
        return total;
    }

    public void mostrarReporte() {
        System.out.println("\n================ REPORTE " + nombre.toUpperCase() + " ================");
        System.out.printf("Productos registrados:   %d%n", productos.size());
        System.out.printf("Clientes registrados:    %d%n", clientes.size());
        System.out.printf("Ventas realizadas:       %d%n", ventas.size());
        System.out.printf("Total vendido:           $%,14.2f%n", calcularTotalVendido());
        System.out.printf("Impuestos recaudados:    $%,14.2f%n", calcularTotalImpuestos());
        System.out.printf("Valor del inventario:    $%,14.2f%n", calcularValorInventario());

        Cliente mejor = getMejorCliente();
        if (mejor != null) {
            System.out.printf("Mejor cliente:           %s ($%,.2f)%n",
                    mejor.getNombre(), calcularComprasDeCliente(mejor));
        }

        mostrarLista("STOCK BAJO (<= " + STOCK_MINIMO + " unidades)", getProductosConStockBajo());
        mostrarLista("ALIMENTOS POR VENCER", getAlimentosPorVencer());
    }

    // ================= Getters =================

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Producto> getProductos() {
        return new ArrayList<>(productos);
    }

    public List<Cliente> getClientes() {
        return new ArrayList<>(clientes);
    }

    public List<Venta> getVentas() {
        return new ArrayList<>(ventas);
    }
}
