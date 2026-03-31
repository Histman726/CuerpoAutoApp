/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cuerpoautoapp;

/**
 *
 * @author Hector
 */
public class LesionesModule {
    
    static final String RESET  = "\033[0m";
    static final String BOLD   = "\033[1m";
    static final String YELLOW = "\033[33m";
    static final String GREEN  = "\033[32m";
    static final String RED    = "\033[31m";
    static final String PURPLE = "\033[35m";
    static final String GRAY   = "\033[90m";
    
    record Averia(String lesion, String averia, String gravedad, String recuperacion) {}

    // gravedad: LEVE | MODERADA | GRAVE
    static final Averia[] AVERIAS = {
        new Averia("Esguince de tobillo",         "Pinchazo de llanta",                "LEVE",    "1-6 semanas de reposo y fisioterapia"),
        new Averia("Desgarro muscular leve",      "Correa de transmisión desgastada",  "LEVE",    "2-4 semanas con reposo relativo"),
        new Averia("Fractura de estrés",          "Fisura en el chasis",               "MODERADA","6-12 semanas de inmovilización"),
        new Averia("Ruptura de ligamento cruzado","Rotura de correa de distribución",  "GRAVE",   "6-12 meses, posiblemente cirugía"),
        new Averia("Golpe de calor",              "Recalentamiento del motor",         "GRAVE",   "Urgencia médica, recuperación inmediata"),
        new Averia("Artritis / cartílago desgastado","Frenos y discos desgastados",    "CRÓNICA", "Manejo crónico, no tiene cura total"),
        new Averia("Lesión postural / espalda",   "Desalineación de ruedas",           "MODERADA","Fisioterapia + corrección de postura"),
        new Averia("Fatiga crónica / sobreentrenamiento","Motor quemado por exceso",   "MODERADA","Descanso prolongado + nutrición")
    };

    public static void mostrar() {
        System.out.println(RED + BOLD + """
          ┌─────────────────────────────────────────────────────────┐
          │              🔴  LESIONES = AVERÍAS                     │
          └─────────────────────────────────────────────────────────┘
        """ + RESET);

        System.out.printf("  %-34s %-32s %-10s%n",
                BOLD + "LESIÓN HUMANA" + RESET,
                BOLD + "AVERÍA DEL AUTO" + RESET,
                BOLD + "GRAVEDAD" + RESET);
        System.out.println("  " + "─".repeat(78));

        for (Averia a : AVERIAS) {
            String colorGravedad = switch (a.gravedad()) {
                case "LEVE"     -> GREEN;
                case "MODERADA" -> YELLOW;
                case "GRAVE"    -> RED;
                case "CRÓNICA"  -> PURPLE;
                default         -> RESET;
            };

            System.out.printf("  %-34s %-32s %s%-10s%s%n",
                    a.lesion(), a.averia(),
                    colorGravedad + BOLD, a.gravedad(), RESET);
            System.out.println(GRAY + "     Recuperación: " + RESET + a.recuperacion());
            System.out.println();
        }

        System.out.println(GREEN + BOLD + "  ✅ Prevención = Mantenimiento preventivo:" + RESET);
        System.out.println(GREEN + """
          Calentar antes de ejercitarte    → No arrancar el motor en frío
          Descansar entre entrenamientos   → Tiempo en taller entre carreras
          Hidratarse bien                  → Verificar niveles de líquidos
          Técnica correcta al ejercitarte  → Manejo responsable del vehículo
        """ + RESET);
    }
    
}
