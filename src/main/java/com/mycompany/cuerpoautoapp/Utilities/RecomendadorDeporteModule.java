/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cuerpoautoapp.Utilities;

import com.mycompany.cuerpoautoapp.CuerpoAutoApp;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author Hector
 */
public class RecomendadorDeporteModule {
    
    static final String RESET  = "\033[0m";
    static final String BOLD   = "\033[1m";
    static final String CYAN   = "\033[36m";
    static final String YELLOW = "\033[33m";
    static final String GREEN  = "\033[32m";
    static final String RED    = "\033[31m";
    static final String BLUE   = "\033[34m";
    static final String PURPLE = "\033[35m";
    static final String GRAY   = "\033[90m";
    
    record Deporte(
        String nombre, String emoji,
        String descripcion,
        String[] semana,          // rutina semanal por día
        String[] ejerciciosBase,  // ejercicios de adaptación
        String intensidad,
        String perfilIdeal
    ) {}

    // ── CATÁLOGO DE DEPORTES ─────────────────────────────────────
    static final List<Deporte> DEPORTES = List.of(

        new Deporte("Natación", "🏊",
            "Deporte completo de bajo impacto articular, ideal para todas las edades.",
            new String[]{
                "Lunes    │ Técnica: estilo crol 20 min + patada con tabla 10 min",
                "Martes   │ Descanso activo: caminar 30 min",
                "Miércoles│ Resistencia: 30 min estilo libre continuo",
                "Jueves   │ Descanso total",
                "Viernes  │ Mixto: crol + espalda + pecho 40 min",
                "Sábado   │ Juego libre en agua 30 min",
                "Domingo  │ Descanso"
            },
            new String[]{
                "Plancha abdominal 3×20 seg  → estabilidad de núcleo",
                "Sentadillas 3×15            → fuerza de piernas",
                "Remo con banda elástica 3×15→ fuerza de jalón (espalda)",
                "Rotación de hombros 2×20    → movilidad articular",
                "Patada horizontal en borde  → coordinación acuática"
            },
            "MODERADA", "Cualquier IMC, adultos mayores, lesiones articulares"
        ),

        new Deporte("Fútbol", "⚽",
            "Deporte de equipo que combina resistencia, velocidad y habilidad técnica.",
            new String[]{
                "Lunes    │ Técnica: conducción y pase 45 min",
                "Martes   │ Físico: sprints 10×30m + cardio 20 min",
                "Miércoles│ Descanso activo: stretching 30 min",
                "Jueves   │ Fuerza: sentadillas, zancadas, core 45 min",
                "Viernes  │ Partido o rondo técnico 60 min",
                "Sábado   │ Fútbol recreativo",
                "Domingo  │ Descanso total"
            },
            new String[]{
                "Sprint 30m × 8 series       → velocidad de arranque",
                "Sentadilla búlgara 3×12      → fuerza unilateral de piernas",
                "Salto al cajón 3×10          → potencia explosiva",
                "Core: plancha lateral 3×20s  → estabilidad de tronco",
                "Movilidad de cadera: círculos y apertura 2×15"
            },
            "ALTA", "IMC normal, jóvenes y adultos hasta 45 años"
        ),

        new Deporte("Ciclismo", "🚴",
            "Cardio de bajo impacto con gran beneficio cardiovascular y muscular de piernas.",
            new String[]{
                "Lunes    │ Rodaje suave 45 min (zona 2 de FC)",
                "Martes   │ Fuerza: prensa de piernas + peso muerto 40 min",
                "Miércoles│ Intervalos: 5× (3 min duro / 2 min suave)",
                "Jueves   │ Descanso o stretching 20 min",
                "Viernes  │ Rodaje medio 60 min ritmo constante",
                "Sábado   │ Salida larga 90-120 min",
                "Domingo  │ Descanso"
            },
            new String[]{
                "Prensa de piernas 4×15       → base muscular para pedaleo",
                "Isquiotibiales con banda 3×12→ equilibrio muscular",
                "Peso muerto rumano 3×10      → cadena posterior",
                "Plancha frontal 3×30 seg     → core para postura en bici",
                "Estiramiento de cuádriceps e isquiotibiales diario"
            },
            "MODERADA-ALTA", "Sobrepeso leve, adultos, problemas de rodilla"
        ),

        new Deporte("Yoga / Pilates", "🧘",
            "Disciplina de fuerza, flexibilidad y control mental. Ideal como complemento o deporte principal.",
            new String[]{
                "Lunes    │ Yoga: saludo al sol 20 min + poses de equilibrio",
                "Martes   │ Pilates: serie de suelo (100, roll-up, piernas) 40 min",
                "Miércoles│ Yoga restaurativo: posturas 5 min c/u, 45 min total",
                "Jueves   │ Descanso activo: caminata 30 min",
                "Viernes  │ Pilates con banda: core y cadera 40 min",
                "Sábado   │ Clase grupal o vinyasa flow 60 min",
                "Domingo  │ Meditación + stretching pasivo 20 min"
            },
            new String[]{
                "Cat-cow (gato-vaca) 2×10     → movilidad de columna",
                "Puente de glúteos 3×15       → activación posterior",
                "Perro boca abajo 5 respiraciones × 5 series",
                "Plancha baja 3×20 seg        → conexión core-respiración",
                "Postura del niño (balasana) diaria para recuperación"
            },
            "BAJA-MODERADA", "Todos los perfiles, especialmente sedentarios y adultos mayores"
        ),

        new Deporte("Running / Atletismo", "🏃",
            "Deporte accesible con alto impacto cardiovascular y mental.",
            new String[]{
                "Lunes    │ Rodaje suave 30 min (conversación posible)",
                "Martes   │ Fuerza: sentadillas, lunges, pantorrillas 40 min",
                "Miércoles│ Intervalos: 6× 400m con 90 seg de recuperación",
                "Jueves   │ Descanso o yoga 30 min",
                "Viernes  │ Rodaje medio 45 min + strides finales",
                "Sábado   │ Long run: 60-90 min ritmo cómodo",
                "Domingo  │ Descanso total"
            },
            new String[]{
                "Sentadilla profunda 4×12     → fuerza de piernas y cadera",
                "Zancadas alternas 3×10c/lado → estabilidad unilateral",
                "Elevación de pantorrillas 3×20→ fuerza para propulsión",
                "Hip thrust 3×15              → glúteos (motor del running)",
                "Ejercicios de técnica: A-skip, B-skip, high knees"
            },
            "ALTA", "IMC normal o leve sobrepeso, jóvenes y adultos hasta 50 años"
        ),

        new Deporte("Gimnasio / Musculación", "🏋️",
            "Entrenamiento de fuerza progresiva para desarrollo muscular y composición corporal.",
            new String[]{
                "Lunes    │ Pecho + tríceps: press, vuelos, fondos 50 min",
                "Martes   │ Espalda + bíceps: dominadas, remo, curl 50 min",
                "Miércoles│ Piernas: sentadilla, prensa, extensiones 60 min",
                "Jueves   │ Descanso activo: cardio suave 30 min",
                "Viernes  │ Hombros + core: press militar, elevaciones, plancha",
                "Sábado   │ Cuerpo completo funcional 45 min",
                "Domingo  │ Descanso total"
            },
            new String[]{
                "Sentadilla con barra 5×5     → movimiento rey del gimnasio",
                "Press de banca 4×8           → fuerza de empuje",
                "Peso muerto 4×5              → cadena posterior completa",
                "Dominadas asistidas 3×8      → fuerza de jalón",
                "Plancha + hollow body 3×30s  → core funcional"
            },
            "MODERADA-ALTA", "Bajo peso, sobrepeso, adultos que buscan composición corporal"
        ),

        new Deporte("Artes Marciales / Boxeo", "🥊",
            "Combina fuerza, agilidad, coordinación y disciplina mental.",
            new String[]{
                "Lunes    │ Técnica: guardia, jabs, crosses 45 min",
                "Martes   │ Físico: cuerda, burpees, abdominales 40 min",
                "Miércoles│ Sparring o saco 3× 3 min con descanso 1 min",
                "Jueves   │ Descanso activo: movilidad y stretching",
                "Viernes  │ Combinaciones técnicas + cardio 50 min",
                "Sábado   │ Entrenamiento completo con sparring 60 min",
                "Domingo  │ Descanso total"
            },
            new String[]{
                "Saltar la cuerda 3×3 min     → coordinación y cardio",
                "Burpees 4×10                 → acondicionamiento total",
                "Flexiones con palmada 3×8    → potencia de empuje",
                "Russian twist 3×20           → rotación de tronco",
                "Shadow boxing 3×2 min        → técnica y ritmo"
            },
            "ALTA", "IMC normal, jóvenes y adultos hasta 40 años, buen estado base"
        ),

        new Deporte("Caminata / Nordic Walking", "🚶",
            "La disciplina más accesible y sostenible para iniciar un estilo de vida activo.",
            new String[]{
                "Lunes    │ Caminata suave 30 min al aire libre",
                "Martes   │ Caminata con bastones (nordic) 40 min",
                "Miércoles│ Descanso o stretching 20 min",
                "Jueves   │ Caminata con elevación (colina o escaleras) 35 min",
                "Viernes  │ Caminata rápida (paso vigoroso) 40 min",
                "Sábado   │ Ruta larga 60-90 min con paisaje",
                "Domingo  │ Descanso o caminata muy suave"
            },
            new String[]{
                "Elevación de talones sentado 3×20 → activar piernas sin impacto",
                "Marcha en sitio 3×1 min           → calentamiento articular",
                "Estocadas suaves 2×10             → movilidad de cadera",
                "Extensión de brazos con banda 2×15→ postura al caminar",
                "Respiración diafragmática 5 min   → base del cardio"
            },
            "BAJA", "Todos los perfiles, ideal para obesidad, adultos mayores y principiantes"
        )
    );

