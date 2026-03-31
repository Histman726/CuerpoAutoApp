/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cuerpoautoapp;

/**
 *
 * @author Hector
 */
public class DeporteModule {
    
    static final String RESET  = "\033[0m";
    static final String BOLD   = "\033[1m";
    static final String CYAN   = "\033[36m";
    static final String YELLOW = "\033[33m";
    static final String RED    = "\033[31m";
    static final String PURPLE = "\033[35m";
    static final String GRAY   = "\033[90m";
    
    record ComponenteDeporte(String cuerpo, String emoji, String auto, String rol) {}

    static final ComponenteDeporte[] COMPONENTES = {
        new ComponenteDeporte("Corazón",   "❤️",  "Motor principal",      "Aumenta RPM para bombear más sangre y oxígeno a los músculos."),
        new ComponenteDeporte("Pulmones",  "🫁",  "Turbocompresor",       "Inyectan más oxígeno al sistema para combustión de alta potencia."),
        new ComponenteDeporte("Cerebro",   "🧠",  "Computadora ECU",      "Coordina velocidad, equilibrio, reflejos y decisiones en tiempo real."),
        new ComponenteDeporte("Músculos",  "💪",  "Pistones del motor",   "Generan potencia contráctil en ciclos repetitivos de esfuerzo."),
        new ComponenteDeporte("Huesos",    "🦴",  "Chasis de carrera",    "Soportan impactos y cargas extremas durante el rendimiento deportivo."),
        new ComponenteDeporte("Tendones",  "🪢",  "Transmisión",          "Transfieren la fuerza muscular al esqueleto de forma eficiente."),
        new ComponenteDeporte("Sangre",    "🩸",  "Sistema de combustible","Transporta energía, oxígeno y elimina desechos metabólicos."),
        new ComponenteDeporte("Sudor",     "💧",  "Sistema de refrigeración", "Evita el sobrecalentamiento durante el esfuerzo máximo.")
    };

    public static void mostrar() {
        System.out.println(RED + BOLD + """
          ┌─────────────────────────────────────────────────────────┐
          │         🏎️  DEPORTE = LLEVAR EL AUTO A LA PISTA         │
          └─────────────────────────────────────────────────────────┘
        """ + RESET);

        System.out.println(GRAY + "  El deporte es la PRUEBA DE RENDIMIENTO donde todos");
        System.out.println("  los sistemas trabajan al límite de su capacidad.\n" + RESET);

        for (ComponenteDeporte c : COMPONENTES) {
            System.out.printf("  %s  %-18s" + GRAY + " →  " + RESET + "%-28s%n",
                    c.emoji(), BOLD + c.cuerpo() + RESET, CYAN + c.auto() + RESET);
            System.out.println(GRAY + "       " + c.rol() + RESET);
            System.out.println();
        }

        System.out.println(PURPLE + BOLD + "  🏆 Los 3 tipos de 'carreras':" + RESET);
        System.out.println(PURPLE + """
          Sprint (100m)         → Arranque en frío, potencia máxima, combustible rápido
          Fondo (maratón)       → Eficiencia a largo plazo, combustible sostenido
          Deporte de equipo     → Red de comunicación entre componentes coordinados
        """ + RESET);

        System.out.println(YELLOW + BOLD + "  💡 Dato clave:" + RESET);
        System.out.println(YELLOW + """
          Un atleta de élite tiene el corazón tan eficiente que late
          40-50 veces por minuto en reposo vs 60-100 de una persona sedentaria.
          Es como un motor que consume menos combustible por kilómetro recorrido.
        """ + RESET);
    }
}
