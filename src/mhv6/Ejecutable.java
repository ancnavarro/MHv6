/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mhv6;
import java.util.Scanner;

public class Ejecutable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MaquinaHelados miMaquina = null;

        // TRY DE CONEXIÓN INICIAL
        try {
            miMaquina = new MaquinaHelados();
            System.out.println("Sistema conectado a SQLite.");
        } catch (Exception e) {
            System.out.println("FALLO DE CONEXIÓN: " + e.getMessage());
            return;
        }

        int opcion = 0;
        do {
            System.out.println("\n|=============================|");
            System.out.println("|------------ MENU -----------|");
            System.out.println("|=============================|");
            System.out.println("| Opcion 1: Mostrar helados   |");
            System.out.println("| Opcion 2: Metar monedas     |");
            System.out.println("| Opcion 3: Elegir helado     |");
            System.out.println("| Opcion 4: Apagar            |");
            System.out.println("|=============================|");
            System.out.print("       Elija una opcion: ");
            try {
                opcion = Integer.parseInt(sc.nextLine());
                switch (opcion) {
                    case 1 -> miMaquina.helados();
                    case 2 -> miMaquina.introducirMonedas(sc);
                    case 3 -> miMaquina.pedirHelado(sc);
                    case 4 -> miMaquina.apagarMaquina();
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (opcion != 4);
    }
}
