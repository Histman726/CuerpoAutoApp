/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.cuerpoautoapp;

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
                case "1" -> { clearScreen(); SistemasModule.mostrar(); pause(sc); }
                case "2" -> { clearScreen(); CombustibleModule.mostrar(); pause(sc); }
                case "3" -> { clearScreen(); AcondicionamientoModule.mostrar(); pause(sc); }
                case "4" -> { clearScreen(); DeporteModule.mostrar(); pause(sc); }
                case "5" -> { clearScreen(); LesionesModule.mostrar(); pause(sc); }
                case "6" -> { clearScreen(); ComparadorModule.mostrar(sc); }
                case "7" -> { clearScreen(); RecomendadorDeporteModule.mostrar(sc); clearScreen(); printBanner(); }
                case "8" -> { clearScreen(); NutricionModule.mostrar(sc); clearScreen(); printBanner(); }
                case "9" -> { LesionDeportivaModule.mostrar(sc); }
                case "0" -> {
                    System.out.println(CYAN + "\n  ¡Hasta pronto! Recuerda: mantén tu motor en forma. 🏎️" + RESET + "\n");
                    running = false;
                }
                default  -> System.out.println(RED + "  Opción inválida. Intenta de nuevo.\n" + RESET);
            }
        }

        sc.close();
    }
    
    
    static void printMenu() {
        System.out.println(BOLD + "  ── MENÚ PRINCIPAL ─────────────────────────────────────" + RESET);
        System.out.println(YELLOW + "  [1]" + RESET + " Sistemas estructurales");
        System.out.println(YELLOW + "  [2]" + RESET + " Energía y combustible");
        System.out.println(YELLOW + "  [3]" + RESET + " Acondicionamiento físico = Mantenimiento");
        System.out.println(YELLOW + "  [4]" + RESET + " Practicar deporte = Pista de carreras");
        System.out.println(YELLOW + "  [5]" + RESET + " Lesiones = Averías");
        System.out.println(YELLOW + "  [6]" + RESET + " Comparador interactivo");
        System.out.println(PURPLE + "  [7]" + RESET + " 🏅 Recomendador de deporte y rutina  " + PURPLE + BOLD + "← NUEVO" + RESET);
        System.out.println(GREEN  + "  [8]" + RESET + " 🥗 Plan nutricional personalizado     " + GREEN  + BOLD + "← NUEVO" + RESET);
        System.out.println(RED    + "  [9]" + RESET + " 🏥 Lesiones deportivas y remedios      " + RED    + BOLD + "← NUEVO" + RESET);
        System.out.println(RED    + "  [0]" + RESET + " Salir");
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
          ║       🏃  CUERPO HUMANO  vs  ?  AUTOMÓVIL  🏃          ║
          ║        Una analogía del acondicionamiento físico         ║
          ╚══════════════════════════════════════════════════════════╝
        """ + RESET);
    }
}
