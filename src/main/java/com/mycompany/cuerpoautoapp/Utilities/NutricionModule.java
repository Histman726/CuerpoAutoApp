/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cuerpoautoapp.Utilities;

import com.mycompany.cuerpoautoapp.CombustibleModule;
import com.mycompany.cuerpoautoapp.CuerpoAutoApp;
import java.util.Scanner;

/**
 *
 * @author Hector
 */
public class NutricionModule {
    
    static final String RESET  = "\033[0m";
    static final String BOLD   = "\033[1m";
    static final String CYAN   = "\033[36m";
    static final String YELLOW = "\033[33m";
    static final String GREEN  = "\033[32m";
    static final String RED    = "\033[31m";
    static final String PURPLE = "\033[35m";
    static final String GRAY   = "\033[90m";
    
    record PlanNutricional(
        String nombre,
        String objetivo,
        String[] macros,
        String[] desayuno,
        String[] almuerzo,
        String[] cena,
        String[] snacks,
        String[] alimentos,
        String[] evitar,
        String[] consejos
    ) {}

    // Niveles de actividad para calcular TDEE
    enum Actividad {
        SEDENTARIO     ("Sedentario (sin ejercicio)",          1.2),
        LIGERO         ("Ligero (1-2 días/semana)",            1.375),
        MODERADO       ("Moderado (3-4 días/semana)",          1.55),
        ACTIVO         ("Activo (5-6 días/semana)",            1.725),
        MUY_ACTIVO     ("Muy activo (2x día o atleta)",        1.9);

        final String etiqueta;
        final double factor;
        Actividad(String e, double f) { this.etiqueta = e; this.factor = f; }
    }

    enum Objetivo {
        PERDER_PESO    ("Perder peso / grasa",        -500),
        MANTENER       ("Mantener figura actual",        0),
        GANAR_MASA     ("Ganar músculo / masa",        +400),
        DEFINIR        ("Definir y tonificar",         -200);

        final String etiqueta;
        final int ajusteKcal;
        Objetivo(String e, int a) { this.etiqueta = e; this.ajusteKcal = a; }
    }

    public static void mostrar(Scanner sc) {
        System.out.println(GREEN + BOLD + """
          ┌─────────────────────────────────────────────────────────┐
          │         🥗  PLAN NUTRICIONAL PERSONALIZADO              │
          │     Con o sin ejercicio · Basado en tu perfil           │
          └─────────────────────────────────────────────────────────┘
        """ + RESET);

        // Capturar perfil
        PerfilFisico perfil = RecomendadorDeporteModule.capturarPerfil(sc);
        if (perfil == null) return;

        RecomendadorDeporteModule.imprimirResumenPerfil(perfil);

        // Capturar nivel de actividad
        System.out.println("\n  " + BOLD + "¿Cuál es tu nivel de actividad física actual?" + RESET);
        Actividad[] actividades = Actividad.values();
        for (int i = 0; i < actividades.length; i++) {
            System.out.println("  " + YELLOW + "[" + (i + 1) + "]" + RESET + " " + actividades[i].etiqueta);
        }
        System.out.print("  Elige: ");
        Actividad actividad = actividades[0];
        try {
            int idx = Integer.parseInt(sc.nextLine().trim()) - 1;
            if (idx >= 0 && idx < actividades.length) actividad = actividades[idx];
        } catch (NumberFormatException ignored) {}

        // Capturar objetivo
        System.out.println("\n  " + BOLD + "¿Cuál es tu objetivo?" + RESET);
        Objetivo[] objetivos = Objetivo.values();
        for (int i = 0; i < objetivos.length; i++) {
            System.out.println("  " + CYAN + "[" + (i + 1) + "]" + RESET + " " + objetivos[i].etiqueta);
        }
        System.out.print("  Elige: ");
        Objetivo objetivo = Objetivo.MANTENER;
        try {
            int idx = Integer.parseInt(sc.nextLine().trim()) - 1;
            if (idx >= 0 && idx < objetivos.length) objetivo = objetivos[idx];
        } catch (NumberFormatException ignored) {}

        // Calcular calorías
        double tdee = perfil.tmb() * actividad.factor;
        double calObjetivo = tdee + objetivo.ajusteKcal;

        // Calcular macros en gramos
        double[] macros = calcularMacros(calObjetivo, objetivo, perfil);

        // Mostrar plan
        imprimirPlan(perfil, actividad, objetivo, tdee, calObjetivo, macros, sc);
    }

