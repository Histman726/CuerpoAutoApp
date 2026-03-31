/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cuerpoautoapp;

/**
 *
 * @author Hector
 */
public class CombustibleModule {
    
    static final String RESET  = "\033[0m";
    static final String BOLD   = "\033[1m";
    static final String YELLOW = "\033[33m";
    static final String GREEN  = "\033[32m";
    static final String GRAY   = "\033[90m";
    
    
    record Combustible(String nutriente, String tipo, String equivalente, String rol, int octanaje) {}

    static final Combustible[] COMBUSTIBLES = {
        new Combustible("Carbohidratos", "⚡ Rápido",  "Gasolina alto octanaje",  "Energía inmediata para esfuerzo intenso",          95),
        new Combustible("Grasas",        "🐢 Lento",   "Reserva de combustible",  "Energía densa para actividad prolongada",           60),
        new Combustible("Proteínas",     "🔨 Constructor", "Piezas de repuesto",  "Reparación y construcción muscular",                20),
        new Combustible("Agua",          "❄️ Esencial", "Líquido refrigerante",   "Evita el recalentamiento del motor",                 0),
        new Combustible("Vitaminas/Min.", "🔧 Soporte", "Aceite lubricante",      "Mantiene los procesos internos funcionando bien",    0)
    };

    public static void mostrar() {
        System.out.println(YELLOW + BOLD + """
          ┌─────────────────────────────────────────────────────────┐
          │             ⛽  ENERGÍA Y COMBUSTIBLE                   │
          └─────────────────────────────────────────────────────────┘
        """ + RESET);

        for (Combustible c : COMBUSTIBLES) {
            System.out.println("  " + BOLD + c.tipo() + "  " + c.nutriente() + RESET);
            System.out.println("  " + GRAY  + "↳ Equivale a: " + RESET + YELLOW + c.equivalente() + RESET);
            System.out.println("  " + GRAY  + "↳ Función:    " + RESET + c.rol());

            if (c.octanaje() > 0) {
                System.out.print("  " + GRAY + "↳ Potencia:   " + RESET);
                printBarra(c.octanaje(), 100, GREEN);
            }
            System.out.println();
        }

        System.out.println(YELLOW + BOLD + "  ⚠️  Regla de oro:" + RESET);
        System.out.println(YELLOW + """
          Un auto sin gasolina no arranca.
          Un cuerpo sin alimento no rinde.
          Un motor sin refrigerante se funde.
          Un cuerpo sin agua colapsa.
        """ + RESET);
    }

    public static void printBarra(int valor, int maximo, String color) {
        int barras = (int) ((double) valor / maximo * 20);
        System.out.print(color + "[");
        System.out.print("█".repeat(barras));
        System.out.print(" ".repeat(20 - barras));
        System.out.print("] " + valor + "%" + RESET + "\n");
    }
}
