/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cuerpoautoapp.Utilities;

import com.mycompany.cuerpoautoapp.CuerpoAutoApp;
import static com.mycompany.cuerpoautoapp.Utilities.RecomendadorDeporteModule.BLUE;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author Hector
 */
public class ExploradorDeportesModule {
    
    static final String RESET  = "\033[0m";
    static final String BOLD   = "\033[1m";
    static final String CYAN   = "\033[36m";
    static final String YELLOW = "\033[33m";
    static final String RED    = "\033[31m";
    static final String GRAY   = "\033[90m";
    static final String GREEN  = "\033[32m";
    static final String PURPLE = "\033[35m";
    
    // ── MODELO ────────────────────────────────────────────────────
    record Deporte(
        String nombre,
        String emoji,
        String categoria,
        String descripcion,
        String nivel,           // PRINCIPIANTE | INTERMEDIO | AVANZADO | TODOS
        String modalidad,       // INDIVIDUAL | EQUIPO | AMBAS
        String entorno,         // INTERIOR | EXTERIOR | AMBOS
        boolean contacto,
        boolean competitivo,
        int costoAprox,         // 1=bajo, 2=medio, 3=alto
        String[] beneficios,
        String[] lugaresGenericos,
        String[] lugaresEspecificosMX,
        String[] equipamiento,
        String consejoInicio
    ) {}

    // ── CATEGORÍAS ────────────────────────────────────────────────
    enum Categoria {
        ACUATICOS    ("💧 Acuáticos",           "Natación, waterpolo, surf, kayak..."),
        RAQUETA      ("🎾 Raqueta y pala",       "Tenis, pádel, badminton, ping-pong..."),
        CONTACTO     ("🥊 Combate y contacto",   "Box, artes marciales, lucha..."),
        COLECTIVOS   ("⚽ Deportes de equipo",   "Fútbol, basketball, voleibol..."),
        ATLETISMO    ("🏃 Atletismo y carrera",  "Running, maratón, trail, triatlón..."),
        CICLISMO     ("🚴 Ciclismo y ruedas",    "Bici de ruta, MTB, patines..."),
        MENTE_CUERPO ("🧘 Mente y cuerpo",       "Yoga, pilates, tai chi, meditación..."),
        FUERZA       ("🏋️ Fuerza y musculación", "Gym, crossfit, calistenia..."),
        AVENTURA     ("🏔️ Aventura y naturaleza","Escalada, senderismo, rappel..."),
        URBANOS      ("🛹 Urbanos y alternativos","Skateboard, parkour, baile urbano...");

        final String etiqueta;
        final String descripcion;
        Categoria(String e, String d) { this.etiqueta = e; this.descripcion = d; }
    }

