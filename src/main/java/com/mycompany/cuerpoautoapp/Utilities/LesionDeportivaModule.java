package com.mycompany.cuerpoautoapp.Utilities;

import com.mycompany.cuerpoautoapp.CuerpoAutoApp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 *
 * @author Hector
 */
public class LesionDeportivaModule {
    
    static final String RESET  = "\033[0m";
    static final String BOLD   = "\033[1m";
    static final String CYAN   = "\033[36m";
    static final String YELLOW = "\033[33m";
    static final String GREEN  = "\033[32m";
    static final String RED    = "\033[31m";
    static final String PURPLE = "\033[35m";
    static final String GRAY   = "\033[90m";
    
    // ── MODELO DE DATOS ───────────────────────────────────────────
    record Lesion(
        String id,
        String nombre,
        String emoji,
        String zonaBody,
        String[] deportesRiesgo,
        String descripcion,
        String[] sintomas,
        String gravedad,          // LEVE | MODERADA | GRAVE | URGENCIA
        String[] primerosAuxilios,
        String[] remediosCaseros,
        String[] ejerciciosPrevenir,
        String[] loQueNOHacer,
        String especialista,
        String tipoConsulta,      // URGENCIAS | PRONTO | ESTA_SEMANA | RUTINA
        String tiempoRecupEstimado
    ) {}

