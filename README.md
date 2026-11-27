# Sistema de Gestión de Ventas - Tienda

Proyecto final de Programación IV. Aplicación de consola en Java que administra
el inventario de productos, los clientes y las ventas de una tienda, aplicando
los conceptos de Programación Orientada a Objetos.

## Estructura

```
src/
└── com/tienda/
    ├── Main.java              # Programa principal (menú)
    ├── interfaces/            # Interfaces del sistema
    ├── modelo/                # Clases del dominio
    ├── servicio/              # Lógica de gestión
    └── excepciones/           # Excepciones propias
docs/
└── Documento.md               # Diseño, UML y uso de POO
```

## Compilar y ejecutar

Desde la raíz del proyecto:

```bash
javac -d out $(find src -name "*.java")
java -cp out com.tienda.Main
```

En Windows (PowerShell):

```powershell
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out com.tienda.Main
```