    // ── CATÁLOGO DE DEPORTES ──────────────────────────────────────
    static final List<Deporte> CATALOGO = List.of(

        // ── ACUÁTICOS ──
        new Deporte("Natación", "🏊", "ACUATICOS",
            "Deporte completo que trabaja todo el cuerpo sin impacto articular.",
            "TODOS", "INDIVIDUAL", "INTERIOR", false, true, 2,
            new String[]{"Cardio completo","Bajo impacto articular","Fuerza muscular global","Mejora respiración","Reduce estrés"},
            new String[]{"Albercas públicas municipales","Centros deportivos con piscina","YMCA / clubes deportivos","Universidades públicas (muchas tienen alberca)"},
            new String[]{"IMSS / ISSSTE: algunos tienen alberca para derechohabientes","UNAM / IPN: albercas olímpicas abiertas a la comunidad","CDOM (Ciudad de México): Foro Sol, Magdalena Mixhuca","Centros Acuáticos estatales en cada capital","Club Reforma, Club Chapultepec (D.F.) - privados"},
            new String[]{"Traje de baño","Goggles","Gorra de natación","Tapones opcionales"},
            "Toma 3-4 clases de técnica antes de entrenar solo. El estilo crol es el más eficiente para principiantes."
        ),

        new Deporte("Waterpolo", "🤽", "ACUATICOS",
            "Deporte de equipo en el agua que combina natación, resistencia y estrategia.",
            "INTERMEDIO", "EQUIPO", "INTERIOR", true, true, 2,
            new String[]{"Resistencia cardiovascular extrema","Fuerza de hombros y piernas","Trabaja en equipo","Coordianción acuática"},
            new String[]{"Albercas con equipos federados","Clubes universitarios","Ligas municipales de waterpolo"},
            new String[]{"UNAM Pumas: equipo y entrenamiento en CU","Liga Nacional de Waterpolo México","Asociaciones estatales de natación"},
            new String[]{"Bañador de competición","Gorra de waterpolo","Goggles"},
            "Necesitas saber nadar bien antes de empezar. Busca un equipo local que acepte principiantes."
        ),

        new Deporte("Surf", "🏄", "ACUATICOS",
            "Deslizarse sobre las olas usando una tabla. Combina equilibrio, fuerza y conexión con el mar.",
            "PRINCIPIANTE", "INDIVIDUAL", "EXTERIOR", false, true, 3,
            new String[]{"Equilibrio y coordinación","Fuerza de core y brazos","Conexión con la naturaleza","Reducción del estrés"},
            new String[]{"Playas con olas (zonas costeras)","Escuelas de surf en zonas turísticas","Piscinas de olas artificiales (limitadas)"},
            new String[]{"Puerto Escondido, Oaxaca (famosa a nivel mundial)","Sayulita y Punta Mita, Nayarit","Barra de Nexpa, Michoacán","Ensenada y San Miguel, Baja California","Escuelas de surf en Cancún y Riviera Maya"},
            new String[]{"Tabla de surf (longboard para principiantes)","Traje de neopreno (en agua fría)","Cera para tabla","Leash (correa de seguridad)"},
            "Empieza con un longboard (tabla larga) y toma clases con instructor local. Las primeras semanas son solo paddling y pop-up en tierra."
        ),

        new Deporte("Kayak", "🛶", "ACUATICOS",
            "Navegación en embarcación individual con remo doble. Puede ser en río, lago o mar.",
            "PRINCIPIANTE", "INDIVIDUAL", "EXTERIOR", false, true, 2,
            new String[]{"Fuerza de brazos y espalda","Resistencia cardiovascular","Coordinación","Contacto con la naturaleza"},
            new String[]{"Lagos y presas","Ríos con diferentes niveles de dificultad","Mares y costas","Centros de aventura y ecoturismo"},
            new String[]{"Parque Nacional Cañón del Sumidero, Chiapas","Valle de Bravo, Estado de México","Lago de Pátzcuaro, Michoacán","Bahías de Huatulco, Oaxaca","La Paz, Baja California Sur"},
            new String[]{"Kayak (alquiler disponible en la mayoría de sitios)","Chaleco salvavidas","Remo doble","Ropa cómoda que pueda mojarse"},
            "Para empezar, busca un lago tranquilo o zona costera calmada. Muchos sitios ofrecen alquiler y guía incluida."
        ),

        // ── RAQUETA ──
        new Deporte("Tenis", "🎾", "RAQUETA",
            "Deporte de raqueta individual o en dobles sobre una cancha de distintas superficies.",
            "TODOS", "AMBAS", "AMBOS", false, true, 3,
            new String[]{"Cardio intenso","Agilidad y reflejos","Coordinación ojo-mano","Trabaja todo el cuerpo","Disciplina táctica"},
            new String[]{"Clubes de tenis privados","Canchas públicas en parques","Centros deportivos municipales","Escuelas de tenis"},
            new String[]{"Centros Deportivos del DIF en cada municipio","Club de Tenis México, D.F.","Parque Bicentenario (D.F.): canchas públicas","Ligas locales de tenis en cada ciudad","UNAM y universidades públicas"},
            new String[]{"Raqueta de tenis","Pelotas de tenis","Zapatos de tenis (suela específica por superficie)","Ropa deportiva cómoda"},
            "Toma clases con un instructor al menos 2 meses antes de jugar partidos. El agarre y la técnica de golpe son clave para evitar lesiones de codo."
        ),

        new Deporte("Pádel", "🏓", "RAQUETA",
            "Deporte de pared y raqueta corta, más accesible que el tenis y muy social.",
            "PRINCIPIANTE", "EQUIPO", "INTERIOR", false, true, 2,
            new String[]{"Fácil de aprender","Cardio moderado-alto","Social y divertido","Táctica en pareja","Reflejos"},
            new String[]{"Clubs de pádel","Centros deportivos con pistas","Complejos deportivos privados"},
            new String[]{"Padel Indoor México D.F.","Club de Pádel Monterrey","Federación Mexicana de Pádel: directorio de clubes","Centros deportivos en Guadalajara, Querétaro, Mérida"},
            new String[]{"Pala de pádel","Pelotas de pádel","Zapatos de pádel o deportivos de agarre"},
            "El pádel es uno de los deportes que más rápido se aprende. En 2-3 sesiones ya puedes jugar partidos completos con diversión."
        ),

        new Deporte("Badminton", "🏸", "RAQUETA",
            "Deporte de raqueta con volante (gallito). Requiere velocidad y agilidad extrema.",
            "PRINCIPIANTE", "AMBAS", "INTERIOR", false, true, 1,
            new String[]{"Velocidad de reacción","Agilidad y desplazamientos","Coordinación","Cardio intenso","Bajo costo"},
            new String[]{"Gimnasios con canchas de badminton","Centros deportivos públicos","Escuelas y universidades","Parques techados"},
            new String[]{"CONADE: programas de badminton en estados","Centros Deportivos municipales gratuitos","UNAM, IPN, universidades: canchas disponibles","Federación Mexicana de Badminton: clubes afiliados"},
            new String[]{"Raqueta de badminton (muy económica)","Volantes de pluma o nylon","Zapatos con buena tracción lateral"},
            "Es el deporte de raqueta más económico para empezar. Puedes jugar en espacios techados sin cancha oficial marcada."
        ),

        // ── COMBATE ──
        new Deporte("Box", "🥊", "CONTACTO",
            "Arte marcial y deporte de combate que desarrolla fuerza, velocidad, disciplina y confianza.",
            "PRINCIPIANTE", "INDIVIDUAL", "INTERIOR", true, true, 2,
            new String[]{"Cardio intenso","Coordinación y reflejos","Fuerza de brazos y core","Disciplina mental","Autodefensa"},
            new String[]{"Gimnasios de box","Centros deportivos con área de combate","Clubes de box populares","Academias de artes marciales"},
            new String[]{"Gimnasio Canelo (Guadalajara)","El Paredon Boxing Gym, CDMX","IMSS / ISSSTE: algunos tienen programas de box","Gimnasios municipales en casi toda la república","Federación Mexicana de Box: gimnasios federados"},
            new String[]{"Guantes de box (10-16 oz)","Vendas para manos","Casco (para sparring)","Protector bucal","Ropa deportiva cómoda"},
            "Los primeros 2 meses son solo técnica: guardia, movimiento de pies y golpes básicos. No te lances al sparring hasta dominar la base."
        ),

        new Deporte("Jiu-Jitsu Brasileño", "🥋", "CONTACTO",
            "Arte marcial de suelo enfocada en llaves y estrangulaciones. Técnica sobre fuerza bruta.",
            "PRINCIPIANTE", "INDIVIDUAL", "INTERIOR", true, true, 2,
            new String[]{"Fuerza funcional total","Disciplina y paciencia","Autodefensa muy efectiva","Pensamiento estratégico","Comunidad fuerte"},
            new String[]{"Academias de BJJ","Clubes de artes marciales mixtas","Gimnasios con tatami"},
            new String[]{"Federación Mexicana de Jiu-Jitsu","Gracie Barra México: academias en todo el país","Team Atos México","Academias locales en CDMX, Monterrey, Guadalajara, Querétaro"},
            new String[]{"Gi (kimono) o ropa de entrenamiento","Rashguard (para no-gi)","Protector bucal","Vendas opcionales"},
            "El BJJ tiene una de las comunidades más acogedoras para principiantes. Muchas academias ofrecen clase de prueba gratuita."
        ),

        new Deporte("Taekwondo", "🦵", "CONTACTO",
            "Arte marcial coreana famosa por sus patadas altas y rápidas. Deporte olímpico.",
            "PRINCIPIANTE", "INDIVIDUAL", "INTERIOR", true, true, 1,
            new String[]{"Flexibilidad extrema","Velocidad de reacción","Disciplina y respeto","Autoestima","Coordinación"},
            new String[]{"Dojos de taekwondo","Centros deportivos municipales","Escuelas con programa extraescolar","CONADE"},
            new String[]{"CONADE: programa nacional de taekwondo","Federación Mexicana de Taekwondo","Centros Deportivos Municipales en todo el país","Muchas escuelas públicas tienen programa de TKD"},
            new String[]{"Dobok (uniforme blanco)","Protectores (peto, guantes, casco, tibiales)","Cinturón según grado"},
            "México es potencia mundial en taekwondo. Es fácil encontrar dojo y el costo suele ser muy accesible."
        ),

        new Deporte("Lucha Libre", "🤼", "CONTACTO",
            "Disciplina única de lucha con elementos de espectáculo. Tradición cultural mexicana.",
            "PRINCIPIANTE", "INDIVIDUAL", "INTERIOR", true, true, 1,
            new String[]{"Fuerza y potencia","Agilidad y acrobacia","Resistencia física","Identidad cultural mexicana","Disciplina"},
            new String[]{"Arenas de lucha libre","Escuelas de lucha","Gimnasios especializados"},
            new String[]{"Arena México, CDMX (la catedral de la lucha libre)","Arena Coliseo, CDMX","Escuela de Lucha Libre del CMLL","Federación de Lucha Libre del Estado de México","Escuelas independientes en casi todas las ciudades"},
            new String[]{"Mallas y ropa deportiva elástica","Botas de lucha","Máscara (opcional y personal)"},
            "Busca una escuela seria con instructor titulado. Los primeros meses son caídas, rodadas y acondicionamiento físico intenso."
        ),

        // ── EQUIPO ──
        new Deporte("Fútbol", "⚽", "COLECTIVOS",
            "El deporte más popular del mundo y de México. Resistencia, velocidad y trabajo en equipo.",
            "TODOS", "EQUIPO", "AMBOS", false, true, 1,
            new String[]{"Cardio y resistencia","Trabajo en equipo","Agilidad y velocidad","Coordinación","Sentido de pertenencia"},
            new String[]{"Canchas de fútbol en parques públicos","Campos de fútbol municipales","Canchas sintéticas de alquiler","Ligas de fútbol amateur locales"},
            new String[]{"Canchas sintéticas en todo el país (~$100-300/hr)","Ligas de barrio y colonias","IMSS / ISSSTE: torneos internos","Ligas municipales gratuitas","Parques públicos con cancha (entrada libre)"},
            new String[]{"Tenis de fútbol o tacos","Espinilleras","Ropa deportiva","Balón (compartido en equipo)"},
            "Únete a una liga de barrio o cancha pública. En México el fútbol se juega en cada esquina, no necesitas equipo formal para empezar."
        ),

        new Deporte("Basketball", "🏀", "COLECTIVOS",
            "Deporte de equipo de alto impacto con saltos, sprints y estrategia constante.",
            "PRINCIPIANTE", "EQUIPO", "AMBOS", false, true, 1,
            new String[]{"Cardio intenso","Salto y potencia","Coordinación y pase","Trabajo de equipo","Visión espacial"},
            new String[]{"Canchas de basketball en parques","Gimnasios con duela","Centros deportivos","Canchas al aire libre"},
            new String[]{"Parques públicos con cancha (entrada libre)","IMSS / CONADE: ligas y torneos","Ligas 3x3 en casi toda ciudad","UNAM, IPN: ligas universitarias","Centros deportivos municipales"},
            new String[]{"Zapatos de basketball (con soporte de tobillo)","Ropa holgada cómoda","Balón (compartido)"},
            "El basketball callejero (3x3) es ideal para empezar. Busca cancha en tu parque más cercano y únete a quien ya esté jugando."
        ),

        new Deporte("Voleibol", "🏐", "COLECTIVOS",
            "Deporte de red por equipos, disponible en cancha o en playa. Coordinación y timing.",
            "PRINCIPIANTE", "EQUIPO", "AMBOS", false, true, 1,
            new String[]{"Coordinación y timing","Salto y potencia","Trabajo en equipo","Cardio moderado-alto","Reflejos"},
            new String[]{"Gimnasios con cancha de voleibol","Playas (voleibol de playa)","Centros deportivos","Escuelas y universidades"},
            new String[]{"Canchas públicas en parques","Playas de Cancún, Puerto Vallarta, Acapulco (voli playa)","UNAM / IPN: ligas internas","Ligas municipales y de colonias","CONADE: centros de alto rendimiento"},
            new String[]{"Rodilleras (para posición de libero)","Zapatos con buena amortiguación","Ropa cómoda"},
            "El voleibol de playa es perfecto para socializar y aprender sin presión. En interiores, busca una liga recreativa antes que competitiva."
        ),

        new Deporte("Béisbol / Softbol", "⚾", "COLECTIVOS",
            "Deporte de bate y guante con profunda tradición en el norte de México.",
            "PRINCIPIANTE", "EQUIPO", "EXTERIOR", false, true, 2,
            new String[]{"Coordinación ojo-mano","Trabajo en equipo","Concentración","Reflejos","Fuerza de brazos"},
            new String[]{"Estadios de béisbol","Diamantes públicos","Ligas municipales","Escuelas"},
            new String[]{"Estadio Alfredo Harp Helú, CDMX (Diablos Rojos)","Liga Mexicana de Béisbol: equipos en todo el norte","Ligas municipales en Sonora, Sinaloa, Veracruz","CONADE: béisbol en programas escolares","Diamantes en parques públicos del norte del país"},
            new String[]{"Guante de béisbol","Bate","Casco de bateo","Zapatos con tacos","Uniforme del equipo"},
            "El softbol es más accesible para adultos sin experiencia previa. Busca una liga recreativa en tu municipio."
        ),

        // ── ATLETISMO ──
        new Deporte("Running / Carrera", "🏃", "ATLETISMO",
            "El deporte más accesible del mundo: solo necesitas zapatos y salir a la calle.",
            "PRINCIPIANTE", "INDIVIDUAL", "EXTERIOR", false, true, 1,
            new String[]{"Cardio intenso","Quema calórica alta","Disciplina mental","Bienestar psicológico","No requiere instalación"},
            new String[]{"Cualquier calle, parque o pista","Circuitos urbanos","Estadios con pista de tartán","Bosques y zonas verdes"},
            new String[]{"Bosque de Chapultepec, CDMX (gratis)","Parque Fundidora, Monterrey (gratis)","Bosque de la Primavera, Guadalajara","Parques lineales en casi todas las ciudades","Estadios olímpicos con pista pública (algunos)","Circuito de Campeones, Querétaro"},
            new String[]{"Zapatillas de running (inversión clave, $800-2500)","Ropa técnica transpirable","Reloj GPS (opcional pero útil)","Audífonos deportivos opcionales"},
            "Empieza con el método run-walk: alterna 1 min corriendo y 2 min caminando. Aumenta gradualmente. Lo más importante es la constancia, no la velocidad."
        ),

        new Deporte("Trail Running", "🏔️", "ATLETISMO",
            "Correr por senderos naturales, montañas y caminos no pavimentados. Aventura y naturaleza.",
            "INTERMEDIO", "INDIVIDUAL", "EXTERIOR", false, true, 2,
            new String[]{"Resistencia extrema","Fuerza de piernas","Contacto con la naturaleza","Orientación","Libertad"},
            new String[]{"Montañas y cerros","Parques nacionales","Reservas naturales","Bosques"},
            new String[]{"Nevado de Toluca, Estado de México","Sierra de Guadalupe, CDMX","Parque Nacional Izta-Popo","Barrancas del Cobre, Chihuahua","Peñas de Huitzizilapan, Lerma","Nevado de Colima"},
            new String[]{"Zapatillas de trail (suela de agarre)","Chaleco de hidratación","Bastones (opcionales)","Ropa técnica de capas"},
            "Empieza en senderos cortos y bien marcados. Descarga la app AllTrails para encontrar rutas cerca de ti con reseñas y mapas offline."
        ),

        new Deporte("Triatlón", "🏊🚴🏃", "ATLETISMO",
            "Disciplina que combina natación, ciclismo y carrera en una sola competencia.",
            "AVANZADO", "INDIVIDUAL", "AMBOS", false, true, 3,
            new String[]{"Condición física total","Resistencia extrema","Disciplina y planificación","Superación personal","Comunidad apasionada"},
            new String[]{"Clubes de triatlón","Eventos y competencias","Piscinas + rutas ciclistas + circuitos de carrera"},
            new String[]{"Federación Mexicana de Triatlón","Ironman México, Cozumel (reconocido mundialmente)","Club Triatlón UNAM","Triatlón Vivaaerobus (Ciudad de México)","Grupos de triatlón en Strava y Facebook locales"},
            new String[]{"Traje de triatlón (neopreno para agua fría)","Bicicleta (ruta o triatlón)","Zapatillas de running y ciclismo","Transición (zona de cambio de equipo)"},
            "Empieza por el sprint (750m nado, 20km bici, 5km carrera). Únete a un club de triatlón: te guiarán en los 3 entrenamientos simultáneos."
        ),

        // ── CICLISMO ──
        new Deporte("Ciclismo de ruta", "🚴", "CICLISMO",
            "Ciclismo en carretera o circuito urbano. Cardio de bajo impacto y alta eficiencia.",
            "PRINCIPIANTE", "INDIVIDUAL", "EXTERIOR", false, true, 3,
            new String[]{"Cardio excelente","Bajo impacto articular","Fuerza de piernas","Exploración urbana y rural","Comunidad activa"},
            new String[]{"Ciclovías urbanas","Carreteras con poco tráfico","Velódromos","Circuitos en parques"},
            new String[]{"Red de ciclovías CDMX (más de 300 km)","ECOBICI: bicicleta pública en CDMX","Ciclovías en Guadalajara, Monterrey, Querétaro","Velódromo Olímpico del Pedregal, CDMX","Ruta México–Cuernavaca (ciclistas experimentados)"},
            new String[]{"Bicicleta de ruta ($3000-15000+)","Casco (obligatorio)","Luces delantera y trasera","Candado","Guantes y culote ciclista"},
            "Empieza con ECOBICI o bici prestada antes de invertir en una propia. Une a un grupo de rodada de tu ciudad (muchos son gratuitos y abiertos)."
        ),

        new Deporte("MTB / Ciclismo de Montaña", "🚵", "CICLISMO",
            "Ciclismo en terreno natural con obstáculos, bajadas y subidas técnicas.",
            "INTERMEDIO", "INDIVIDUAL", "EXTERIOR", false, true, 3,
            new String[]{"Fuerza y resistencia","Adrenalina controlada","Contacto con la naturaleza","Técnica y precisión","Superación de miedos"},
            new String[]{"Bosques y montañas","Bike parks","Cerros y brechas","Parques naturales"},
            new String[]{"Bike Park Bosques de Monterreal, Arteaga","La Marquesa, Estado de México","Mtb Ajusco, CDMX","Bosque de la Primavera, Guadalajara","Parque Ecológico de Xochimilco"},
            new String[]{"Bicicleta de montaña ($4000-20000+)","Casco integral o de media cara","Rodilleras y coderas","Guantes de MTB","Gafas de protección"},
            "Busca un bike park local con rutas clasificadas por dificultad (verde-azul-rojo-negro). Empieza en verde sin importar tu condición física."
        ),

        new Deporte("Patinaje", "⛸️", "CICLISMO",
            "Patinaje en línea, quad o sobre hielo. Cardio fluido y muy divertido.",
            "PRINCIPIANTE", "INDIVIDUAL", "AMBOS", false, false, 2,
            new String[]{"Equilibrio y coordinación","Cardio suave-moderado","Diversión garantizada","Bajo impacto en rodillas","Social"},
            new String[]{"Pistas de patinaje","Ciclovías amplias","Malecones y paseos peatonales","Pistas de hielo"},
            new String[]{"Pista de Hielo del Palacio de los Deportes, CDMX","World Trade Center Pista de Hielo, CDMX","Malecón de Ensenada y Mazatlán (patines en línea)","Ciclovías de CDMX, Guadalajara y Monterrey","Plazas comerciales con pista de hielo temporal"},
            new String[]{"Patines en línea o quad (alquiler disponible)","Casco","Rodilleras, coderas y muñequeras"},
            "La primera sesión usa alquiler para saber si te gusta antes de invertir. El parque o ciclovía es ideal para el primer aprendizaje."
        ),

        // ── MENTE Y CUERPO ──
        new Deporte("Yoga", "🧘", "MENTE_CUERPO",
            "Práctica milenaria que une cuerpo, mente y respiración. Infinitas variantes de intensidad.",
            "TODOS", "INDIVIDUAL", "AMBOS", false, false, 1,
            new String[]{"Flexibilidad profunda","Fuerza isométrica","Manejo del estrés","Conciencia corporal","Mejora el sueño"},
            new String[]{"Estudios de yoga","Parques al aire libre","Online desde casa","Centros holísticos","Gimnasios con clases"},
            new String[]{"Estudios de yoga en toda la república","Clases gratuitas en Chapultepec (fines de semana)","Centros comunitarios con clases a bajo costo","Plataformas online: Yoga con Adriene, Down Dog (gratis)","UNAM: clases de yoga abiertas a la comunidad"},
            new String[]{"Tapete/Mat de yoga","Ropa cómoda y elástica","Bloques y correa (opcional para principiantes)"},
            "El yoga no es de flexibles, es para quien quiere volverse flexible. Empieza con clases de Hatha Yoga o Yoga para principiantes. Online es una excelente opción."
        ),

        new Deporte("Pilates", "🤸", "MENTE_CUERPO",
            "Sistema de ejercicios enfocado en el core, postura y control del movimiento.",
            "TODOS", "INDIVIDUAL", "INTERIOR", false, false, 2,
            new String[]{"Core muy fuerte","Mejora la postura","Rehabilitación de lesiones","Control corporal","Reduce dolor lumbar"},
            new String[]{"Estudios de Pilates","Gimnasios con clases grupales","Fisioterapia","Online desde casa"},
            new String[]{"Estudios de Pilates en CDMX, Monterrey, Guadalajara","Clases grupales en gimnasios Smart Fit, Sportium","Plataformas online con clases gratuitas","Hospitales y clínicas de rehabilitación (Pilates clínico)"},
            new String[]{"Mat de Pilates (más grueso que el de yoga)","Reformer (máquina específica, en estudios)","Ropa ajustada que permita ver la alineación"},
            "El Pilates en mat es más económico que en reformer. Busca clases grupales de mat antes de invertir en sesiones privadas con máquina."
        ),

        new Deporte("Tai Chi", "☯️", "MENTE_CUERPO",
            "Arte marcial interna china de movimientos lentos y fluidos. Meditación en movimiento.",
            "TODOS", "INDIVIDUAL", "AMBOS", false, false, 1,
            new String[]{"Equilibrio y coordinación","Reducción del estrés","Salud articular","Concentración","Ideal para adultos mayores"},
            new String[]{"Parques públicos (tradición practicarlo al aire libre)","Centros culturales","INAPAM","Grupos comunitarios"},
            new String[]{"Parques públicos en todo el país (grupos gratuitos)","INAPAM: clases para adultos mayores sin costo","Centros Culturales del FONCA","Asociación de Tai Chi Chuan de México","Grupos en Facebook por ciudad"},
            new String[]{"Ropa holgada y cómoda","Zapatos planos de suela delgada","Ningún equipo especial"},
            "El tai chi es gratuito en la mayoría de parques. Busca en Google 'Tai Chi en [tu ciudad]' para encontrar grupos que practican al aire libre en la mañana."
        ),

        // ── FUERZA ──
        new Deporte("Gimnasio / Musculación", "🏋️", "FUERZA",
            "Entrenamiento con pesas y máquinas para desarrollar fuerza, músculo y composición corporal.",
            "TODOS", "INDIVIDUAL", "INTERIOR", false, false, 2,
            new String[]{"Aumento de masa muscular","Metabolismo más alto","Postura mejorada","Fuerza funcional","Confianza corporal"},
            new String[]{"Gimnasios comerciales","Gimnasios universitarios","Gimnasios municipales","Home gym","Centros de alto rendimiento"},
            new String[]{"Smart Fit (cadena económica en todo México, desde $299/mes)","Sportium (gama media)","Gimnasios universitarios UNAM, IPN, TEC","Gimnasios municipales gratuitos o de bajo costo","IMSS: algunos con área de pesas","Centros deportivos estatales"},
            new String[]{"Zapatos deportivos con suela plana (para pesas)","Ropa cómoda","Guantes de entrenamiento (opcionales)","Cinturón lumbar (para cargas pesadas)"},
            "Smart Fit es la opción más accesible con instalaciones completas. Los primeros 3 meses enfócate en técnica, no en peso. Considera 2-3 sesiones con un entrenador para aprender los movimientos básicos."
        ),

        new Deporte("CrossFit", "🔥", "FUERZA",
            "Entrenamiento funcional de alta intensidad que combina halterofilia, cardio y gimnasia.",
            "INTERMEDIO", "EQUIPO", "INTERIOR", false, true, 3,
            new String[]{"Condición física completa","Comunidad muy motivadora","Variedad de entrenamientos","Fuerza y cardio simultáneos","Superación constante"},
            new String[]{"Boxes de CrossFit certificados","Solo existen como afiliados oficiales"},
            new String[]{"CrossFit Boxes en CDMX, Monterrey, Guadalajara, Puebla","Buscador oficial: affiliate.crossfit.com","Precios típicos: $700-1500/mes en México","Muchos boxes ofrecen clase de prueba gratuita"},
            new String[]{"Zapatillas multifuncionales (Nano, Metcon)","Rope de saltar","Guantes o vendas","Cinturón de levantamiento"},
            "El CrossFit tiene una curva de aprendizaje técnico. Asegúrate de que el box tenga coaches certificados y que escalen los movimientos para principiantes."
        ),

        new Deporte("Calistenia", "💪", "FUERZA",
            "Entrenamiento con el peso corporal: dominadas, fondos, planchas y movimientos avanzados.",
            "PRINCIPIANTE", "INDIVIDUAL", "AMBOS", false, false, 1,
            new String[]{"Fuerza funcional real","Costo cero o mínimo","Puede hacerse en cualquier lugar","Control corporal avanzado","Comunidad de aprendizaje"},
            new String[]{"Parques calistenia (barras al aire libre)","Parques públicos con estructura","Home gym con barra","Gimnasios con área funcional"},
            new String[]{"Parques con barras en CDMX, Monterrey, Guadalajara","SEDESOL: instalación de parques calistenia en colonias","YouTube: comunidad hispanohablante muy activa","Grupos de calistenia en Facebook por ciudad","Parques deportivos municipales"},
            new String[]{"Barra de dominadas (para casa, $300-800)","Paralelas portátiles (opcionales)","Anillos de gimnasia (nivel avanzado)","Bandas de asistencia para principiantes"},
            "Empieza con las progresiones básicas: dominadas negativas, fondos en silla, plancha. La app 'Madbarz' tiene rutinas gratuitas con progresión estructurada."
        ),

        // ── AVENTURA ──
        new Deporte("Escalada", "🧗", "AVENTURA",
            "Ascender paredes verticales usando fuerza, técnica y determinación. Indoor o en roca natural.",
            "PRINCIPIANTE", "INDIVIDUAL", "AMBOS", false, false, 2,
            new String[]{"Fuerza de agarre y brazos","Resolución de problemas","Concentración total","Superación del miedo","Comunidad acogedora"},
            new String[]{"Rocódromos (muros de escalada indoor)","Paredes naturales de roca","Cañones y formaciones rocosas"},
            new String[]{"El Muro Escalada, CDMX","Rocódromo UNAM, Ciudad Universitaria","Diedro Rock Gym, Monterrey","Potrero Chico, Nuevo León (world class)","El Chico, Hidalgo (escalada en roca)","La Huasteca, Nuevo León","Jilotepec, Estado de México"},
            new String[]{"Zapatos de escalada (alquiler en rocódromo)","Arnés (alquiler en rocódromo)","Magnesio (carbonato de calcio para el agarre)","Cuerda y cinta express (para vías)"},
            "Los rocódromos son el mejor punto de entrada. Paga una clase de iniciación que incluye equipo: en 2 horas ya estarás subiendo tu primera pared."
        ),

        new Deporte("Senderismo / Hiking", "🥾", "AVENTURA",
            "Caminar por senderos naturales, bosques, montañas o cañones. El deporte más natural.",
            "PRINCIPIANTE", "INDIVIDUAL", "EXTERIOR", false, false, 1,
            new String[]{"Cardiovascular suave-moderado","Contacto con la naturaleza","Fortalece piernas y core","Bienestar mental","Social (grupos grandes)"},
            new String[]{"Parques nacionales","Cerros y montañas","Reservas de la biósfera","Rutas ecológicas"},
            new String[]{"Parque Nacional Iztaccíhuatl-Popocatépetl","Nevado de Toluca, Estado de México","Sierra de San Pedro Mártir, Baja California","Cerro del Tepozteco, Morelos","La Malinche, Tlaxcala","El Chico, Hidalgo","Cumbres de Monterrey, NL"},
            new String[]{"Botas de senderismo o tenis de trail","Bastones (opcionales para pendientes)","Mochila con agua y snacks","Ropa por capas","Bloqueador solar y repelente"},
            "Descarga AllTrails para encontrar senderos cerca de ti con dificultad, distancia y reseñas. Empieza con senderos cortos de dificultad 'fácil' y ve aumentando."
        ),

        new Deporte("Rappel / Rapel", "🪢", "AVENTURA",
            "Descender en vertical usando cuerdas y arnés. Adrenalina controlada en entornos naturales.",
            "PRINCIPIANTE", "INDIVIDUAL", "EXTERIOR", false, false, 2,
            new String[]{"Supera el miedo a las alturas","Confianza en el equipo","Fuerza de brazos","Adrenalina positiva","Trabajo en equipo"},
            new String[]{"Cañones y barrancas","Cascadas","Paredes de roca","Con empresa de ecoturismo"},
            new String[]{"Cascadas de Pinal de Amoles, Querétaro","Barranca de Metztitlán, Hidalgo","Cascadas de Cola de Caballo, NL","Grutas de Cacahuamilpa, Guerrero","Operadores certificados en todo el país"},
            new String[]{"Arnés (proporcionado por operador)","Casco","Guantes de cuero","Ropa que pueda ensuciarse"},
            "Siempre ve con un operador certificado y no con grupos informales. Verifica que el equipo esté en buen estado antes de iniciar."
        ),

        // ── URBANOS ──
        new Deporte("Skateboard", "🛹", "URBANOS",
            "Deslizarse y realizar trucos sobre una tabla con ruedas. Cultura y expresión urbana.",
            "PRINCIPIANTE", "INDIVIDUAL", "EXTERIOR", false, false, 2,
            new String[]{"Equilibrio y coordinación","Perseverancia ante las caídas","Expresión creativa","Comunidad muy unida","Deporte olímpico"},
            new String[]{"Skate parks","Plazas públicas","Estacionamientos vacíos","Canchas de concreto"},
            new String[]{"Skatepark del Parque Bicentenario, CDMX","Skatepark de CU, UNAM","Skatepark Monterrey (varios)","Parque Hundido, CDMX","Skateparks municipales en ciudades principales","Comunidades locales en Instagram y Facebook"},
            new String[]{"Patineta completa ($500-1500)","Casco","Rodilleras y coderas","Muñequeras (para caídas)"},
            "Empieza aprendiendo a caer bien antes de intentar trucos. La comunidad skater es muy abierta: ve al skatepark y alguien te enseñará los básicos."
        ),

        new Deporte("Baile / Danza Urbana", "💃", "URBANOS",
            "Hip-hop, breaking, salsa, bachata, cumbia... el movimiento como expresión y deporte.",
            "PRINCIPIANTE", "AMBAS", "INTERIOR", false, false, 1,
            new String[]{"Coordinación rítmica","Expresión corporal","Cardio divertido","Socialización","Confianza en uno mismo"},
            new String[]{"Academias de baile","Clases comunitarias","Parques públicos (grupos gratuitos)","Fiestas y eventos"},
            new String[]{"Academias de baile en toda la república","Casas de Cultura (clases gratuitas o muy baratas)","INBAL: talleres de danza","Grupos de bachata, salsa y cumbia en plazas públicas","YouTube: canales gratuitos de aprendizaje"},
            new String[]{"Ropa cómoda que permita el movimiento","Zapatos de baile o deportivos","Nada más necesitas actitud"},
            "Las Casas de Cultura ofrecen clases de baile a precios muy accesibles o gratuitas. Busca la tuya en cultura.gob.mx"
        ),

        new Deporte("Parkour / Freerunning", "🏃", "URBANOS",
            "Arte del desplazamiento urbano: superar obstáculos usando el cuerpo de forma fluida y creativa.",
            "PRINCIPIANTE", "INDIVIDUAL", "EXTERIOR", false, false, 1,
            new String[]{"Agilidad extrema","Fuerza funcional real","Creatividad en el movimiento","Superación de miedos","Lectura del entorno"},
            new String[]{"Parques con estructuras","Plazas públicas","Zonas urbanas","Gimnasios de parkour"},
            new String[]{"Grupos de parkour en CDMX, Guadalajara, Monterrey","Comunidades en Facebook e Instagram por ciudad","Parques públicos y espacios abiertos (sin costo)","ACRO Park (CDMX): instalaciones específicas"},
            new String[]{"Ropa cómoda y elástica","Zapatos con buena tracción y flexibles","Ningún equipo especial para empezar"},
            "Busca grupos de parkour en tu ciudad en Facebook o Instagram. La comunidad es muy abierta y enseña desde cero. Empieza con movimientos básicos en el suelo antes de subir a obstáculos."
        )
    );