    // ── CATÁLOGO DE LESIONES ──────────────────────────────────────
    static final List<Lesion> LESIONES = List.of(

        new Lesion("esguince_tobillo", "Esguince de tobillo", "🦶",
            "Tobillo / Pie",
            new String[]{"Fútbol","Basketball","Running","Voleibol","Tenis"},
            "Estiramiento o desgarro de los ligamentos del tobillo por torsión brusca.",
            new String[]{"Dolor agudo al mover el tobillo","Inflamación rápida","Moretón (equimosis)","Dificultad para apoyar el pie"},
            "LEVE-MODERADA",
            new String[]{"Detén la actividad de inmediato","Aplica hielo envuelto en tela 20 min","Eleva el pie sobre almohadas","Venda compresiva suave (no apretar)"},
            new String[]{"Método RICE: Reposo, Hielo, Compresión, Elevación las primeras 48-72h","Baños de contraste: agua fría 1 min → agua tibia 3 min, alterna 4 veces","Cúrcuma + pimienta negra en leche tibia (antiinflamatorio natural)","Árnica gel tópica cada 4-6 horas en la zona","Jengibre en infusión para reducir inflamación sistémica","Masaje suave circular lejos del punto de dolor después de 48h"},
            new String[]{"Fortalecer tibiales con banda elástica 3×15","Ejercicios de propiocepción: pararse en una pierna 30 seg","Saltos de cuerda con aterrizaje controlado","Estiramiento de gemelos contra la pared diario"},
            new String[]{"NO camines sin soporte las primeras 24h","NO apliques calor en las primeras 48h (aumenta la inflamación)","NO masajees directamente el punto de dolor agudo","NO regreses al deporte sin rehabilitación completa"},
            "Ortopedista / Traumatólogo", "ESTA_SEMANA",
            "Leve: 1-2 semanas | Moderado: 4-6 semanas | Grave (ruptura): 3-6 meses"
        ),

        new Lesion("lumbalgia", "Dolor lumbar (lumbalgia)", "🔙",
            "Zona lumbar / Espalda baja",
            new String[]{"Gimnasio","Crossfit","Levantamiento de pesas","Ciclismo","Golf"},
            "Dolor en la parte baja de la espalda por sobrecarga, mala técnica o espasmo muscular.",
            new String[]{"Dolor al inclinarse o girar el tronco","Rigidez matutina","Dolor que puede irradiar a glúteos o pierna","Dificultad para ponerse de pie"},
            "MODERADA",
            new String[]{"Descansa en posición fetal o boca arriba con rodillas dobladas","Aplica calor suave (no en fase aguda con inflamación)","Ibuprofeno o naproxeno si no hay contraindicación","Evita posiciones que aumenten el dolor"},
            new String[]{"Calor húmedo: paño tibio o almohadilla 15-20 min, 3 veces al día","Baño de tina con agua tibia + sales de Epsom (magnesio)","Árnica o gel antiinflamatorio tópico en zona lumbar","Infusión de sauce blanco (salicina natural, efecto similar aspirina)","Estiramientos gentiles: rodilla al pecho, giro de cadera tumbado","Postura cobra (yoga) con cuidado para abrir la zona lumbar"},
            new String[]{"Plancha abdominal frontal y lateral 3×30 seg","Puente de glúteos 3×15 (activa el soporte lumbar)","Superman: extensión de espalda en el suelo 3×10","Sentadilla goblet con peso moderado para aprender técnica","Estiramiento de psoas e isquiotibiales diario"},
            new String[]{"NO hagas peso muerto ni sentadilla con dolor activo","NO te quedes en cama más de 1-2 días (el movimiento suave ayuda)","NO ignores dolor que baja por la pierna (posible nervio ciático)","NO uses faja permanentemente: debilita la musculatura core"},
            "Médico General → Traumatólogo / Fisiatra", "ESTA_SEMANA",
            "Agudo: 1-4 semanas | Crónico: proceso largo con fisioterapia"
        ),

        new Lesion("rodilla_corredor", "Rodilla del corredor (Síndrome IT)", "🦵",
            "Rodilla / Banda iliotibial",
            new String[]{"Running","Ciclismo","Senderismo","Escaleras"},
            "Inflamación de la banda iliotibial (IT) que roza el cóndilo femoral externo al correr.",
            new String[]{"Dolor ardiente en la parte lateral de la rodilla","Aparece típicamente a los 20-30 min de correr","Mejora en reposo y reaparece al reiniciar","Escaleras especialmente dolorosas"},
            "MODERADA",
            new String[]{"Detén el entrenamiento inmediatamente","Hielo 20 min en zona lateral de rodilla","Anti-inflamatorio tópico o sistémico","Reduce o elimina el volumen de carrera"},
            new String[]{"Foam roller en la banda iliotibial: 2 min por lado con presión moderada","Hielo en bolsa después de cada sesión si continúas entrenando","Árnica gel en la banda iliotibial 3 veces al día","Cúrcuma + jengibre en batido o infusión diaria","Masaje con aceite de lavanda en la zona lateral de muslo","Baños de contraste en la zona de la rodilla"},
            new String[]{"Abductores con banda: 3×15 para estabilizar la cadera","Sentadilla en una pierna (pistol progresivo) 3×8","Extensión de cadera en cuadrupedia 3×12","Estiramiento cruzado de pierna parado para la IT","Fortalecimiento de glúteo medio: clamshell con banda 3×15"},
            new String[]{"NO ignores el dolor y sigas corriendo con él","NO aumentes volumen de carrera sin resolver la causa","NO corras siempre en la misma dirección en pistas (varía el sentido)","NO uses zapatillas desgastadas"},
            "Médico Deportivo / Traumatólogo", "ESTA_SEMANA",
            "4-8 semanas con fisioterapia y reducción de carga"
        ),

        new Lesion("tendinitis_hombro", "Tendinitis de hombro (manguito rotador)", "💪",
            "Hombro / Manguito rotador",
            new String[]{"Natación","Béisbol","Tenis","Gimnasio","Voleibol"},
            "Inflamación de los tendones del manguito rotador por movimientos repetitivos sobre la cabeza.",
            new String[]{"Dolor al levantar el brazo","Dolor nocturno que interrumpe el sueño","Debilidad para levantar objetos","Chasquido o crujido en el hombro"},
            "MODERADA-GRAVE",
            new String[]{"Reposo relativo: evita levantar el brazo sobre 90°","Hielo 20 min, 3-4 veces al día las primeras 48h","Anti-inflamatorio (ibuprofeno 400mg con alimentos)","Cabestrillo si el dolor es muy intenso"},
            new String[]{"Hielo post-actividad 15-20 min envuelto en tela","Aceite de árnica calentado y masaje circular en el hombro","Cúrcuma con pimienta negra y aceite de coco (máxima absorción)","Compresas de arcilla verde mezclada con agua fría","Infusión de romero: baños con la zona del hombro","Estiramientos suaves del pectoral y trapecios"},
            new String[]{"Rotaciones externas con banda elástica 3×15","Elevación lateral con mancuerna ligera 3×12 (no más de 90°)","Remo al mentón con banda 3×12 para equilibrio muscular","Retracción escapular: pellizca los omóplatos 3×15","Face pull con banda elástica 3×15 (ejercicio preventivo clave)"},
            new String[]{"NO presiones de banca ni press militar con dolor activo","NO ignores el dolor nocturno (es señal de mayor gravedad)","NO hagas movimientos explosivos de lanzamiento sin rehabilitar","NO bajes el volumen de trabajo en la espalda vs pecho"},
            "Ortopedista / Traumatólogo → posible RMN", "PRONTO",
            "Leve: 4-6 semanas | Moderado: 3-4 meses | Ruptura: hasta 12 meses"
        ),

        new Lesion("calambre_muscular", "Calambres musculares", "⚡",
            "Variable (gemelos, muslos, abdomen)",
            new String[]{"Running","Natación","Ciclismo","Fútbol","Cualquier deporte de resistencia"},
            "Contracción muscular involuntaria y dolorosa, generalmente por deshidratación, fatiga o déficit de electrolitos.",
            new String[]{"Contracción súbita y dolorosa del músculo","Músculo visiblemente duro al tacto","Dura segundos a varios minutos","Puede dejar sensación de agujetas"},
            "LEVE",
            new String[]{"Detén la actividad y estira suavemente el músculo","Masajea la zona con presión firme","Flexiona el tobillo si es el gemelo","Hidrata inmediatamente con agua + electrolitos"},
            new String[]{"Agua de coco: fuente natural de potasio y sodio","Plátano inmediatamente (potasio rápido)","Suero oral o bebida isotónica con sal y azúcar","Agua con sal de mar y jugo de limón (electrolitos rápidos)","Vinagre de manzana diluido: anecdóticamente eficaz en calambres nocturnos","Magnesio en polvo o tabletas (preventivo a largo plazo)","Masaje con aceite de magnesio tópico en la zona"},
            new String[]{"Hidrátate con 500ml de agua 2h antes del ejercicio","Consume plátano o naranja antes de entrenamientos largos","Estiramiento de gemelos y cuádriceps antes y después","Reduce el volumen de entrenamiento si aparecen frecuentemente","Suplementa magnesio si los calambres son nocturnos recurrentes"},
            new String[]{"NO fuerces el músculo contraído","NO ignores calambres frecuentes: puede ser señal de déficit mineral","NO entrenes con deshidratación aunque sea leve","NO olvides el magnesio: el 70% de deportistas tiene déficit"},
            "Médico General (si son recurrentes o muy intensos)", "RUTINA",
            "Inmediato con el estiramiento. Recurrentes: 2-4 semanas con corrección de hábitos"
        ),

        new Lesion("tendinitis_rodilla", "Tendinitis rotuliana (rodilla del saltador)", "🦿",
            "Rodilla / Tendón rotuliano",
            new String[]{"Basketball","Voleibol","Atletismo (saltos)","Fútbol","CrossFit"},
            "Inflamación del tendón rotuliano por saltos y aterrizajes repetitivos de alto impacto.",
            new String[]{"Dolor debajo de la rótula (hueso de la rodilla)","Peor al bajar escaleras o en cuclillas","Rigidez al inicio de la actividad que mejora con el calor","Sensibilidad al presionar justo debajo de la rótula"},
            "MODERADA",
            new String[]{"Reduce o detén los saltos y sprints","Hielo 20 min después de la actividad","Compresión con rodillera infrarrotuliana","Anti-inflamatorio tópico o sistémico"},
            new String[]{"Foam roller en cuádriceps: presión profunda 2-3 min","Hielo en el tendón 3-4 veces al día (no directamente, con tela)","Árnica gel en el tendón rotuliano","Aceite de romero tibio + masaje circular en el tendón","Cúrcuma con jengibre y pimienta en batido antiinflamatorio","Compresas de agua fría con sal de Epsom disuelto"},
            new String[]{"Sentadilla excéntrica (bajando lento 3-4 seg) 3×10","Prensa de piernas con carga moderada 3×15","Extensión de cuádriceps isométrica en pared 3×45 seg","Estiramiento de cuádriceps 3×30 seg después de cada sesión","Fortalecimiento de glúteos para reducir carga en rodilla"},
            new String[]{"NO hagas saltos con dolor activo","NO ignores el dolor pensando que se va solo (se cronifica)","NO uses rodillera como única solución sin fisioterapia","NO bajes al 100% de intensidad sin rehabilitar el tendón"},
            "Médico Deportivo / Traumatólogo", "ESTA_SEMANA",
            "6-12 semanas de fisioterapia con carga excéntrica progresiva"
        ),

        new Lesion("contusion", "Contusión / Golpe directo", "🟣",
            "Variable (muslo, costillas, espinilla)",
            new String[]{"Fútbol","Artes Marciales","Rugby","Hockey","Basketball"},
            "Daño en tejidos blandos por impacto directo sin fractura aparente.",
            new String[]{"Dolor inmediato en la zona del golpe","Moretón que aparece en minutos u horas","Inflamación localizada","Sensibilidad al tacto"},
            "LEVE-MODERADA",
            new String[]{"Compresa fría inmediatamente (primeros 10-15 min son clave)","Eleva la zona si es posible","Vendaje compresivo suave","Reposo relativo 24-48h"},
            new String[]{"Hielo picado en bolsa con tela: 20 min cada 2 horas las primeras 24h","Árnica gel o crema aplicada 4-5 veces al día (no en piel abierta)","Extracto de bromelina (piña): enzima antiinflamatoria natural","Hoja de col verde fría aplicada directamente sobre el moretón (remedio tradicional eficaz)","Después de 48h: calor suave para activar la reabsorción del hematoma","Masaje circulatorio suave hacia el corazón después de 72h"},
            new String[]{"Usar protecciones (espinilleras, tobilleras) según el deporte","Técnica correcta de caída y contacto","Estiramientos para mantener musculatura flexible","Entrenamiento de propiocepción para reflejos de protección"},
            new String[]{"NO apliques calor en las primeras 48h","NO masajees un hematoma grande y profundo (puede moverlo)","NO regreses al contacto sin confirmar que no hay fractura","NO ignores dolor intenso al respirar si el golpe fue en costillas"},
            "Urgencias (si el dolor es muy intenso o hay deformidad) / Médico General", "PRONTO",
            "Leve: 3-7 días | Moderada: 2-3 semanas | Hematoma profundo: 4-6 semanas"
        ),

        new Lesion("espalda_alta", "Contractura cervical / Trapecio", "🦒",
            "Cuello / Trapecios / Cervicales",
            new String[]{"Ciclismo","Natación (crol)","Gimnasio (press)","Artes Marciales","Pesas"},
            "Espasmo o tensión excesiva en los músculos del cuello y trapecios por mala postura o sobrecarga.",
            new String[]{"Rigidez al girar el cuello","Dolor que sube a la cabeza (cefalea tensional)","Sensación de nudo en el trapecio","Dolor que aumenta con el estrés o el frío"},
            "LEVE-MODERADA",
            new String[]{"Calor húmedo en la zona: 15-20 min","Evita corrientes de aire frío directas","Mantén el cuello en posición neutra al descansar","Reduce el volumen de entrenamiento de cuello y hombros"},
            new String[]{"Almohadilla eléctrica o paño tibio húmedo 3 veces al día","Aceite de lavanda + menta diluido en masaje suave","Baño con agua caliente dirigida al cuello y trapecios","Pelota de tenis: apóyala entre tú y la pared y rueda sobre el trapecio","Infusión de valeriana o pasiflora (relaja el músculo)","Masaje con pulgar en el músculo esternocleidomastoideo con presión suave"},
            new String[]{"Estiramiento cervical: oreja al hombro 3×30 seg","Retracción de mentón (chin tuck) 3×10","Elevación de hombros con banda hacia atrás 3×15","Face pull para equilibrar el trabajo anterior/posterior","Fortalecimiento de flexores profundos del cuello"},
            new String[]{"NO craquees el cuello por tu cuenta con fuerza","NO duermas boca abajo (posición cervical forzada)","NO ignores si el dolor baja por el brazo (puede ser nervio)","NO pedalees o nades sin corregir la postura primero"},
            "Médico General → Traumatólogo / Fisioterapeuta", "RUTINA",
            "Aguda: 3-7 días | Recurrente: 3-6 semanas con fisioterapia postural"
        ),

        new Lesion("fractura_estres", "Fractura por estrés", "🦴",
            "Metatarso / Tibia / Peroné",
            new String[]{"Running","Atletismo","Gimnasia","Marcha atlética"},
            "Micro-fractura ósea por sobrecarga repetitiva, común en corredores que aumentan el volumen abruptamente.",
            new String[]{"Dolor que aumenta gradualmente con el ejercicio y mejora en reposo","Zona específica muy dolorosa al presionar el hueso","Inflamación local sin causa traumática clara","Dolor que empeora semana a semana"},
            "GRAVE",
            new String[]{"Detén TODA actividad de impacto inmediatamente","Descarga el peso si es en el pie (muletas si es necesario)","Visita al médico antes de 48-72h para radiografía o RMN","No intentes continuar entrenando"},
            new String[]{"Reposo absoluto de impacto: natación o ciclismo como alternativa","Calcio + Vitamina D3: aceleran la regeneración ósea","Leche, sardinas, brócoli, queso: fuentes naturales de calcio","Exposición solar 20 min diarios (vitamina D natural)","Cúrcuma para inflamación sistémica","Infusión de cola de caballo (sílice para la regeneración ósea)","Gelatina sin sabor con jugo de naranja (colágeno para el hueso)"},
            new String[]{"Incrementa el volumen de carrera máximo 10% por semana (regla del 10%)","Alterna días de impacto con días de bajo impacto","Mantén niveles óptimos de calcio y vitamina D","Usa zapatillas con amortiguación adecuada y cámbialas cada 600-800 km","Fortalece glúteos y cadera para distribuir mejor el impacto"},
            new String[]{"NO sigas entrenando pensando que 'se irá solo': puede fracturarse completamente","NO te automediques solo con antiinflamatorios y regreses al deporte","NO ignores el dolor localizado progresivo en un hueso","NO aumentes el volumen de entrenamiento más del 10% semanal"},
            "Traumatólogo / Ortopedista (URGENTE, requiere imagen)", "PRONTO",
            "6-8 semanas de descarga + 4-6 semanas de retorno gradual"
        ),

        new Lesion("golpe_calor", "Golpe de calor / Agotamiento térmico", "🌡️",
            "Sistema general (termorregulación)",
            new String[]{"Running","Ciclismo","Fútbol","Cualquier deporte al aire libre en calor"},
            "Fallo del sistema de termorregulación por ejercicio intenso en condiciones de calor y humedad alta.",
            new String[]{"Temperatura corporal >39°C","Confusión o desorientación","Piel caliente y seca (sin sudor) o muy húmeda","Náuseas, vómito, dolor de cabeza intenso","Frecuencia cardíaca muy elevada"},
            "URGENCIA",
            new String[]{"LLAMA AL 911 O VE A URGENCIAS INMEDIATAMENTE","Mueve a la persona a la sombra o lugar fresco","Aplica agua fría o hielo en cuello, axilas e ingles","Ventila con abanico o cualquier medio disponible","Hidrata si está consciente y puede tragar"},
            new String[]{"ESTA ES UNA EMERGENCIA: los remedios caseros son solo mientras llega la ayuda","Inmersión en agua fría (si está disponible) mientras espera la ambulancia","Bolsas de hielo en axilas, ingles y cuello","Ropa húmeda y ventilación constante","Suero oral si está consciente y puede tragar sin riesgo de asfixia"},
            new String[]{"Aclimatación progresiva al calor: 10-14 días previos","Entrena en las horas más frescas (antes de 10am o después de 6pm)","Hidratación: 500ml antes, 200ml cada 20 min durante el ejercicio","Monitorea el color de tu orina (debe ser amarillo pálido)","Ropa técnica y ligera de colores claros"},
            new String[]{"NO esperes a ver si mejora solo: el golpe de calor es mortal","NO le des agua en exceso a alguien inconsciente","NO ignores la confusión o desorientación","NO regreses al entrenamiento sin autorización médica"},
            "URGENCIAS / EMERGENCIAS (911)", "URGENCIAS",
            "Hospitalización 24-72h + recuperación 1-4 semanas según gravedad"
        )
    );