    static double[] calcularMacros(double calorias, Objetivo obj, PerfilFisico p) {
        // Retorna [proteínas g, carbos g, grasas g]
        double proteinas, carbos, grasas;

        switch (obj) {
            case PERDER_PESO -> {
                proteinas = p.peso() * 2.2;
                grasas    = calorias * 0.25 / 9;
                carbos    = (calorias - (proteinas * 4) - (grasas * 9)) / 4;
            }
            case GANAR_MASA -> {
                proteinas = p.peso() * 2.5;
                carbos    = calorias * 0.50 / 4;
                grasas    = (calorias - (proteinas * 4) - (carbos * 4)) / 9;
            }
            case DEFINIR -> {
                proteinas = p.peso() * 2.4;
                grasas    = calorias * 0.28 / 9;
                carbos    = (calorias - (proteinas * 4) - (grasas * 9)) / 4;
            }
            default -> { // MANTENER
                proteinas = p.peso() * 1.8;
                carbos    = calorias * 0.45 / 4;
                grasas    = (calorias - (proteinas * 4) - (carbos * 4)) / 9;
            }
        }

        // Evitar negativos
        carbos    = Math.max(carbos, 50);
        grasas    = Math.max(grasas, 30);
        proteinas = Math.max(proteinas, 50);

        return new double[]{ proteinas, carbos, grasas };
    }

    static void imprimirPlan(PerfilFisico p, Actividad act, Objetivo obj,
                              double tdee, double calObj, double[] macros, Scanner sc) {

        System.out.println("\n" + GREEN + BOLD);
        System.out.println("  ╔══════════════════════════════════════════════════════════╗");
        System.out.println("  ║              📊  TU PLAN NUTRICIONAL                    ║");
        System.out.println("  ╚══════════════════════════════════════════════════════════╝" + RESET);

        // Calorías
        System.out.printf("%n  %-30s %s%.0f kcal/día%s%n", "Calorías de mantenimiento (TDEE):", GRAY, tdee, RESET);
        System.out.printf("  %-30s %s%.0f kcal/día%s%n",   "🎯 Tu objetivo calórico:",          GREEN + BOLD, calObj, RESET);
        if (obj.ajusteKcal != 0) {
            System.out.printf("  %-30s %s%+d kcal (ajuste por objetivo)%s%n%n",
                    "", YELLOW, obj.ajusteKcal, RESET);
        }

        // Macros
        System.out.println("  " + BOLD + "── DISTRIBUCIÓN DE MACRONUTRIENTES ──────────────" + RESET);
        imprimirMacro("🥩 Proteínas", macros[0], macros[0] * 4, calObj, CYAN);
        imprimirMacro("🍚 Carbohidratos", macros[1], macros[1] * 4, calObj, YELLOW);
        imprimirMacro("🥑 Grasas saludables", macros[2], macros[2] * 9, calObj, GREEN);

        // Plan de comidas
        System.out.println("\n  " + BOLD + "── PLAN DE COMIDAS DIARIO ───────────────────────" + RESET);

        PlanComidas plan = generarPlanComidas(p, obj, calObj);

        imprimirComida("☀️  DESAYUNO", plan.desayuno(), (int)(calObj * 0.25));
        imprimirComida("🌞 ALMUERZO", plan.almuerzo(), (int)(calObj * 0.35));
        imprimirComida("🌙 CENA",     plan.cena(),     (int)(calObj * 0.25));
        imprimirComida("🍎 SNACKS",   plan.snacks(),   (int)(calObj * 0.15));

        // Alimentos clave
        System.out.println("\n  " + BOLD + GREEN + "  ✅ Alimentos ESTRELLA para tu objetivo:" + RESET);
        for (String a : plan.alimentos()) System.out.println("     " + GREEN + "•" + RESET + " " + a);

        System.out.println("\n  " + BOLD + RED + "  ❌ Alimentos a EVITAR:" + RESET);
        for (String a : plan.evitar()) System.out.println("     " + RED + "•" + RESET + " " + a);

        // Consejos
        System.out.println("\n  " + BOLD + PURPLE + "  💡 Consejos personalizados:" + RESET);
        for (String c : plan.consejos()) System.out.println("     " + PURPLE + "→" + RESET + " " + c);

        // Hidratación
        double agua = p.peso() * 0.035;
        System.out.printf("%n  " + CYAN + BOLD + "  💧 Hidratación recomendada: %.1f litros/día%n" + RESET, agua);
        if (act != Actividad.SEDENTARIO) {
            System.out.println("     (+500 ml extra por cada hora de ejercicio intenso)");
        }

        System.out.println("\n  " + GRAY + "  Nota: Este plan es orientativo. Para resultados precisos");
        System.out.println("  consulta a un nutriólogo certificado." + RESET);

        CuerpoAutoApp.pause(sc);
    }