    // ── FILTROS INTERACTIVOS ──────────────────────────────────────
    record Filtros(
        String categoria,
        String modalidad,
        String entorno,
        String nivel,
        int costoMax,
        boolean soloSinContacto
    ) {}

    // ── VISTA PRINCIPAL ───────────────────────────────────────────
    public static void mostrar(Scanner sc) {
        boolean activo = true;

        while (activo) {
            CuerpoAutoApp.clearScreen();
            System.out.println(BLUE + BOLD + """
              ┌─────────────────────────────────────────────────────────┐
              │        🏅  EXPLORADOR DE DEPORTES                       │
              │   Encuentra tu deporte ideal y dónde practicarlo        │
              └─────────────────────────────────────────────────────────┘
            """ + RESET);

            System.out.println("  " + BOLD + "¿Cómo quieres buscar?" + RESET + "\n");
            System.out.println("  " + CYAN   + "[1]" + RESET + " Explorar por categoría  (fútbol, yoga, escalada...)");
            System.out.println("  " + YELLOW + "[2]" + RESET + " Filtrar por mis preferencias  (entorno, modalidad, costo...)");
            System.out.println("  " + GREEN  + "[3]" + RESET + " Buscar deporte por nombre o palabra clave");
            System.out.println("  " + RED    + "[0]" + RESET + " Volver al menú principal");
            System.out.println();
            System.out.print("  Elige: ");

            switch (sc.nextLine().trim()) {
                case "1" -> explorarPorCategoria(sc);
                case "2" -> explorarPorFiltros(sc);
                case "3" -> buscarPorNombre(sc);
                case "0" -> activo = false;
                default  -> {}
            }
        }

        CuerpoAutoApp.clearScreen();
        CuerpoAutoApp.printBanner();
    }