    // ── ZONAS DEL CUERPO PARA NAVEGACIÓN ─────────────────────────
    static final Map<String, List<String>> ZONAS = new LinkedHashMap<>();
    static {
        ZONAS.put("🦶 Pie / Tobillo / Rodilla",  List.of("esguince_tobillo","rodilla_corredor","tendinitis_rodilla","fractura_estres"));
        ZONAS.put("🔙 Espalda / Cuello",          List.of("lumbalgia","espalda_alta"));
        ZONAS.put("💪 Hombro / Brazo",            List.of("tendinitis_hombro"));
        ZONAS.put("⚡ Muscular / General",         List.of("calambre_muscular","contusion","golpe_calor"));
    }

    // ── VISTA PRINCIPAL ───────────────────────────────────────────
    public static void mostrar(Scanner sc) {
        boolean activo = true;

        while (activo) {
            CuerpoAutoApp.clearScreen();
            System.out.println(RED + BOLD + """
              ┌─────────────────────────────────────────────────────────┐
              │      🏥  LESIONES DEPORTIVAS · AYUDA Y PREVENCIÓN       │
              │   Selecciona la zona afectada para encontrar tu lesión  │
              └─────────────────────────────────────────────────────────┘
            """ + RESET);

            System.out.println(GRAY + "  ⚠️  Este módulo es informativo. Ante síntomas graves");
            System.out.println("  acude a urgencias o consulta a un médico.\n" + RESET);

            // Menú de zonas
            List<String> zonaKeys = new ArrayList<>(ZONAS.keySet());
            for (int i = 0; i < zonaKeys.size(); i++) {
                System.out.println("  " + YELLOW + "[" + (i + 1) + "]" + RESET + " " + zonaKeys.get(i));
            }
            System.out.println(CYAN  + "  [B]" + RESET + " Buscar lesión por nombre");
            System.out.println(RED   + "  [0]" + RESET + " Volver al menú principal");
            System.out.print("\n  Elige zona o busca: ");
            String entrada = sc.nextLine().trim().toUpperCase();

            if (entrada.equals("0")) {
                activo = false;
            } else if (entrada.equals("B")) {
                buscarPorNombre(sc);
            } else {
                try {
                    int idx = Integer.parseInt(entrada) - 1;
                    if (idx >= 0 && idx < zonaKeys.size()) {
                        mostrarLesionesDeZona(sc, zonaKeys.get(idx));
                    } else {
                        System.out.println(RED + "  Opción inválida.\n" + RESET);
                    }
                } catch (NumberFormatException e) {
                    System.out.println(RED + "  Opción inválida.\n" + RESET);
                }
            }
        }

        CuerpoAutoApp.clearScreen();
        CuerpoAutoApp.printBanner();
    }

