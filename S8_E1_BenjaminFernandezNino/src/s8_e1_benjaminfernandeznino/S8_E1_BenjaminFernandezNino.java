/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package s8_e1_benjaminfernandeznino;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author benja
 */
  //**CLASE CLIENTE**
    class Cliente {
      String nombre;
      String tipo;  //tipo entrada, general, estudiante o tercera edad
      
      Cliente(String nombre, String tipo){
          this.nombre = nombre;
          this.tipo = tipo;
      }
  }
    
  //**CLASE VENTA**
    class Venta {
        int id;
        String ubicacion;
        int fila;
        int columna;
        double costoBase;
        int descuento;
        double costoFinal;
        Cliente cliente;
        String fechaHora;
        
        Venta(int id, String ubicacion, int fila, int columna, double costoBase, int descuento, double costoFinal, Cliente cliente){
            this.id = id;
            this.ubicacion = ubicacion;
            this.fila = fila;
            this.columna = columna;
            this.costoBase = costoBase;
            this.descuento = descuento;
            this.costoFinal = costoFinal;
            this.cliente = cliente;
            
            //funcion para fecha y hora 
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
            this.fechaHora = LocalDateTime.now().format(formato);
        }
        // Metodo, mostrar venta resumida
        public String resumen(){
            return "Boleta N " + id +
                    "| Cliente: " + id +
                    "(" + cliente.tipo +" )" +
                    "| Ubicacion: " + ubicacion +
                    "| Fila: $" + (int) costoFinal +
                    "| Descuento: " + descuento + "%" +
                    "| Fecha: " + fechaHora;
        }
    }
    //**CLASE PRINCIPAL**
public class S8_E1_BenjaminFernandezNino {
    
    //**Variables Globales
    private static final int FILAS = 5;
    private static final int COLUMNAS = 10;
    private static char[][] asientos = new char [FILAS][COLUMNAS]; // O Libre, X Ocupado 
    private static ArrayList<Venta> ventas = new ArrayList<>();
    private static int contadorBoletas = 1;        
    private static double ingresosTotales = 0;
    
    //**METODO MAIN**
    public static void main(String[] args) {
        Scanner tc = new Scanner(System.in);
        
        // Inicializar todos los asientos como libres
        for (int i = 0; i < FILAS; i++){
            for(int j = 0; j < COLUMNAS; j++){
                asientos[i][j] = 'O';
            }
        }
        int opcion;
        //**MENU**
        do{
            System.out.println("\n===== MENU TEATRO MORO ======");
            System.out.println("1. Vender entrada");
            System.out.println("2. Mostrar ventas");
            System.out.println("3. Generar boletas");
            System.out.println("4. Mostrar ingresos totales");
            System.out.println("5. Eliminar venta");
            System.out.println("6. Actualizar venta");
            System.out.println("7. Salir");
            opcion = leerEntero(tc, "Seleccione una opcion: ");
                        switch (opcion) {
                case 1 -> venderEntrada(tc);
                case 2 -> mostrarVentas();
                case 3 -> generarBoletas();
                case 4 -> System.out.println("Ingresos totales: $" + (int) ingresosTotales);
                case 5 -> eliminarVenta(tc);
                case 6 -> actualizarVenta(tc);
                case 7 -> System.out.println("Gracias por usar el sistema.");
                default -> System.out.println("Opcion invalida.");
            }
        } while (opcion != 7);

        tc.close();
    }

