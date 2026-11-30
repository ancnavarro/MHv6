/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mhv6;

import java.util.Scanner;

public class MaquinaHelados {

    private double monedero = 0;
    private HeladoDAOimpl dao;

    public MaquinaHelados() throws Exception {
        this.dao = new HeladoDAOimpl();
    }

    public void helados() {
        try {
            dao.mostrarCatalogo();
        } catch (Exception e) {
            System.out.println("Error al mostrar helados: " + e.getMessage());
        }
    }

    public void introducirMonedas(Scanner sc) {
        String moneda;
        do {
            System.out.println("\n|=======================================|");
            System.out.println("|            MENU DE MONEDAS            |");
            System.out.println("|=======================================|");
            System.out.println("|  A. 0.05€    B. 0.10€    C. 0.20€     |");
            System.out.println("|  D. 0.50€    E. 1.00€    F. 2.00€     |");
            System.out.println("|=======================================|");
            System.out.println("|         S. VOLVER AL MENU             |");
            System.out.println("|=======================================|");
            System.out.printf(" Saldo actual: %.2f€ | ", this.monedero);
            System.out.print("Elija moneda: ");

            moneda = sc.nextLine().toUpperCase();

            switch (moneda) {
                case "A":
                    this.monedero += 0.05;
                    break;
                case "B":
                    this.monedero += 0.10;
                    break;
                case "C":
                    this.monedero += 0.20;
                    break;
                case "D":
                    this.monedero += 0.50;
                    break;
                case "E":
                    this.monedero += 1.00;
                    break;
                case "F":
                    this.monedero += 2.00;
                    break;
                case "S":
                    System.out.println("Volviendo al menú principal...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (!moneda.equals("S"));
    }

    public void pedirHelado(Scanner sc) throws Exception {
        System.out.print("Introduce la posición: ");
        String pos = sc.nextLine();
        Helado h = dao.buscarPorPosicion(pos);

        if (h == null) {
            System.out.println("Esa posición no existe.");
        } else if (h.getCantidad() <= 0) {
            System.out.println("AGOTADO.");
        } else if (monedero < h.getPrecio()) {
            System.out.printf("SALDO INSUFICIENTE. Faltan: %.2f\n €", (h.getPrecio() - monedero));
        } else {
            // Éxito: Actualizar BD y registrar venta
            dao.actualizarStock(pos, h.getCantidad() - 1);
            dao.insertarVenta(h);
            monedero -= h.getPrecio();
            System.out.println("Dispensando " + h.getNombre());
        }
    }

    public void apagarMaquina() {
        try {
            System.out.printf("Devolviendo cambio: %.2f €\n", monedero);
            System.out.printf("Total recaudado: %.2f €\n", dao.obtenerTotalVentas());
            dao.close();
        } catch (Exception e) {
            System.out.println("Error al cerrar: " + e.getMessage());
        }
    }
}