    static void mostrarLesionesDeZona(Scanner sc, String zona) {
        List<String> ids = ZONAS.get(zona);
        List<Lesion> lesiones = LESIONES.stream()
                .filter(l -> ids.contains(l.id()))
                .toList();

        CuerpoAutoApp.clearScreen();
        System.out.println("\n  " + BOLD + zona + RESET);
        System.out.println("  " + BOLD + "Lesiones en esta zona:" + RESET + "\n");

        for (int i = 0; i < lesiones.size(); i++) {
            Lesion l = lesiones.get(i);
            String colorG = colorGravedad(l.gravedad());
            System.out.printf("  %s[%d]%s %s %-38s %s%s%s%n",
                    YELLOW, i + 1, RESET,
                    l.emoji(), l.nombre(),
                    colorG, l.gravedad(), RESET);
        }

        System.out.println(RED + "\n  [0] Volver" + RESET);
        System.out.print("  Elige la lesión: ");
        String entrada = sc.nextLine().trim();

        if (!entrada.equals("0")) {
            try {
                int idx = Integer.parseInt(entrada) - 1;
                if (idx >= 0 && idx < lesiones.size()) {
                    imprimirFichaLesion(sc, lesiones.get(idx));
                }
            } catch (NumberFormatException ignored) {}
        }
    }

