/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cuerpoautoapp;

public class AcondicionamientoModule {
    
    static final String RESET  = "\033[0m";
    static final String BOLD   = "\033[1m";
    static final String CYAN   = "\033[36m";
    static final String YELLOW = "\033[33m";
    static final String GREEN  = "\033[32m";
    static final String RED    = "\033[31m";
    static final String GRAY   = "\033[90m";
    
    record Ejercicio(String tipo, String emoji, String equivalenteAuto, String beneficio, String frecuencia) {}

    static final Ejercicio[] EJERCICIOS = {
        new Ejercicio("Entrenamiento de fuerza", "🏋️",
                "Upgrade del motor (más cilindros)",
                "Aumenta masa muscular, potencia y metabolismo basal",
                "2-4 veces por semana"),
        new Ejercicio("Cardio / Resistencia", "🏃",
                "Mejorar eficiencia de combustible",
                "Fortalece el corazón, mejora VO2 max y quema grasa",
                "3-5 veces por semana"),
        new Ejercicio("Flexibilidad / Movilidad", "🧘",
                "Alineación y calibración de suspensión",
                "Previene lesiones, mejora rango de movimiento",
                "Diario idealmente"),
        new Ejercicio("Descanso y sueño", "😴",
                "Tiempo en taller para reparaciones",
                "Reconstruye músculo, consolida memoria motora",
                "7-9 horas por noche"),
        new Ejercicio("Entrenamiento HIIT", "🔥",
                "Modo turbo / nitro",
                "Maximiza quema calórica y adaptaciones cardiovasculares",
                "1-2 veces por semana"),
        new Ejercicio("Calentamiento", "🌡️",
                "Precalentamiento del motor",
                "Prepara articulaciones y músculos para el esfuerzo",
                "Antes de cada sesión")
    };

    public static void mostrar() {
        System.out.println(GREEN + BOLD + """
          ┌─────────────────────────────────────────────────────────┐
          │       🔧  ACONDICIONAMIENTO = MANTENIMIENTO             │
          └─────────────────────────────────────────────────────────┘
        """ + RESET);

        System.out.println(GRAY + "  Un auto de alto rendimiento requiere mantenimiento regular.");
        System.out.println("  Un cuerpo de alto rendimiento requiere ejercicio constante.\n" + RESET);

        for (int i = 0; i < EJERCICIOS.length; i++) {
            Ejercicio e = EJERCICIOS[i];
            System.out.println("  " + BOLD + (i + 1) + ". " + e.emoji() + "  " + e.tipo() + RESET);
            System.out.println("     " + CYAN   + "Equivale a: " + RESET + e.equivalenteAuto());
            System.out.println("     " + GREEN  + "Beneficio:  " + RESET + e.beneficio());
            System.out.println("     " + YELLOW + "Frecuencia: " + RESET + e.frecuencia());
            System.out.println();
        }

        System.out.println(RED + BOLD + "  ⚠️  ¿Qué pasa si NO haces mantenimiento?" + RESET);
        System.out.println(RED + """
          Un auto que NUNCA se usa → se oxida y las partes se atrofian.
          Un cuerpo sedentario   → pierde masa muscular, densidad ósea
                                   y capacidad cardiovascular.

          Sin embargo: un auto sobreexigido sin descanso → se rompe.
          Un cuerpo sin recuperación → lesiones por sobreentrenamiento.
        """ + RESET);
    }
}
