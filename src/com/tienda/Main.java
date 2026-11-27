package com.tienda;

import com.tienda.excepciones.StockInsuficienteException;
import com.tienda.interfaces.Gravable;
import com.tienda.modelo.Alimento;
import com.tienda.modelo.Cliente;
import com.tienda.modelo.Electronico;
import com.tienda.modelo.Producto;
import com.tienda.modelo.Ropa;
import com.tienda.modelo.Venta;
import com.tienda.servicio.Tienda;

import java.util.Scanner;

/**
 * Programa principal. Permite probar todas las funcionalidades
 * del sistema mediante un menú por consola.
 */
public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final Tienda tienda = new Tienda("Tienda Central");

    public static void main(String[] args) {
        cargarDatosDePrueba();

        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opcion: ");
            try {
                switch (opcion) {
                    case 1 -> agregarProducto();
                    case 2 -> agregarCliente();
                    case 3 -> realizarVenta();
                    case 4 -> tienda.mostrarProductos();
                    case 5 -> tienda.mostrarClientes();
                    case 6 -> tienda.mostrarVentas();
                    case 7 -> verFactura();
                    case 8 -> reabastecer();
                    case 9 -> tienda.mostrarReporte();
                    case 10 -> demostracionPolimorfismo();
                    case 0 -> System.out.println("\nGracias por usar el sistema. Hasta pronto!");
                    default -> System.out.println("Opcion no valida.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println("\n========= SISTEMA DE GESTION DE VENTAS - " + tienda.getNombre() + " =========");
        System.out.println(" 1. Agregar producto");
        System.out.println(" 2. Agregar cliente");
        System.out.println(" 3. Realizar venta");
        System.out.println(" 4. Mostrar productos");
        System.out.println(" 5. Mostrar clientes");
        System.out.println(" 6. Mostrar ventas");
        System.out.println(" 7. Ver factura de una venta");
        System.out.println(" 8. Reabastecer stock");
        System.out.println(" 9. Reporte general");
        System.out.println("10. Demostracion de polimorfismo");
        System.out.println(" 0. Salir");
    }

    // ================= Opciones del menú =================

    private static void agregarProducto() {
        System.out.println("\nTipo de producto: 1) Electronico  2) Alimento  3) Ropa");
        int tipo = leerEntero("Tipo: ");
        if (tipo < 1 || tipo > 3) {
            System.out.println("Tipo no valido.");
            return;
        }

        String codigo = leerTexto("Codigo: ");
        String nombre = leerTexto("Nombre: ");
        double precio = leerDecimal("Precio base: ");
        int stock = leerEntero("Stock inicial: ");

        Producto producto;
        switch (tipo) {
            case 1 -> {
                String marca = leerTexto("Marca: ");
                int garantia = leerEntero("Meses de garantia: ");
                producto = new Electronico(codigo, nombre, precio, stock, marca, garantia);
            }
            case 2 -> {
                int dias = leerEntero("Dias para vencer: ");
                boolean refrigerado = leerTexto("Requiere refrigeracion? (s/n): ").equalsIgnoreCase("s");
                producto = new Alimento(codigo, nombre, precio, stock, dias, refrigerado);
            }
            default -> {
                String talla = leerTexto("Talla (XS, S, M, L, XL, XXL): ");
                String material = leerTexto("Material: ");
                producto = new Ropa(codigo, nombre, precio, stock, talla, material);
            }
        }

        tienda.agregarProducto(producto);
        System.out.println("Producto agregado:\n" + producto.mostrarInfo());
    }

    private static void agregarCliente() {
        String cedula = leerTexto("Cedula: ");
        String nombre = leerTexto("Nombre: ");
        String telefono = leerTexto("Telefono: ");
        boolean frecuente = leerTexto("Es cliente frecuente? (s/n): ").equalsIgnoreCase("s");

        Cliente cliente = new Cliente(cedula, nombre, telefono, frecuente);
        tienda.agregarCliente(cliente);
        System.out.println("Cliente agregado:\n" + cliente.mostrarInfo());
    }

    private static void realizarVenta() {
        String cedula = leerTexto("Cedula del cliente: ");
        Cliente cliente = tienda.buscarCliente(cedula);
        if (cliente == null) {
            System.out.println("Cliente no encontrado. Registrelo primero (opcion 2).");
            return;
        }

        Venta venta = new Venta(cliente);
        tienda.mostrarProductos();
        System.out.println("\nIngrese los productos (deje el codigo vacio para terminar).");

        while (true) {
            String codigo = leerTextoOpcional("Codigo del producto: ");
            if (codigo.isEmpty()) {
                break;
            }
            Producto producto = tienda.buscarProducto(codigo);
            if (producto == null) {
                System.out.println("Producto no encontrado.");
                continue;
            }
            int cantidad = leerEntero("Cantidad: ");
            try {
                venta.agregarProducto(producto, cantidad);
                System.out.printf("Agregado. Total parcial: $%,.2f%n", venta.calcularTotal());
            } catch (StockInsuficienteException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        if (venta.estaVacia()) {
            System.out.println("Venta cancelada: no se agregaron productos.");
            return;
        }
        tienda.registrarVenta(venta);
        System.out.println("\nVenta registrada con exito.");
        System.out.println(venta.mostrarInfo());
    }

    private static void verFactura() {
        tienda.mostrarVentas();
        if (tienda.getVentas().isEmpty()) {
            return;
        }
        int numero = leerEntero("Numero de venta: ");
        for (Venta v : tienda.getVentas()) {
            if (v.getNumero() == numero) {
                System.out.println(v.mostrarInfo());
                return;
            }
        }
        System.out.println("Venta no encontrada.");
    }

    private static void reabastecer() {
        String codigo = leerTexto("Codigo del producto: ");
        Producto producto = tienda.buscarProducto(codigo);
        if (producto == null) {
            System.out.println("Producto no encontrado.");
            return;
        }
        int cantidad = leerEntero("Unidades a agregar: ");
        producto.aumentarStock(cantidad);
        System.out.println("Stock actualizado:\n" + producto.mostrarInfo());
    }

    /**
     * Muestra cómo una misma referencia de tipo Producto (o Gravable)
     * ejecuta métodos distintos según el objeto real.
     */
    private static void demostracionPolimorfismo() {
        System.out.println("\n--- POLIMORFISMO EN TIEMPO DE EJECUCION ---");
        System.out.println("Todos se recorren como 'Producto', pero cada uno calcula su precio a su manera:\n");
        for (Producto p : tienda.getProductos()) {
            System.out.printf("%-12s %-20s base $%,11.2f -> venta $%,11.2f (%s)%n",
                    p.getCategoria(), p.getNombre(), p.getPrecioBase(),
                    p.calcularPrecioVenta(), p.getClass().getSimpleName());
        }

        System.out.println("\nUsando la interfaz Gravable para calcular impuestos:\n");
        for (Producto p : tienda.getProductos()) {
            Gravable g = p;
            System.out.printf("%-20s IVA %2.0f%% = $%,10.2f%n",
                    p.getNombre(), g.getPorcentajeImpuesto() * 100, g.calcularImpuesto());
        }
    }

    // ================= Datos iniciales =================

    private static void cargarDatosDePrueba() {
        tienda.agregarProducto(new Electronico("E01", "Portatil Lenovo", 2_500_000, 8, "Lenovo", 12));
        tienda.agregarProducto(new Electronico("E02", "Audifonos BT", 150_000, 20, "Sony", 6));
        tienda.agregarProducto(new Alimento("A01", "Leche 1L", 4_500, 50, 10, true));
        tienda.agregarProducto(new Alimento("A02", "Pan tajado", 6_000, 15, 3, false));
        tienda.agregarProducto(new Ropa("R01", "Camiseta basica", 35_000, 30, "M", "Algodon"));
        tienda.agregarProducto(new Ropa("R02", "Chaqueta jean", 120_000, 4, "XL", "Jean"));

        Cliente ana = new Cliente("1001", "Ana Gomez", "3001234567", true);
        Cliente luis = new Cliente("1002", "Luis Perez", "3109876543", false);
        tienda.agregarCliente(ana);
        tienda.agregarCliente(luis);

        try {
            Venta v1 = new Venta(ana);
            v1.agregarProducto(tienda.buscarProducto("E02"), 1);
            v1.agregarProducto(tienda.buscarProducto("A02"), 2);
            tienda.registrarVenta(v1);

            Venta v2 = new Venta(luis);
            v2.agregarProducto(tienda.buscarProducto("R01"), 3);
            v2.agregarProducto(tienda.buscarProducto("A01"), 4);
            tienda.registrarVenta(v2);
        } catch (StockInsuficienteException e) {
            System.out.println("Error cargando datos de prueba: " + e.getMessage());
        }
    }

    // ================= Lectura segura de datos =================

    private static String leerTextoOpcional(String mensaje) {
        System.out.print(mensaje);
        return sc.hasNextLine() ? sc.nextLine().trim() : "";
    }

    private static String leerTexto(String mensaje) {
        String texto;
        do {
            texto = leerTextoOpcional(mensaje);
            if (texto.isEmpty() && !sc.hasNextLine()) {
                System.exit(0);
            }
        } while (texto.isEmpty());
        return texto;
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            try {
                return Integer.parseInt(leerTexto(mensaje));
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero entero valido.");
            }
        }
    }

    private static double leerDecimal(String mensaje) {
        while (true) {
            try {
                return Double.parseDouble(leerTexto(mensaje).replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero valido.");
            }
        }
    }
}