    static void buscarPorNombre(Scanner sc) {
        System.out.print("  Escribe el nombre o zona (ej: tobillo, espalda, rodilla): ");
        String query = sc.nextLine().trim().toLowerCase();

        List<Lesion> resultados = LESIONES.stream()
                .filter(l -> l.nombre().toLowerCase().contains(query)
                        || l.zonaBody().toLowerCase().contains(query)
                        || l.descripcion().toLowerCase().contains(query)
                        || Arrays.stream(l.sintomas()).anyMatch(s -> s.toLowerCase().contains(query)))
                .toList();

        if (resultados.isEmpty()) {
            System.out.println(RED + "\n  No se encontraron lesiones para: \"" + query + "\"" + RESET);
            System.out.print("  Presiona ENTER para continuar...");
            sc.nextLine();
            return;
        }

        System.out.println("\n  Resultados para \"" + query + "\":\n");
        for (int i = 0; i < resultados.size(); i++) {
            Lesion l = resultados.get(i);
            System.out.printf("  %s[%d]%s %s %s%n", YELLOW, i + 1, RESET, l.emoji(), l.nombre());
        }

        System.out.println(RED + "\n  [0] Volver" + RESET);
        System.out.print("  Elige: ");
        String entrada = sc.nextLine().trim();

        if (!entrada.equals("0")) {
            try {
                int idx = Integer.parseInt(entrada) - 1;
                if (idx >= 0 && idx < resultados.size()) {
                    imprimirFichaLesion(sc, resultados.get(idx));
                }
            } catch (NumberFormatException ignored) {}
        }
    }

