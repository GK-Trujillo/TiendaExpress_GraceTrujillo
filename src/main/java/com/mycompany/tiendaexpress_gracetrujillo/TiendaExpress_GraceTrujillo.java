
package com.mycompany.tiendaexpress_gracetrujillo;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TiendaExpress_GraceTrujillo {

         // Método para desplegar menú principal
    static void mostrarOpciones() {
        System.out.println("\n** MENU TIENDA EXPRESS **");
        System.out.println("1. Aniadir producto al carrito");
        System.out.println("2. Mostrar carrito");
        System.out.println("3. Realizar pago");
        System.out.println("4. Salir del sistema");
        System.out.print("Seleccione una opcion: ");
    }

    // Método para leer la opción seleccionada
    static int leerNumero(Scanner entrada) {
        int numero = entrada.nextInt();
        entrada.nextLine(); // limpiar buffer
        return numero;
    }

    // Método para insertar producto
    static void insertarProducto(List<Double> lista, double valor) {
        lista.add(valor);
        System.out.println("Se añadio un producto con precio $" + valor);
    }

    // Método para calcular total con IVA
    static double calcularTotal(double suma, double iva) {
        double total = suma + (suma * iva);
        return total;
    }

    // Método para imprimir reporte de compra
    static void imprimirFactura(String correoCliente, double monto) {
        System.out.println("\n--- FACTURA FINAL ---");
        System.out.println("Correo registrado: " + correoCliente);
        System.out.printf("Monto a pagar: $%.2f%n", monto);
        System.out.println("¡Compra confirmada, vuelva pronto!");
    }

    // Método que gestiona el pago
    static void procesarPago(List<Double> lista, Scanner entrada) {
        if (lista.isEmpty()) {
            System.out.println("No tiene productos en el carrito.");
            return;
        }

        double acumulado = 0;
        for (double p : lista) {
            acumulado += p;
        }

        double totalConIva = calcularTotal(acumulado, 0.12);

        System.out.print("Ingrese su correo electronico: ");
        String correoIngresado = entrada.nextLine();

        if (!(correoIngresado.contains("@") && correoIngresado.contains("."))) {
            System.out.println("Correo no valido. No se pudo realizar el pago.");
            return;
        }

        imprimirFactura(correoIngresado, totalConIva);
        lista.clear();
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        List<Double> carrito = new ArrayList<>();

        int opcion;
        do {
            mostrarOpciones();
            opcion = leerNumero(entrada);

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese precio del producto: ");
                    double valorProducto = entrada.nextDouble();
                    entrada.nextLine(); // limpiar buffer
                    insertarProducto(carrito, valorProducto);
                    break;
                case 2:
                    if (carrito.isEmpty()) {
                        System.out.println("Carrito vacio.");
                    } else {
                        System.out.println("Productos en carrito: " + carrito);
                    }
                    break;
                case 3:
                    procesarPago(carrito, entrada);
                    break;
                case 4:
                    System.out.println("Gracias por usar Tienda Express. Adios.");
                    break;
                default:
                    System.out.println("Opcion fuera de rango.");
            }
        } while (opcion != 4);

        entrada.close();
    }
}