    // ** OPCION 1: VENDER ENTRADA **
    private static void venderEntrada(Scanner tc) {
        // Mostrar plano del teatro
        System.out.println("\n****** PLANO DEL TEATRO ******");
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                System.out.print("[" + asientos[i][j] + "]");
            }
            String tipoFila = switch (i) {
                case 0 -> "VIP $20000";
                case 1, 2 -> "(Platea $15000)";
                case 3, 4 -> "(Balcon $10000)";
                default -> "";
            };
            System.out.println(" <- Fila " + (i + 1) + " " + tipoFila);
        }

        // Seleccion de asiento
        int fila, columna;
        while (true) {
            fila = leerEntero(tc, "Ingrese fila (1-5): ") - 1;
            columna = leerEntero(tc, "Ingrese columna (1-10): ") - 1;

            if (fila >= 0 && fila < FILAS && columna >= 0 && columna < COLUMNAS) {
                if (asientos[fila][columna] == 'O') {
                    asientos[fila][columna] = 'X'; // marcar como ocupado
                    break;
                } else {
                    System.out.println("Asiento ocupado, elija otro.");
                }
            } else {
                System.out.println("Posicion invalida.");
            }
        }

        // Determinar ubicacion y costo base segun fila
        String ubicacion;
        double costoBase;
        if (fila == 0) {
            ubicacion = "VIP";
            costoBase = 20000;
        } else if (fila == 1 || fila == 2) {
            ubicacion = "Platea";
            costoBase = 15000;
        } else {
            ubicacion = "Balcon";
            costoBase = 10000;
        }

        // Ingresar datos del cliente
        tc.nextLine(); // limpiar buffer antes de leer el nombre
        System.out.print("Nombre del cliente: ");
        String nombre = tc.nextLine();

        // ** SELECCION NUMERICA DEL TIPO DE CLIENTE (1/2/3) **
        int tipoSeleccion;
        do {
            System.out.println("\nSeleccione tipo de cliente:");
            System.out.println("1. General");
            System.out.println("2. Estudiante (10% de descuento)");
            System.out.println("3. Tercera edad (15% de descuento)");
            tipoSeleccion = leerEntero(tc, "Ingrese opcion (1-3): ");
            if (tipoSeleccion < 1 || tipoSeleccion > 3) {
                System.out.println("Opcion invalida. Debe ingresar 1, 2 o 3.");
            }
        } while (tipoSeleccion < 1 || tipoSeleccion > 3);

        // Mapear seleccion numerica a texto usado en Cliente
        String tipoCliente = switch (tipoSeleccion) {
            case 2 -> "estudiante";
            case 3 -> "tercera edad";
            default -> "general";
        };

        Cliente cliente = new Cliente(nombre, tipoCliente);

        // Aplicar descuento segun seleccion
        int porcentajeDescuento = switch (tipoCliente.toLowerCase()) {
            case "estudiante" -> 10;
            case "tercera edad" -> 15;
            default -> 0;
        };

        // Calcular costo final
        double costoFinal = costoBase - (costoBase * porcentajeDescuento / 100.0);

        // Guardar la venta en el ArrayList
        Venta nuevaVenta = new Venta(contadorBoletas++, ubicacion, fila + 1, columna + 1,
                                     costoBase, porcentajeDescuento, costoFinal, cliente);
        ventas.add(nuevaVenta);

        ingresosTotales += costoFinal;

        // Imprimir boleta
        System.out.println("\n====================================");
        System.out.println("           TEATRO MORO");
        System.out.println("====================================");
        System.out.println("Boleta N: " + nuevaVenta.id);
        System.out.println("Fecha y hora: " + nuevaVenta.fechaHora);
        System.out.println("Cliente: " + cliente.nombre + " (" + cliente.tipo + ")");
        System.out.println("Ubicacion: " + ubicacion);
        System.out.println("Fila: " + (fila + 1) + " | Columna: " + (columna + 1));
        System.out.println("Costo base: $" + (int) costoBase);
        System.out.println("Descuento aplicado: " + porcentajeDescuento + "%");
        System.out.println("Costo Final: $" + (int) costoFinal);
        System.out.println("====================================");
        System.out.println("Gracias por su visita al Teatro Moro");
        System.out.println("====================================");
    }

    // ** OPCION 2: MOSTRAR VENTAS **
    private static void mostrarVentas() {
        if (ventas.isEmpty()) {
            System.out.println("No hay ventas registradas.");
        } else {
            for (Venta v : ventas) {
                System.out.println(v.resumen());
            }
        }
    }

    // ** OPCION 3: GENERAR BOLETAS **
    private static void generarBoletas() {
        if (ventas.isEmpty()) {
            System.out.println("No hay boletas para mostrar.");
        } else {
            System.out.println("\n=== BOLETAS GENERADAS ===");
            for (Venta v : ventas) {
                System.out.println(v.resumen());
            }
        }
    }

    // ** OPCION 5: ELIMINAR VENTA **
    private static void eliminarVenta(Scanner tc) {
        if (ventas.isEmpty()) {
            System.out.println("No hay ventas registradas.");
            return;
        }

        mostrarVentas();
        int idEliminar = leerEntero(tc, "Ingrese el N de boleta a eliminar: ");

        Venta ventaEliminar = null;
        for (Venta v : ventas) {
            if (v.id == idEliminar) {
                ventaEliminar = v;
                break;
            }
        }

        if (ventaEliminar != null) {
            ventas.remove(ventaEliminar);
            ingresosTotales -= ventaEliminar.costoFinal;
            asientos[ventaEliminar.fila - 1][ventaEliminar.columna - 1] = 'O'; // libera asiento
            System.out.println("Venta eliminada correctamente.");
        } else {
            System.out.println("No se encontro la boleta con ese ID.");
        }
    }

    // ** OPCION 6: ACTUALIZAR VENTA **
    private static void actualizarVenta(Scanner tc) {
        if (ventas.isEmpty()) {
            System.out.println("No hay ventas registradas.");
            return;
        }

        mostrarVentas();
        int idActualizar = leerEntero(tc, "Ingrese el N de boleta a actualizar: ");

        Venta ventaModificada = null;
        for (Venta v : ventas) {
            if (v.id == idActualizar) {
                ventaModificada = v;
                break;
            }
        }

        if (ventaModificada != null) {
            tc.nextLine(); // limpiar buffer
            System.out.print("Nuevo nombre del cliente: ");
            String nuevoNombre = tc.nextLine();

            // Seleccion numerica del tipo de cliente
            int tipoSeleccion;
            do {
                System.out.println("\nSeleccione nuevo tipo de cliente:");
                System.out.println("1. General");
                System.out.println("2. Estudiante (10% de descuento)");
                System.out.println("3. Tercera edad (15% de descuento)");
                tipoSeleccion = leerEntero(tc, "Ingrese opcion (1-3): ");
                if (tipoSeleccion < 1 || tipoSeleccion > 3) {
                    System.out.println("Opcion invalida. Debe ingresar 1, 2 o 3.");
                }
            } while (tipoSeleccion < 1 || tipoSeleccion > 3);

            String nuevoTipo = switch (tipoSeleccion) {
                case 2 -> "estudiante";
                case 3 -> "tercera edad";
                default -> "general";
            };

            Cliente nuevoCliente = new Cliente(nuevoNombre, nuevoTipo);

            // Recalcular descuento y costo
            int nuevoDescuento = switch (nuevoTipo.toLowerCase()) {
                case "estudiante" -> 10;
                case "tercera edad" -> 15;
                default -> 0;
            };
            double nuevoCostoFinal = ventaModificada.costoBase - (ventaModificada.costoBase * nuevoDescuento / 100.0);

            // Actualizar ingresos totales
            ingresosTotales -= ventaModificada.costoFinal;
            ingresosTotales += nuevoCostoFinal;

            // Actualizar datos de la venta
            ventaModificada.cliente = nuevoCliente;
            ventaModificada.descuento = nuevoDescuento;
            ventaModificada.costoFinal = nuevoCostoFinal;

            System.out.println("Venta actualizada correctamente.");
        } else {
            System.out.println("No se encontro la boleta con ese ID.");
        }
    }

    // ** METODO AUXILIAR PARA LEER ENTEROS **
    private static int leerEntero(Scanner tc, String mensaje) {
        while (true) {
            try {
                System.out.println(mensaje);
                return tc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Error: debe ingresar un numero entero.");
                tc.next(); // limpiar entrada invalida
            }
        }
    }
}