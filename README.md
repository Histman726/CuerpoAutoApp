# 💪 Fitness & Salud Deportiva

Aplicación de consola desarrollada en **Java 21** que actúa como guía interactiva personalizada de salud física. A partir de los datos del usuario (peso, altura, edad y sexo), el programa recomienda deportes, genera planes nutricionales adaptados al objetivo personal, y ofrece información práctica sobre lesiones deportivas comunes junto con remedios y orientación médica.

---

## ✨ Funcionalidades

### 🏅 1. Recomendador de deporte y rutina
Ingresa tu peso, altura, edad y sexo. El sistema calcula automáticamente tu **IMC**, **tasa metabólica basal (TMB)** y **peso ideal**, y con base en esos datos te recomienda los deportes más compatibles con tu perfil físico actual.

Para cada deporte recomendado puedes consultar:
- Rutina semanal completa día por día
- Ejercicios de adaptación con descripción y series
- Nota personalizada según tu categoría de IMC

**Deportes en catálogo:** Natación · Fútbol · Ciclismo · Yoga/Pilates · Running · Gimnasio/Musculación · Artes Marciales/Boxeo · Caminata Nordic Walking

---

### 🥗 2. Plan nutricional personalizado
Genera un plan de alimentación completamente adaptado a ti. El sistema te pregunta tu nivel de actividad física actual y tu objetivo, y calcula:

- **TDEE** (gasto calórico diario total)
- **Calorías objetivo** ajustadas según tu meta
- **Distribución de macronutrientes** en gramos y porcentaje (proteínas, carbohidratos, grasas)
- **Plan de 4 comidas** del día con ejemplos concretos y calorías aproximadas por comida
- **Alimentos estrella** recomendados para tu objetivo
- **Alimentos a evitar**
- **5 consejos personalizados** según tu objetivo
- **Litros de agua** diarios recomendados según tu peso

**Niveles de actividad:** Sedentario · Ligero · Moderado · Activo · Muy activo

**Objetivos disponibles:** Perder peso · Mantener figura · Ganar músculo · Definir y tonificar

---

### 🏥 3. Lesiones deportivas, remedios y especialistas
Módulo de orientación para lesiones y dolores surgidos durante el ejercicio o el deporte de alta intensidad. La navegación se hace por zona del cuerpo o por búsqueda libre con palabras clave.

Cada lesión incluye una ficha completa con:
- Descripción clínica y deportes de mayor riesgo
- Síntomas característicos para identificarla
- Primeros auxilios inmediatos
- Remedios caseros y naturales (árnica, cúrcuma, hielo/calor, agua de coco, foam roller, etc.)
- Lo que **NO** debes hacer bajo ninguna circunstancia
- Ejercicios específicos de prevención
- **A qué médico especialista acudir** y con qué nivel de urgencia
- Guía práctica para el sistema de salud mexicano (IMSS, ISSSTE, privado)
- Tiempo de recuperación estimado por nivel de gravedad

**Lesiones en catálogo:**

| Zona | Lesiones |
|------|----------|
| Pie / Tobillo / Rodilla | Esguince de tobillo, Rodilla del corredor (banda IT), Tendinitis rotuliana, Fractura por estrés |
| Espalda / Cuello | Lumbalgia (dolor lumbar), Contractura cervical / Trapecios |
| Hombro / Brazo | Tendinitis de hombro (manguito rotador) |
| Muscular / General | Calambres musculares, Contusión por golpe, Golpe de calor |

---

## 🗂️ Estructura del proyecto

```
CuerpoAutoApp/
├── cuerpoauto/
│   ├── Main.java                     ← Menú principal y navegación
│   ├── PerfilFisico.java             ← Record con cálculos de IMC, TMB y peso ideal
│   ├── RecomendadorDeporteModule.java← Lógica de recomendación y rutinas
│   ├── NutricionModule.java          ← Planes nutricionales por objetivo
│   └── LesionDeportivaModule.java    ← Catálogo de lesiones con fichas completas
├── run.sh                            ← Script de compilación y ejecución (Linux/Mac)
├── run.bat                           ← Script de compilación y ejecución (Windows)
└── README.md
```

---

## 🚀 Cómo ejecutar

### Requisitos
- **Java 21** o superior instalado
- Terminal con soporte de colores ANSI (recomendado para ver la interfaz completa)

### Linux / macOS
```bash
chmod +x run.sh
./run.sh
```

### Windows
```cmd
run.bat
```

### Manual
```bash
mkdir -p out
javac --release 21 -d out cuerpoauto/*.java
java -cp out cuerpoauto.Main
```

> **Nota sobre colores:** La terminal integrada de NetBeans no renderiza colores ANSI. La aplicación funciona correctamente, pero se verá sin colores. Para la experiencia visual completa usa la terminal del sistema operativo.

---

## 🛠️ Tecnologías y características de Java 21

- **Records** (`PerfilFisico`, `Lesion`, `Deporte`, etc.) para modelos de datos inmutables
- **Text blocks** para la interfaz de la consola
- **Switch expressions** para lógica de clasificación y recomendación
- **Stream API** con `filter`, `findFirst` y `limit` para el motor de recomendación
- **Sealed patterns** implícitos en la navegación por menú
- **Colores ANSI** para una interfaz de consola legible y clara
- Arquitectura modular: cada funcionalidad en su propio archivo

---

## ⚠️ Aviso

Este programa es de carácter **educativo e informativo**. Los planes nutricionales, las recomendaciones de ejercicio y la orientación sobre lesiones no sustituyen la consulta con profesionales de la salud certificados: médicos, nutriólogos, fisioterapeutas o entrenadores deportivos. Ante cualquier síntoma grave, acude a urgencias o consulta a un especialista.

---

## 📄 Licencia

Proyecto académico de uso libre. Desarrollado como parte del curso de Ingeniería de Pruebas.
