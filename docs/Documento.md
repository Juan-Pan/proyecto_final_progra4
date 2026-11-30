# Sistema de Gestión de Ventas – Documento de diseño

**Asignatura:** Programación IV – Proyecto final
**Lenguaje:** Java

## 1. Descripción del sistema

El sistema administra una tienda que vende tres tipos de productos: electrónicos,
alimentos y ropa. Permite registrar productos y clientes, realizar ventas con varios
productos, generar la factura de cada venta y obtener un reporte general con el total
vendido, los impuestos recaudados, el valor del inventario, el mejor cliente, los
productos con stock bajo y los alimentos próximos a vencer.

Cada tipo de producto tiene su propia regla de precio:

| Producto     | Regla de precio de venta                         | IVA |
|--------------|--------------------------------------------------|-----|
| Electrónico  | Precio base + 1% por cada mes de garantía        | 19% |
| Alimento     | 30% de descuento si vence en 5 días o menos      | 5%  |
| Ropa         | 10% de recargo en tallas XL y XXL                | 19% |

Los clientes frecuentes reciben un 10% de descuento sobre el total de la venta.

## 2. Diagrama UML de clases

```mermaid
classDiagram
    direction TB

    class Mostrable {
        <<interface>>
        +mostrarInfo() String
    }
    class Gravable {
        <<interface>>
        +getPorcentajeImpuesto() double
        +calcularImpuesto() double
    }

    class Producto {
        <<abstract>>
        -codigo : String
        -nombre : String
        -precioBase : double
        -stock : int
        +calcularPrecioVenta()* double
        +getCategoria()* String
        +calcularImpuesto() double
        +calcularPrecioFinal() double
        +hayStock(cantidad) boolean
        +reducirStock(cantidad) void
        +aumentarStock(cantidad) void
        +mostrarInfo() String
    }
    class Electronico {
        -marca : String
        -mesesGarantia : int
        +calcularPrecioVenta() double
        +getCategoria() String
        +getPorcentajeImpuesto() double
        +mostrarInfo() String
    }
    class Alimento {
        -diasParaVencer : int
        -refrigerado : boolean
        +estaPorVencer() boolean
        +calcularPrecioVenta() double
        +getCategoria() String
        +getPorcentajeImpuesto() double
        +mostrarInfo() String
    }
    class Ropa {
        -talla : String
        -material : String
        +esTallaGrande() boolean
        +calcularPrecioVenta() double
        +getCategoria() String
        +getPorcentajeImpuesto() double
        +mostrarInfo() String
    }

    class Cliente {
        -cedula : String
        -nombre : String
        -telefono : String
        -frecuente : boolean
        +getPorcentajeDescuento() double
        +mostrarInfo() String
    }
    class DetalleVenta {
        -producto : Producto
        -cantidad : int
        -precioUnitario : double
        -impuestoUnitario : double
        +calcularSubtotal() double
        +calcularImpuesto() double
        +calcularTotal() double
    }
    class Venta {
        -numero : int
        -cliente : Cliente
        -fecha : LocalDateTime
        -detalles : List~DetalleVenta~
        +agregarProducto(producto, cantidad) void
        +calcularSubtotal() double
        +calcularImpuestos() double
        +calcularDescuento() double
        +calcularTotal() double
        +mostrarInfo() String
    }
    class Tienda {
        -nombre : String
        -productos : List~Producto~
        -clientes : List~Cliente~
        -ventas : List~Venta~
        +agregarProducto(p) void
        +agregarCliente(c) void
        +registrarVenta(v) void
        +buscarProducto(codigo) Producto
        +buscarCliente(cedula) Cliente
        +calcularTotalVendido() double
        +calcularValorInventario() double
        +getMejorCliente() Cliente
        +mostrarReporte() void
    }
    class StockInsuficienteException {
    }
    class Main {
        +main(args) void
    }

    Mostrable <|.. Producto
    Gravable <|.. Producto
    Mostrable <|.. Cliente
    Mostrable <|.. Venta
    Producto <|-- Electronico
    Producto <|-- Alimento
    Producto <|-- Ropa
    Exception <|-- StockInsuficienteException

    Tienda o-- "*" Producto
    Tienda o-- "*" Cliente
    Tienda o-- "*" Venta
    Venta *-- "1..*" DetalleVenta
    Venta --> "1" Cliente
    DetalleVenta --> "1" Producto
    Venta ..> StockInsuficienteException : lanza
    Main ..> Tienda : usa
```