    // ── FICHA COMPLETA DE LESIÓN ──────────────────────────────────
    static void imprimirFichaLesion(Scanner sc, Lesion l) {
        CuerpoAutoApp.clearScreen();
        String colorG = colorGravedad(l.gravedad());

        // Encabezado
        System.out.println(colorG + BOLD + """
          ╔══════════════════════════════════════════════════════════╗""");
        System.out.printf("  ║  %s  %-50s║%n", l.emoji(), l.nombre());
        System.out.printf("  ║  Zona: %-51s║%n", l.zonaBody());
        System.out.printf("  ║  Gravedad: %-48s║%n", l.gravedad());
        System.out.println("  ╚══════════════════════════════════════════════════════════╝" + RESET);

        // Descripción
        System.out.println("\n  " + GRAY + l.descripcion() + RESET);

        // Deportes de riesgo
        System.out.println("\n  " + BOLD + "🏅 Deportes de mayor riesgo:" + RESET);
        System.out.println("  " + String.join("  ·  ", l.deportesRiesgo()));

        // Síntomas
        System.out.println("\n  " + BOLD + "🔍 Síntomas característicos:" + RESET);
        for (String s : l.sintomas()) System.out.println("  " + YELLOW + "•" + RESET + " " + s);

        // Primeros auxilios
        System.out.println("\n  " + BOLD + RED + "🚨 Primeros auxilios inmediatos:" + RESET);
        for (String s : l.primerosAuxilios()) System.out.println("  " + RED + "→" + RESET + " " + s);

        // Remedios caseros
        System.out.println("\n  " + BOLD + GREEN + "🌿 Remedios caseros y naturales:" + RESET);
        for (String s : l.remediosCaseros()) System.out.println("  " + GREEN + "✓" + RESET + " " + s);

        // Lo que NO debes hacer
        System.out.println("\n  " + BOLD + RED + "🚫 Lo que NO debes hacer:" + RESET);
        for (String s : l.loQueNOHacer()) System.out.println("  " + RED + "✗" + RESET + " " + s);

        // Ejercicios preventivos
        System.out.println("\n  " + BOLD + CYAN + "💪 Ejercicios de prevención:" + RESET);
        for (String s : l.ejerciciosPrevenir()) System.out.println("  " + CYAN + "▸" + RESET + " " + s);

        // ── ESPECIALISTA Y CONSULTA ──
        System.out.println("\n  " + "═".repeat(56));
        imprimirEspecialista(l);
        System.out.println("  " + "═".repeat(56));

        // Tiempo de recuperación
        System.out.println("\n  " + PURPLE + BOLD + "⏱️  Tiempo de recuperación estimado:" + RESET);
        System.out.println("  " + PURPLE + l.tiempoRecupEstimado() + RESET);

        CuerpoAutoApp.pause(sc);
    }