    // ── EXPLORACIÓN POR CATEGORÍA ─────────────────────────────────
    static void explorarPorCategoria(Scanner sc) {
        CuerpoAutoApp.clearScreen();
        System.out.println(BLUE + BOLD + "\n  📂 CATEGORÍAS DE DEPORTE\n" + RESET);

        Categoria[] cats = Categoria.values();
        for (int i = 0; i < cats.length; i++) {
            System.out.printf("  %s[%2d]%s %-28s %s%s%s%n",
                    YELLOW, i + 1, RESET,
                    cats[i].etiqueta,
                    GRAY, cats[i].descripcion, RESET);
        }
        System.out.println(RED + "\n  [0]  Volver" + RESET);
        System.out.print("\n  Elige categoría: ");
        String entrada = sc.nextLine().trim();

        if (entrada.equals("0")) return;
        try {
            int idx = Integer.parseInt(entrada) - 1;
            if (idx >= 0 && idx < cats.length) {
                mostrarDeportesDeCategoria(sc, cats[idx]);
            }
        } catch (NumberFormatException ignored) {}
    }

    static void mostrarDeportesDeCategoria(Scanner sc, Categoria cat) {
        List<Deporte> lista = CATALOGO.stream()
                .filter(d -> d.categoria().equals(cat.name()))
                .toList();

        CuerpoAutoApp.clearScreen();
        System.out.println(BLUE + BOLD + "\n  " + cat.etiqueta + "\n" + RESET);

        for (int i = 0; i < lista.size(); i++) {
            Deporte d = lista.get(i);
            System.out.printf("  %s[%d]%s %s %-26s %s%s%s%n",
                    YELLOW, i + 1, RESET,
                    d.emoji(), d.nombre(),
                    GRAY, "Nivel: " + d.nivel() + "  ·  Costo: " + estrellasCosto(d.costoAprox()), RESET);
        }
        System.out.println(RED + "\n  [0] Volver" + RESET);
        System.out.print("\n  Elige un deporte: ");

        seleccionarYMostrarFicha(sc, lista);
    }