    // ── LÓGICA DE RECOMENDACIÓN ───────────────────────────────────
    static List<Deporte> recomendar(PerfilFisico p) {
        String imc = p.categoriaIMC();
        String edad = p.grupoEdad();
        List<Deporte> resultado = new ArrayList<>();

        // Reglas de selección por perfil
        resultado.addAll(switch (imc) {
            case "OBESIDAD"   -> DEPORTES.stream()
                    .filter(d -> d.intensidad().equals("BAJA") ||
                                 d.nombre().equals("Natación") ||
                                 d.nombre().equals("Ciclismo"))
                    .toList();
            case "SOBREPESO"  -> DEPORTES.stream()
                    .filter(d -> !d.intensidad().equals("ALTA") ||
                                 d.nombre().equals("Ciclismo"))
                    .toList();
            case "BAJO_PESO"  -> DEPORTES.stream()
                    .filter(d -> d.nombre().equals("Gimnasio / Musculación") ||
                                 d.nombre().equals("Natación") ||
                                 d.nombre().equals("Yoga / Pilates"))
                    .toList();
            default -> DEPORTES.stream()
                    .filter(d -> !d.nombre().equals("Caminata / Nordic Walking"))
                    .toList();
        });

        // Filtro adicional por edad
        if (edad.equals("ADULTO_MAYOR") || edad.equals("SENIOR")) {
            resultado = resultado.stream()
                .filter(d -> !d.intensidad().equals("ALTA"))
                .toList();
            if (resultado.isEmpty()) resultado = List.of(DEPORTES.get(3), DEPORTES.get(7));
        }

        // Limitar a las 3 más relevantes
        return resultado.stream().limit(3).toList();
    }

