/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.cuerpoautoapp;

import com.mycompany.cuerpoautoapp.Utilities.ExploradorDeportesModule;
import com.mycompany.cuerpoautoapp.Utilities.LesionDeportivaModule;
import com.mycompany.cuerpoautoapp.Utilities.NutricionModule;
import com.mycompany.cuerpoautoapp.Utilities.RecomendadorDeporteModule;
import java.util.Scanner;

/**
 *
 * @author Hector
 */
public class CuerpoAutoApp {
    
    static final String RESET  = "\033[0m";
    static final String BOLD   = "\033[1m";
    static final String CYAN   = "\033[36m";
    static final String YELLOW = "\033[33m";
    static final String RED    = "\033[31m";
    static final String GRAY   = "\033[90m";
    static final String BLUE   = "\033[34m";
    static final String GREEN  = "\033[32m";
    static final String PURPLE = "\033[35m";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        clearScreen();
        printBanner();

        while (running) {
            printMenu();
            String input = sc.nextLine().trim();

            switch (input) {
                case "1" -> { clearScreen(); RecomendadorDeporteModule.mostrar(sc); clearScreen(); printBanner(); }
                case "2" -> { clearScreen(); NutricionModule.mostrar(sc); clearScreen(); printBanner(); }
                case "3" -> { LesionDeportivaModule.mostrar(sc); }
                case "4" -> { ExploradorDeportesModule.mostrar(sc); }
                case "0" -> {
                    System.out.println(CYAN + "\n  ¡Hasta pronto! Recuerda mantener tu cuerpo activo y saludable. 💪" + RESET + "\n");
                    running = false;
                }
                default -> System.out.println(RED + "  Opción inválida. Intenta de nuevo.\n" + RESET);
            }
        }

        sc.close();
    }
    
    
    static void printMenu() {
        System.out.println(BOLD + "  ── MENÚ PRINCIPAL ─────────────────────────────────────" + RESET);
        System.out.println(PURPLE + "  [1]" + RESET + " 🏅 Recomendador de deporte y rutina");
        System.out.println(GREEN  + "  [2]" + RESET + " 🥗 Plan nutricional personalizado");
        System.out.println(RED    + "  [3]" + RESET + " 🏥 Lesiones deportivas, remedios y especialistas");
        System.out.println(BLUE   + "  [4]" + RESET + " 🏅 Explorador de deportes y lugares para practicarlos");
        System.out.println(GRAY   + "  [0]" + RESET + " Salir");
        System.out.println(BOLD   + "  ─────────────────────────────────────────────────────" + RESET);
        System.out.print("  Elige una opción: ");
    }
    
    public static void pause(Scanner sc) {
        System.out.print(GRAY + "\n  Presiona ENTER para volver al menú..." + RESET);
        sc.nextLine();
        clearScreen();
        printBanner();
    }
    
    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void printBanner() {
        System.out.println(CYAN + BOLD + """
                
          ╔══════════════════════════════════════════════════════════╗
          ║       🏃  CUERPO HUMANO  vs  🚗  AUTOMÓVIL  🏃          ║
          ║        Una analogía del acondicionamiento físico         ║
          ╚══════════════════════════════════════════════════════════╝
        """ + RESET);
    }
}