## 3. Clases utilizadas

| Clase / Interfaz              | Paquete       | Responsabilidad |
|-------------------------------|---------------|-----------------|
| `Mostrable` (interfaz)        | interfaces    | Obliga a mostrar la información del objeto. |
| `Gravable` (interfaz)         | interfaces    | Define el porcentaje y el cálculo del impuesto. |
| `Producto` (abstracta)        | modelo        | Atributos comunes de los productos y manejo de stock. |
| `Electronico`                 | modelo        | Producto con marca y garantía. |
| `Alimento`                    | modelo        | Producto con vencimiento y descuento por vencer. |
| `Ropa`                        | modelo        | Producto con talla y material. |
| `Cliente`                     | modelo        | Datos del cliente y su descuento. |
| `DetalleVenta`                | modelo        | Línea de la factura: producto, cantidad y precios. |
| `Venta`                       | modelo        | Agrupa los detalles y calcula subtotal, IVA, descuento y total. |
| `Tienda`                      | servicio      | Registra y busca datos, genera reportes. |
| `StockInsuficienteException`  | excepciones   | Error al vender más unidades de las disponibles. |
| `Main`                        | (raíz)        | Menú por consola para probar todo el sistema. |

## 4. Uso de la Programación Orientada a Objetos

- **Clases y objetos:** el sistema tiene 12 tipos (10 clases y 2 interfaces). `Main` crea la `Tienda`, los productos (`Electronico`, `Alimento` y `Ropa`), los clientes y las ventas; `Venta` crea cada `DetalleVenta`. `Producto` y las interfaces no se instancian: se usan como tipos de referencia.
- **Encapsulamiento:** todos los atributos son `private` y se accede a ellos con
  getters y setters. Los setters validan los datos (por ejemplo, precio o stock
  negativos lanzan una excepción). `Tienda` y `Venta` devuelven copias de sus
  listas para que no se modifiquen desde afuera.
- **Herencia:** `Electronico`, `Alimento` y `Ropa` heredan de `Producto` y reutilizan
  sus atributos y métodos (`hayStock`, `reducirStock`, `calcularPrecioFinal`).
  `StockInsuficienteException` hereda de `Exception`.
- **Clase abstracta:** `Producto` no se puede instanciar y declara los métodos
  abstractos `calcularPrecioVenta()` y `getCategoria()`, que cada subclase debe implementar.
- **Interfaces:** `Mostrable` la implementan `Producto`, `Cliente` y `Venta`;
  `Gravable` la implementa `Producto` y sus hijas definen `getPorcentajeImpuesto()`.
- **Polimorfismo (sobrescritura):** las subclases sobrescriben `calcularPrecioVenta()`,
  `getCategoria()`, `getPorcentajeImpuesto()` y `mostrarInfo()` (llamando a
  `super.mostrarInfo()` y agregando sus propios datos).
- **Polimorfismo en ejecución:** `Tienda` guarda todos los productos en una
  `List<Producto>`. Al calcular el valor del inventario o crear un `DetalleVenta`,
  se llama a `calcularPrecioVenta()` sobre una referencia `Producto`, y Java decide
  en tiempo de ejecución qué versión usar según el objeto real. Lo mismo pasa con
  `mostrarLista(List<? extends Mostrable>)`, que sirve para productos, clientes o
  alimentos. La opción 10 del menú lo muestra en pantalla.

## 5. Funcionalidades

1. **Agregar registros:** productos (los tres tipos), clientes y ventas.
2. **Mostrar información:** listados de productos, clientes, ventas y la factura detallada.
3. **Operaciones lógicas:** cálculo del total de cada venta (subtotal + IVA − descuento),
   total vendido, impuestos recaudados, valor del inventario, mejor cliente, alertas de
   stock bajo y de alimentos por vencer, validación de stock al vender y reabastecimiento.