    // ── EXPLORACIÓN POR FILTROS ───────────────────────────────────
    static void explorarPorFiltros(Scanner sc) {
        CuerpoAutoApp.clearScreen();
        System.out.println(YELLOW + BOLD + "\n  🔍 FILTROS DE BÚSQUEDA\n" + RESET);

        // Modalidad
        System.out.println("  ¿Prefieres practicarlo?");
        System.out.println("  " + CYAN + "[1]" + RESET + " Solo / Individual");
        System.out.println("  " + CYAN + "[2]" + RESET + " En equipo / Con otros");
        System.out.println("  " + CYAN + "[3]" + RESET + " Me da igual");
        System.out.print("  → ");
        String mod = sc.nextLine().trim();
        String modalidad = switch (mod) { case "1" -> "INDIVIDUAL"; case "2" -> "EQUIPO"; default -> "TODAS"; };

        // Entorno
        System.out.println("\n  ¿Dónde prefieres practicarlo?");
        System.out.println("  " + CYAN + "[1]" + RESET + " En interiores (gimnasio, alberca, dojo...)");
        System.out.println("  " + CYAN + "[2]" + RESET + " Al aire libre (parque, montaña, calle...)");
        System.out.println("  " + CYAN + "[3]" + RESET + " Me da igual");
        System.out.print("  → ");
        String ent = sc.nextLine().trim();
        String entorno = switch (ent) { case "1" -> "INTERIOR"; case "2" -> "EXTERIOR"; default -> "TODOS"; };

        // Nivel
        System.out.println("\n  ¿Cuál es tu nivel de experiencia deportiva?");
        System.out.println("  " + CYAN + "[1]" + RESET + " Principiante total");
        System.out.println("  " + CYAN + "[2]" + RESET + " Tengo algo de base");
        System.out.println("  " + CYAN + "[3]" + RESET + " Intermedio o avanzado");
        System.out.print("  → ");
        String niv = sc.nextLine().trim();
        String nivel = switch (niv) { case "1" -> "PRINCIPIANTE"; case "3" -> "AVANZADO"; default -> "INTERMEDIO"; };

        // Costo
        System.out.println("\n  ¿Cuánto puedes invertir mensualmente?");
        System.out.println("  " + CYAN + "[1]" + RESET + " Lo mínimo posible (gratis o casi)");
        System.out.println("  " + CYAN + "[2]" + RESET + " Inversión moderada ($200-800/mes)");
        System.out.println("  " + CYAN + "[3]" + RESET + " Sin límite definido");
        System.out.print("  → ");
        String cos = sc.nextLine().trim();
        int costoMax = switch (cos) { case "1" -> 1; case "2" -> 2; default -> 3; };

        // Contacto
        System.out.println("\n  ¿Estás dispuesto a practicar deportes de contacto físico?");
        System.out.println("  " + CYAN + "[1]" + RESET + " Sí, sin problema");
        System.out.println("  " + CYAN + "[2]" + RESET + " No, prefiero sin contacto");
        System.out.print("  → ");
        boolean sinContacto = sc.nextLine().trim().equals("2");

        // Aplicar filtros
        List<Deporte> resultados = CATALOGO.stream()
            .filter(d -> modalidad.equals("TODAS") || d.modalidad().equals(modalidad) || d.modalidad().equals("AMBAS"))
            .filter(d -> entorno.equals("TODOS") || d.entorno().equals(entorno) || d.entorno().equals("AMBOS"))
            .filter(d -> d.nivel().equals("TODOS") || d.nivel().equals(nivel) ||
                         (nivel.equals("PRINCIPIANTE") && d.nivel().equals("TODOS")) ||
                         (nivel.equals("INTERMEDIO")))
            .filter(d -> d.costoAprox() <= costoMax)
            .filter(d -> !sinContacto || !d.contacto())
            .toList();

        CuerpoAutoApp.clearScreen();
        System.out.println(YELLOW + BOLD + "\n  🎯 Deportes que coinciden con tu perfil:\n" + RESET);

        if (resultados.isEmpty()) {
            System.out.println(GRAY + "  No se encontraron deportes con esos filtros. Prueba con menos restricciones.\n" + RESET);
            CuerpoAutoApp.pause(sc);
            return;
        }

        for (int i = 0; i < resultados.size(); i++) {
            Deporte d = resultados.get(i);
            System.out.printf("  %s[%2d]%s %s %-26s %s%s%s%n",
                    YELLOW, i + 1, RESET,
                    d.emoji(), d.nombre(),
                    GRAY, estrellasCosto(d.costoAprox()) + "  " + d.nivel(), RESET);
        }

        System.out.println(RED + "\n  [0] Volver" + RESET);
        System.out.print("\n  Elige un deporte para ver dónde practicarlo: ");
        seleccionarYMostrarFicha(sc, resultados);
    }

