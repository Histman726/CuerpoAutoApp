/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cuerpoautoapp;

/**
 *
 * @author Hector
 */
public class SistemasModule {
    
    static final String RESET  = "\033[0m";
    static final String BOLD   = "\033[1m";
    static final String CYAN   = "\033[36m";
    static final String GREEN  = "\033[32m";
    static final String GRAY   = "\033[90m";
    
    record Analogia(String cuerpo, String icono, String auto, String descripcion) {}

    static final Analogia[] SISTEMAS = {
        new Analogia("Esqueleto",              "🦴", "Chasis / Carrocería",         "Estructura base que soporta todo el peso y protege órganos internos."),
        new Analogia("Músculos",               "💪", "Motor",                       "Generan la fuerza y el movimiento propulsando al sistema."),
        new Analogia("Articulaciones",         "🔩", "Suspensión y rótulas",        "Permiten el movimiento controlado absorbiendo impactos."),
        new Analogia("Tendones y ligamentos",  "🪢", "Correas y cadenas de transmisión", "Conectan y transmiten fuerza entre los componentes principales."),
        new Analogia("Piel",                   "🛡️", "Pintura y carrocería exterior","Primera barrera de protección contra el entorno exterior."),
        new Analogia("Sistema nervioso",       "⚡", "Cableado eléctrico / ECU",    "Red de señales que coordina y controla todos los demás sistemas."),
        new Analogia("Cerebro",                "🧠", "Computadora ECU",             "Centro de control que procesa información y toma decisiones en tiempo real.")
    };

    public static void mostrar() {
        System.out.println(CYAN + BOLD + """
          ┌─────────────────────────────────────────────────────────┐
          │           ⚙️  SISTEMAS ESTRUCTURALES                    │
          └─────────────────────────────────────────────────────────┘
        """ + RESET);

        System.out.printf("  %-28s  %-30s%n",
                BOLD + "CUERPO HUMANO" + RESET,
                BOLD + "AUTOMÓVIL" + RESET);
        System.out.println("  " + "─".repeat(60));

        for (Analogia a : SISTEMAS) {
            System.out.printf("  %s %-26s  %s %-28s%n",
                    a.icono(), a.cuerpo(),
                    "🔧", a.auto());
            System.out.println(GRAY + "     " + a.descripcion() + RESET);
            System.out.println();
        }

        System.out.println(GREEN + BOLD + "  💡 Conclusión:" + RESET);
        System.out.println(GREEN + """
          Así como un chasis dañado compromete todo el vehículo,
          un esqueleto con baja densidad ósea limita radicalmente
          el rendimiento físico. ¡La estructura lo es todo!
        """ + RESET);
    }
}
