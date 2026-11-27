# 🎓 SISTEMA AULALOGIC
### Examen Práctico Integrador – Algoritmos y Lógica de Programación

<p align="center">
  <strong>Sistema de Gestión Académica desarrollado en Java</strong>
  <br>
  Universidad Técnica de Ambato
</p>

---

## 📌 1. Información del estudiante

| Información | Detalle |
|:---|:---|
| **Estudiante** | Sebastián Navas |
| **Carrera** | Ingeniería de Software |
| **Universidad** | Universidad Técnica de Ambato |
| **Facultad** | Ingeniería en Sistemas, Electrónica e Industrial |
| **Asignatura** | Algoritmos y Lógica de Programación |
| **Nivel** | Primero |
| **Lenguaje** | Java |
| **Variante asignada** | Pendiente de asignación |

---

## 📖 2. Descripción del proyecto

**AulaLogic** es un sistema desarrollado en Java que permite registrar, consultar, procesar y almacenar las calificaciones de los estudiantes de una asignatura.

El sistema funciona mediante una interfaz de consola y facilita la administración de la información académica, permitiendo calcular promedios, identificar calificaciones máximas y mínimas, determinar estados académicos y generar reportes generales sobre el rendimiento del curso.

Además, incorpora persistencia de datos mediante archivos de texto, lo que permite conservar los registros y recuperarlos automáticamente al iniciar nuevamente el programa.

---

## 🎯 3. Objetivos

- Registrar estudiantes con sus respectivos códigos, nombres y tres calificaciones.
- Validar los datos ingresados para evitar errores y registros duplicados.
- Calcular promedios y determinar el estado académico de cada estudiante.
- Consultar y organizar la información registrada.
- Generar reportes estadísticos sobre el rendimiento académico.
- Guardar y recuperar información mediante archivos de texto.

---

## 🛠️ 4. Tecnologías y herramientas utilizadas

| Tecnología / Herramienta | Aplicación |
|:---|:---|
| ☕ Java | Lenguaje de programación |
| 💻 Visual Studio Code | Entorno de desarrollo |
| 🌿 Git | Control de versiones |
| 🐙 GitHub | Repositorio y almacenamiento del proyecto |
| `ArrayList` | Gestión dinámica de estudiantes |
| Arreglos unidimensionales | Organización de datos |
| `FileWriter` | Escritura de archivos |
| `BufferedWriter` | Escritura eficiente de información |
| `FileReader` | Lectura de archivos |
| `BufferedReader` | Lectura eficiente de información |

---

## 📂 5. Estructura del proyecto

La organización de los archivos y directorios será la siguiente:

```text
Examen-ALP-Navas-Sebastian/
│
├── 📄 README.md
│
├── 📁 src/
│   ├── Main.java
│   ├── Estudiante.java
│   ├── GestionAcademica.java
│   └── GestorArchivos.java
│
├── 📁 datos/
│   └── estudiantes.txt
│
├── 📁 docs/
│   ├── Analisis.md
│   └── CasosDePrueba.md
│
└── 📁 evidencias/
    └── Ejecucion.png
```

---

## ⚙️ 6. Funcionalidades del sistema

El sistema AulaLogic contará con las siguientes funcionalidades:

| N.º | Funcionalidad | Descripción |
|:---:|:---|:---|
| 01 | Registro de estudiantes | Permite ingresar nuevos estudiantes. |
| 02 | Validación de datos | Controla códigos duplicados y calificaciones inválidas. |
| 03 | Cálculo de promedios | Obtiene el promedio individual de cada estudiante. |
| 04 | Notas máximas y mínimas | Identifica las calificaciones más altas y bajas. |
| 05 | Estado académico | Determina estudiantes aprobados y reprobados. |
| 06 | Búsqueda | Permite localizar estudiantes mediante su código. |
| 07 | Listado | Muestra todos los estudiantes registrados. |
| 08 | Reportes | Genera estadísticas del rendimiento académico. |
| 09 | Ordenamiento | Organiza estudiantes según su promedio. |
| 10 | Persistencia de datos | Guarda y recupera información mediante archivos de texto. |

---

## ▶️ 7. Instalación, compilación y ejecución

### Requisitos previos

Antes de ejecutar el proyecto, es necesario contar con:

- Java JDK instalado y configurado.
- Visual Studio Code.
- Extensiones de Java para Visual Studio Code (recomendado).

### Clonar el repositorio

```bash
git clone URL_DEL_REPOSITORIO
```

Ingresar a la carpeta del proyecto:

```bash
cd Examen-ALP-Navas-Sebastian
```

### Compilar el proyecto

Desde la terminal, ejecutar:

```bash
javac -d out src/*.java
```

### Ejecutar el programa

```bash
java -cp out Main
```

---

## 💾 8. Almacenamiento de información

AulaLogic utiliza archivos de texto para conservar la información de los estudiantes.

**Archivo de almacenamiento:**

```text
datos/estudiantes.txt
```

### Formato de los registros

Los datos se almacenan utilizando el carácter `;` como separador:

```text
E001;Ana Torres;15;18;12
E002;Luis Perez;8;10;12
```

Cada registro contiene:

1. Código del estudiante.
2. Nombre completo.
3. Primera calificación.
4. Segunda calificación.
5. Tercera calificación.

El sistema recupera automáticamente los registros almacenados al iniciar su ejecución y actualiza el archivo cuando se guardan nuevos cambios.

---

## 🧪 9. Pruebas y evidencias

Se realizarán pruebas para verificar el correcto funcionamiento de cada módulo del sistema.

### Casos de prueba previstos

- Registro correcto de estudiantes.
- Validación de códigos duplicados.
- Control de calificaciones fuera del rango permitido.
- Verificación del límite de aprobación.
- Búsqueda de estudiantes existentes e inexistentes.
- Generación de reportes sin registros.
- Guardado y recuperación de información.

### Evidencias de ejecución

Las capturas de pantalla y demás evidencias se almacenarán en:

```text
evidencias/
```

Los casos de prueba detallados se documentarán en `docs/CasosDePrueba.md`.

---

## 🌿 10. Control de versiones

El desarrollo del proyecto se gestionará mediante **Git y GitHub**, utilizando commits que permitan evidenciar el avance progresivo.

| Commit | Descripción |
|:---:|:---|
| 01 | Análisis del problema y estructura inicial del proyecto. |
| 02 | Implementación de clases y registro de estudiantes. |
| 03 | Procesamiento de calificaciones y persistencia de datos. |
| 04 | Ejecución de pruebas y documentación final. |

---

## ⚠️ 11. Limitaciones

Las funcionalidades pendientes de implementación o que presenten restricciones serán documentadas en esta sección una vez finalizado el desarrollo y las pruebas del sistema.

---

## 👨‍💻 Proyecto académico individual

**Universidad Técnica de Ambato**

- Carrera: Ingeniería de Software.
- Facultad: Ingeniería en Sistemas, Electrónica e Industrial.
- Asignatura: Algoritmos y Lógica de Programación.
- Estudiante: Sebastián Navas.

---

<p align="center">
  <strong>🎓 AULALOGIC</strong>
  <br>
  <em>Organizando calificaciones, facilitando la gestión académica.</em>
  <br><br>
  Desarrollado con ☕ Java
</p>