    // ── BÚSQUEDA POR NOMBRE ───────────────────────────────────────
    static void buscarPorNombre(Scanner sc) {
        System.out.print("\n  Escribe el nombre del deporte: ");
        String query = sc.nextLine().trim().toLowerCase();

        List<Deporte> resultados = CATALOGO.stream()
                .filter(d -> d.nombre().toLowerCase().contains(query)
                        || d.descripcion().toLowerCase().contains(query)
                        || d.categoria().toLowerCase().contains(query)
                        || Arrays.stream(d.beneficios()).anyMatch(b -> b.toLowerCase().contains(query)))
                .toList();

        if (resultados.isEmpty()) {
            System.out.println(RED + "\n  No encontré \"" + query + "\" en el catálogo." + RESET);
            System.out.println(GRAY + "  Prueba con: fútbol, yoga, box, natación, tenis, escalada..." + RESET);
            CuerpoAutoApp.pause(sc);
            return;
        }

        System.out.println(GREEN + BOLD + "\n  Resultados para \"" + query + "\":\n" + RESET);
        for (int i = 0; i < resultados.size(); i++) {
            Deporte d = resultados.get(i);
            System.out.printf("  %s[%d]%s %s %s%n", YELLOW, i + 1, RESET, d.emoji(), d.nombre());
        }

        System.out.println(RED + "\n  [0] Volver" + RESET);
        System.out.print("\n  Elige: ");
        seleccionarYMostrarFicha(sc, resultados);
    }