    // ── VISTA ─────────────────────────────────────────────────────
    public static void mostrar(Scanner sc) {
        System.out.println(PURPLE + BOLD + """
          ┌─────────────────────────────────────────────────────────┐
          │     🏅  RECOMENDADOR DE DEPORTE Y RUTINA                │
          └─────────────────────────────────────────────────────────┘
        """ + RESET);

        PerfilFisico perfil = capturarPerfil(sc);
        if (perfil == null) return;

        imprimirResumenPerfil(perfil);

        List<Deporte> recomendados = recomendar(perfil);

        System.out.println(BOLD + "\n  🎯 Deportes recomendados para tu perfil:\n" + RESET);
        for (int i = 0; i < recomendados.size(); i++) {
            Deporte d = recomendados.get(i);
            System.out.println("  " + YELLOW + "[" + (i + 1) + "]" + RESET +
                    " " + d.emoji() + "  " + BOLD + d.nombre() + RESET +
                    GRAY + "  (" + d.intensidad() + ")" + RESET);
            System.out.println("      " + d.descripcion());
        }

        System.out.println(RED + "\n  [0] Volver" + RESET);
        System.out.print("\n  Elige un deporte para ver la rutina completa: ");
        String entrada = sc.nextLine().trim();

        if (entrada.equals("0")) return;

        try {
            int idx = Integer.parseInt(entrada) - 1;
            if (idx >= 0 && idx < recomendados.size()) {
                imprimirRutina(recomendados.get(idx), perfil);
                CuerpoAutoApp.pause(sc);
            } else {
                System.out.println(RED + "  Opción inválida." + RESET);
            }
        } catch (NumberFormatException e) {
            System.out.println(RED + "  Opción inválida." + RESET);
        }
    }