    static void imprimirMacro(String nombre, double gramos, double kcal, double total, String color) {
        int porcentaje = (int)(kcal / total * 100);
        System.out.printf("  %s%-24s%s %.0fg  (%.0f kcal, %d%%)  ",
                color, nombre, RESET, gramos, kcal, porcentaje);
        CombustibleModule.printBarra(porcentaje, 100, color);
    }

    static void imprimirComida(String titulo, String[] items, int kcalAprox) {
        System.out.println("\n  " + BOLD + titulo + RESET + GRAY + "  (~" + kcalAprox + " kcal)" + RESET);
        for (String item : items) System.out.println("     · " + item);
    }

    // ── Generador de plan de comidas según objetivo e IMC ────────
    record PlanComidas(
        String[] desayuno, String[] almuerzo, String[] cena,
        String[] snacks, String[] alimentos, String[] evitar, String[] consejos
    ) {}

    static PlanComidas generarPlanComidas(PerfilFisico p, Objetivo obj, double cal) {
        return switch (obj) {
            case PERDER_PESO -> new PlanComidas(
                new String[]{ "Avena con berries y chía (sin azúcar)",
                              "2 claras de huevo revueltas + 1 huevo entero",
                              "Café negro o té verde (sin azúcar)" },
                new String[]{ "Pechuga de pollo a la plancha 200g",
                              "Arroz integral ½ taza + ensalada grande",
                              "Agua con limón" },
                new String[]{ "Salmón al horno 150g o atún",
                              "Verduras salteadas (brócoli, espinaca, pimiento)",
                              "Caldo de pollo sin sal" },
                new String[]{ "Manzana + 15 almendras",
                              "Yogur griego natural sin azúcar (100g)" },
                new String[]{ "Pollo, pavo, atún, claras de huevo",
                              "Brócoli, espinaca, lechuga, pepino",
                              "Avena, arroz integral, camote",
                              "Aceite de oliva (con moderación)" },
                new String[]{ "Refrescos y jugos embotellados",
                              "Pan blanco, tortillas de harina refinada",
                              "Azúcar, dulces, pasteles",
                              "Frituras y comida rápida",
                              "Alcohol" },
                new String[]{ "Come cada 3-4 horas para mantener el metabolismo activo",
                              "Prioriza las proteínas en cada comida para preservar músculo",
                              "No bajes de " + (int)(cal * 0.85) + " kcal para evitar efecto rebote",
                              "Pesa tu comida las primeras 2 semanas para calibrar porciones",
                              "Duerme 7-8 horas: el sueño regula la grelina (hormona del hambre)" }
            );
            case GANAR_MASA -> new PlanComidas(
                new String[]{ "Avena con plátano, miel y proteína en polvo",
                              "3 huevos revueltos con queso cottage",
                              "Vaso de leche entera o bebida vegetal" },
                new String[]{ "Arroz blanco 1.5 tazas + frijoles ½ taza",
                              "Carne magra 250g (res, pollo, cerdo)",
                              "Aguacate ¼ + tortillas de maíz" },
                new String[]{ "Pasta integral 200g cocida con atún",
                              "Brócoli al vapor + aceite de oliva",
                              "Pan integral 2 rebanadas" },
                new String[]{ "Batido: leche + avena + plátano + cacahuate",
                              "Pan con mantequilla de maní + vaso de leche" },
                new String[]{ "Arroz, pasta, pan integral, avena, camote",
                              "Carne de res magra, pollo, cerdo, huevo",
                              "Leche, queso, yogur griego",
                              "Nueces, cacahuate, aguacate" },
                new String[]{ "Saltarte comidas: con déficit no hay músculo",
                              "Exceso de grasas trans y comida chatarra",
                              "Alcohol (interfiere síntesis proteica)" },
                new String[]{ "Come superávit calórico SOLO si entrenas fuerza",
                              "Distribuye proteínas en todas las comidas (cada 4-5h)",
                              "Post-entrenamiento: proteína + carbohidrato en <60 min",
                              "La creatina monohidratada está respaldada científicamente",
                              "El progreso muscular requiere mínimo 8-12 semanas de constancia" }
            );
            case DEFINIR -> new PlanComidas(
                new String[]{ "Claras de huevo 4 + 1 yema revueltos",
                              "Tostada de pan integral + aguacate ¼",
                              "Té verde sin azúcar" },
                new String[]{ "Pechuga de pollo 200g a la plancha",
                              "Arroz integral ½ taza + ensalada verde grande",
                              "Limón y aceite de oliva como aderezo" },
                new String[]{ "Atún en agua 150g o huevo cocido",
                              "Espinaca, lechuga, pimiento rojo salteado",
                              "1 tortilla de maíz" },
                new String[]{ "Yogur griego + frutos rojos",
                              "Puñado de nueces (30g)" },
                new String[]{ "Pollo, pavo, atún, claras de huevo",
                              "Verduras de hoja verde abundantes",
                              "Carbohidratos complejos moderados",
                              "Grasas saludables: nueces, aguacate, aceite de oliva" },
                new String[]{ "Azúcar y productos ultraprocesados",
                              "Carbohidratos simples en exceso",
                              "Comidas muy tarde (después de 9pm)",
                              "Exceso de sal (retiene líquidos)" },
                new String[]{ "El objetivo es perder grasa conservando músculo",
                              "Cardio en ayunas (30 min) puede acelerar la definición",
                              "Cicla carbohidratos: más en días de entreno, menos en descanso",
                              "El déficit moderado de " + Math.abs(obj.ajusteKcal) + " kcal es más sostenible que uno extremo",
                              "Toma medidas corporales (no solo peso en báscula)" }
            );
            default -> new PlanComidas( // MANTENER
                new String[]{ "2 huevos revueltos + aguacate en tostada integral",
                              "Fruta de temporada (naranja, manzana, pera)",
                              "Café o té sin azúcar" },
                new String[]{ "Proteína variada 180g (pollo, pescado, leguminosas)",
                              "Arroz integral o pasta integral + verduras",
                              "Sopa de verduras o caldo" },
                new String[]{ "Cena ligera: sopa + proteína magra 150g",
                              "Ensalada verde con aceite de oliva",
                              "Infusión digestiva" },
                new String[]{ "Fruta + puñado de semillas",
                              "Yogur natural o queso fresco" },
                new String[]{ "Variedad: leguminosas, cereales integrales, verduras",
                              "Pescado 2-3 veces por semana",
                              "Huevo como proteína económica y completa",
                              "Frutas de temporada" },
                new String[]{ "Ultraprocesados y comida rápida frecuente",
                              "Refrescos azucarados diarios",
                              "Exceso de sodio (embutidos, enlatados)" },
                new String[]{ "La dieta mediterránea es el modelo más estudiado para mantener salud",
                              "No saltes el desayuno: activa el metabolismo",
                              "Come frutas y verduras de distintos colores cada día",
                              "Las leguminosas (frijoles, lentejas, garbanzos) son el alimento más completo y económico",
                              "Cocina en casa: tienes control total de ingredientes" }
            );
        };
    }
}