    // ── SELECTOR Y FICHA ──────────────────────────────────────────
    static void seleccionarYMostrarFicha(Scanner sc, List<Deporte> lista) {
        String entrada = sc.nextLine().trim();
        if (entrada.equals("0")) return;
        try {
            int idx = Integer.parseInt(entrada) - 1;
            if (idx >= 0 && idx < lista.size()) {
                imprimirFichaDeporte(sc, lista.get(idx));
            }
        } catch (NumberFormatException ignored) {}
    }

    static void imprimirFichaDeporte(Scanner sc, Deporte d) {
        CuerpoAutoApp.clearScreen();

        System.out.println(BLUE + BOLD + "\n  ╔══════════════════════════════════════════════════════════╗");
        System.out.printf("  ║  %s  %-50s║%n", d.emoji(), d.nombre());
        System.out.printf("  ║  %-55s║%n", Categoria.valueOf(d.categoria()).etiqueta);
        System.out.println("  ╚══════════════════════════════════════════════════════════╝" + RESET);

        System.out.println("\n  " + GRAY + d.descripcion() + RESET);

        // Info rápida
        System.out.println("\n  " + BOLD + "── PERFIL DEL DEPORTE ──────────────────────────────" + RESET);
        System.out.printf("  %-20s %s%n", "Nivel de entrada:", nivelColor(d.nivel()) + d.nivel() + RESET);
        System.out.printf("  %-20s %s%n", "Modalidad:", d.modalidad().equals("AMBAS") ? "Individual o en equipo" : d.modalidad());
        System.out.printf("  %-20s %s%n", "Entorno:", d.entorno().equals("AMBOS") ? "Interior y exterior" : d.entorno());
        System.out.printf("  %-20s %s%n", "Contacto físico:", d.contacto() ? RED + "Sí" + RESET : GREEN + "No" + RESET);
        System.out.printf("  %-20s %s%n", "Costo estimado:", estrellasCosto(d.costoAprox()));

        // Beneficios
        System.out.println("\n  " + BOLD + GREEN + "✅ Beneficios principales:" + RESET);
        for (String b : d.beneficios()) System.out.println("     " + GREEN + "•" + RESET + " " + b);

        // Equipamiento
        System.out.println("\n  " + BOLD + YELLOW + "🎒 Equipamiento necesario:" + RESET);
        for (String e : d.equipamiento()) System.out.println("     " + YELLOW + "•" + RESET + " " + e);

        // Lugares genéricos
        System.out.println("\n  " + BOLD + CYAN + "📍 ¿Dónde practicarlo? (general):" + RESET);
        for (String l : d.lugaresGenericos()) System.out.println("     " + CYAN + "▸" + RESET + " " + l);

        // Lugares específicos México
        System.out.println("\n  " + BOLD + PURPLE + "🇲🇽 Lugares y opciones específicas en México:" + RESET);
        for (String l : d.lugaresEspecificosMX()) System.out.println("     " + PURPLE + "📌" + RESET + " " + l);

        // Consejo de inicio
        System.out.println("\n  " + BOLD + "💡 Consejo para empezar:" + RESET);
        System.out.println("  " + YELLOW + d.consejoInicio() + RESET);

        // CTA final
        System.out.println("\n  " + GREEN + BOLD + "  ¡Solo falta dar el primer paso! 🚀" + RESET);

        CuerpoAutoApp.pause(sc);
    }

    // ── UTILIDADES ────────────────────────────────────────────────
    static String estrellasCosto(int nivel) {
        return switch (nivel) {
            case 1  -> GREEN  + "$ (Bajo / Gratuito)" + RESET;
            case 2  -> YELLOW + "$$ (Moderado)" + RESET;
            default -> RED    + "$$$ (Alto)" + RESET;
        };
    }

    static String nivelColor(String nivel) {
        return switch (nivel) {
            case "PRINCIPIANTE" -> GREEN;
            case "INTERMEDIO"   -> YELLOW;
            case "AVANZADO"     -> RED;
            default             -> CYAN;
        };
    }
}