    static void imprimirEspecialista(Lesion l) {
        String tipoColor = switch (l.tipoConsulta()) {
            case "URGENCIAS"   -> RED;
            case "PRONTO"      -> YELLOW;
            case "ESTA_SEMANA" -> CYAN;
            default            -> GREEN;
        };

        String tipoLabel = switch (l.tipoConsulta()) {
            case "URGENCIAS"   -> "🚨 VE A URGENCIAS AHORA";
            case "PRONTO"      -> "⚡ Consulta en 24-48 horas";
            case "ESTA_SEMANA" -> "📅 Esta semana (no urgente)";
            default            -> "🗓️  Consulta de rutina";
        };

        System.out.println("\n  " + BOLD + "👨‍⚕️  ¿A qué doctor debes ir?" + RESET);
        System.out.println("  " + tipoColor + BOLD + tipoLabel + RESET);
        System.out.println("  " + BOLD + "Especialista: " + RESET + l.especialista());
        System.out.println();
        imprimirGuiaEspecialista(l.especialista());
    }

    static void imprimirGuiaEspecialista(String especialista) {
        System.out.println("  " + GRAY + "Guía para el sistema de salud mexicano:" + RESET);

        if (especialista.contains("URGENCIAS") || especialista.contains("911")) {
            System.out.println("  " + RED + "• Llama al 911 o ve a la sala de urgencias más cercana" + RESET);
            System.out.println("  " + RED + "• IMSS: Urgencias de cualquier UMF o HGZ" + RESET);
            System.out.println("  " + RED + "• Privado: Hospital Ángeles, Médica Sur, Star Médica" + RESET);
            return;
        }

        if (especialista.contains("Médico General") || especialista.contains("Médico Deportivo")) {
            System.out.println("  • IMSS: Solicita cita en tu UMF (Médico Familiar)");
            System.out.println("  • ISSSTE: Clínica familiar asignada");
            System.out.println("  • Privado: Médico de cabecera o clínica deportiva");
        }

        if (especialista.contains("Traumatólogo") || especialista.contains("Ortopedista")) {
            System.out.println("  • IMSS: Pide referencia a Traumatología desde tu UMF");
            System.out.println("  • ISSSTE: Tu médico familiar te canaliza");
            System.out.println("  • Privado: Busca Traumatólogo-Ortopedista, consulta ~$800-1500 MXN");
            System.out.println("  • Tip: Lleva imágenes (Rx, RMN) si ya las tienes");
        }

        if (especialista.contains("Fisiatra") || especialista.contains("Fisioterapeuta")) {
            System.out.println("  • IMSS/ISSSTE: Área de Medicina Física y Rehabilitación");
            System.out.println("  • Privado: Clínica de Rehabilitación Física o Fisioterapia");
            System.out.println("  • Tip: El fisiatra prescribe y el fisioterapeuta ejecuta la rehabilitación");
        }

        if (especialista.contains("Médico Deportivo")) {
            System.out.println("  • CONADE: Centros de medicina del deporte en algunas ciudades");
            System.out.println("  • Privado: Busca especialista en Medicina del Deporte certificado");
        }
    }

    // ── UTILIDADES ────────────────────────────────────────────────
    static String colorGravedad(String gravedad) {
        return switch (gravedad) {
            case "LEVE"            -> GREEN;
            case "LEVE-MODERADA"   -> CYAN;
            case "MODERADA"        -> YELLOW;
            case "MODERADA-GRAVE"  -> YELLOW;
            case "GRAVE"           -> RED;
            case "URGENCIA"        -> RED + BOLD;
            default                -> RESET;
        };
    }
}