    static PerfilFisico capturarPerfil(Scanner sc) {
        try {
            System.out.print("  Peso (kg):      ");
            double peso = Double.parseDouble(sc.nextLine().trim());

            System.out.print("  Altura (m):     ");
            double altura = Double.parseDouble(sc.nextLine().trim());

            System.out.print("  Edad (años):    ");
            int edad = Integer.parseInt(sc.nextLine().trim());

            System.out.print("  Sexo (H/M):     ");
            String sexo = sc.nextLine().trim().toUpperCase();
            if (!sexo.equals("H") && !sexo.equals("M")) sexo = "H";

            if (peso <= 0 || altura <= 0 || edad <= 0) throw new IllegalArgumentException();
            return new PerfilFisico(peso, altura, edad, sexo);

        } catch (IllegalArgumentException e) {
            System.out.println(RED + "  Datos inválidos. Regresando al menú.\n" + RESET);
            return null;
        }
    }

    static void imprimirResumenPerfil(PerfilFisico p) {
        String colorIMC = switch (p.categoriaIMC()) {
            case "BAJO_PESO"  -> BLUE;
            case "NORMAL"     -> GREEN;
            case "SOBREPESO"  -> YELLOW;
            default           -> RED;
        };

        System.out.println("\n  " + BOLD + "── Tu perfil ───────────────────────────────────" + RESET);
        System.out.printf("  IMC: %s%.1f  (%s)%s%n", colorIMC + BOLD, p.imc(), p.etiquetaIMC(), RESET);
        System.out.printf("  TMB: %.0f kcal/día  (calorías en reposo total)%n", p.tmb());
        System.out.printf("  Peso ideal aprox.: %.1f kg  (diferencia: %+.1f kg)%n",
                p.pesoIdeal(), p.diferenciaPesoIdeal());
        System.out.printf("  Grupo de edad: %s%n", p.grupoEdad());
        System.out.println("  " + BOLD + "─────────────────────────────────────────────────" + RESET);
    }

    static void imprimirRutina(Deporte d, PerfilFisico p) {
        System.out.println("\n" + CYAN + BOLD + "  ══ " + d.emoji() + " " + d.nombre().toUpperCase() + " ══" + RESET);
        System.out.println(GRAY + "  " + d.descripcion() + RESET);
        System.out.println(GRAY + "  Perfil ideal: " + d.perfilIdeal() + RESET);

        System.out.println("\n  " + BOLD + "📅 RUTINA SEMANAL DE ADAPTACIÓN:" + RESET);
        for (String dia : d.semana()) {
            System.out.println("  " + YELLOW + "│" + RESET + " " + dia);
        }

        System.out.println("\n  " + BOLD + "🔨 EJERCICIOS BASE DE ADAPTACIÓN:" + RESET);
        for (String ej : d.ejerciciosBase()) {
            System.out.println("  " + GREEN + "✓" + RESET + " " + ej);
        }

        // Nota personalizada según IMC
        System.out.println("\n  " + PURPLE + BOLD + "💬 Nota para tu perfil (" + p.etiquetaIMC() + "):" + RESET);
        String nota = switch (p.categoriaIMC()) {
            case "BAJO_PESO"  -> "Prioriza la alimentación proteica para ganar masa muscular mientras entrenas.\n    No vayas al límite en las primeras 4 semanas.";
            case "NORMAL"     -> "Tu cuerpo está en un rango óptimo para progresar rápidamente en este deporte.\n    Sigue el plan y aumenta la intensidad cada 3-4 semanas.";
            case "SOBREPESO"  -> "Las primeras 6 semanas son de adaptación. No te sobreexijas.\n    Combina este deporte con el plan nutricional para mejores resultados.";
            default           -> "Empieza muy gradualmente. Los primeros 2 meses son solo adaptación.\n    El objetivo inicial es el movimiento, no la intensidad.";
        };
        System.out.println("  " + PURPLE + nota + RESET);
    }
}
