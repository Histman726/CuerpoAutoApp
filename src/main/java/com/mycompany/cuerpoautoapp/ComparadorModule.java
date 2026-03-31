/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cuerpoautoapp;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class ComparadorModule {
    
    static final String RESET  = "\033[0m";
    static final String BOLD   = "\033[1m";
    static final String CYAN   = "\033[36m";
    static final String YELLOW = "\033[33m";
    static final String GREEN  = "\033[32m";
    static final String RED    = "\033[31m";
    static final String BLUE   = "\033[34m";
    
    record Item(String clave, String cuerpo, String auto, String detalle) {}

    static final List<Item> ITEMS = List.of(
        new Item("corazon",      "Corazón",              "Motor V8",                   "El corazón bombea ~5 litros de sangre por minuto en reposo; un atleta llega a 35 L/min."),
        new Item("pulmones",     "Pulmones",             "Turbocompresor",             "Capacidad pulmonar media: 6L. Los atletas pueden superar los 7L con entrenamiento."),
        new Item("huesos",       "Esqueleto (206 huesos)","Chasis de acero/aluminio",  "Huesos más densos que el acero a igual volumen, pero 5 veces más ligeros."),
        new Item("musculo",      "Músculo esquelético",  "Motor: cilindros activos",   "El cuerpo tiene ~600 músculos; un F1 tiene 8-12 cilindros trabajando en sincronía."),
        new Item("cerebro",      "Cerebro + médula",     "ECU + sensores OBD",         "El cerebro procesa ~11 millones de bits/segundo; la ECU procesa millones de señales/s."),
        new Item("sangre",       "Sistema circulatorio", "Sistema de combustible+aceite","~95,000 km de vasos sanguíneos; suficiente para rodear la Tierra 2.5 veces."),
        new Item("grasa",        "Tejido adiposo",       "Tanque de reserva",          "1 kg de grasa = ~7,700 kcal ≈ 9,000 km de autonomía energética a ritmo moderado."),
        new Item("adn",          "ADN / Genética",       "Diseño de fábrica",          "Predispone a rendimiento, igual que un Ferrari tiene ventajas de diseño sobre un Sedan.")
    );

    public static void mostrar(Scanner sc) {
        boolean volviendo = false;

        while (!volviendo) {
            System.out.println(BLUE + BOLD + """
              ┌─────────────────────────────────────────────────────────┐
              │          🔍  COMPARADOR INTERACTIVO                     │
              │         Escribe una clave para comparar                 │
              └─────────────────────────────────────────────────────────┘
            """ + RESET);

            System.out.println("  Claves disponibles:\n");
            for (Item item : ITEMS) {
                System.out.printf("  " + YELLOW + "%-16s" + RESET + " %s  ↔  %s%n",
                        "[" + item.clave() + "]", item.cuerpo(), item.auto());
            }

            System.out.println(RED + "\n  [0] Volver al menú principal" + RESET);
            System.out.print("\n  Ingresa una clave: ");
            String entrada = sc.nextLine().trim().toLowerCase();

            if (entrada.equals("0")) {
                volviendo = true;
                CuerpoAutoApp.clearScreen();
                CuerpoAutoApp.printBanner();
            } else {
                Optional<Item> encontrado = ITEMS.stream()
                        .filter(i -> i.clave().equals(entrada))
                        .findFirst();

                if (encontrado.isPresent()) {
                    mostrarDetalle(encontrado.get());
                } else {
                    System.out.println(RED + "\n  ✗ Clave no reconocida. Intenta de nuevo.\n" + RESET);
                }
            }
        }
    }

    static void mostrarDetalle(Item item) {
        System.out.println("\n  " + "═".repeat(56));
        System.out.println("  " + BOLD + CYAN + "🏃 CUERPO:  " + RESET + BOLD + item.cuerpo() + RESET);
        System.out.println("  " + BOLD + YELLOW + "🚗 AUTO:    " + RESET + BOLD + item.auto()  + RESET);
        System.out.println("  " + "─".repeat(56));
        System.out.println("  " + GREEN + item.detalle() + RESET);
        System.out.println("  " + "═".repeat(56) + "\n");
    }
}
