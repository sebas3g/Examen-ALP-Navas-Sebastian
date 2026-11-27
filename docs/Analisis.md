# 📊 ANÁLISIS DEL PROBLEMA – AULALOGIC
### Examen Práctico Integrador – Algoritmos y Lógica de Programación

<p align="center">
  <strong>Documento de análisis y diseño del sistema</strong>
  <br>
  Proyecto académico desarrollado en Java
</p>

---

## 📌 1. Planteamiento del problema

La Universidad Técnica de Ambato requiere un sistema que permita registrar, consultar, procesar y almacenar las calificaciones de los estudiantes de una asignatura.

**AulaLogic** busca solucionar esta necesidad mediante una aplicación que funcione por consola, facilite la administración de los registros académicos y genere indicadores estadísticos sobre el rendimiento general del curso.

El sistema permitirá gestionar la información de cada estudiante, realizar operaciones matemáticas sobre sus calificaciones y conservar los datos mediante archivos de texto.

---

## 🔄 2. Análisis de entrada, proceso y salida

Para comprender el funcionamiento del sistema, se identifican tres elementos fundamentales: entrada, proceso y salida.

### 📥 Entrada

Los datos que ingresará el usuario al sistema son los siguientes:

| Dato | Tipo de dato | Descripción |
|:---|:---|:---|
| Código del estudiante | `String` | Identificador único del estudiante. |
| Nombre completo | `String` | Nombres y apellidos del estudiante. |
| Primera calificación | `int` | Primera nota registrada. |
| Segunda calificación | `int` | Segunda nota registrada. |
| Tercera calificación | `int` | Tercera nota registrada. |
| Opción del menú | `int` | Selección de una funcionalidad. |

### ⚙️ Proceso

El sistema ejecutará las siguientes operaciones:

1. Validar que el código del estudiante no esté repetido.
2. Comprobar que el código y el nombre no estén vacíos ni contengan punto y coma (`;`).
3. Verificar que las calificaciones estén comprendidas entre 0 y 20.
4. Almacenar las tres calificaciones en un arreglo unidimensional.
5. Calcular el promedio individual de cada estudiante.
6. Obtener la calificación máxima y mínima.
7. Determinar el estado académico según la variante asignada.
8. Buscar y listar estudiantes registrados.
9. Calcular los indicadores generales del curso.
10. Ordenar a los estudiantes de mayor a menor promedio.
11. Guardar y recuperar los registros mediante archivos de texto.

### 📤 Salida

El programa presentará los siguientes resultados:

- Información de los estudiantes registrados.
- Calificaciones individuales.
- Promedios de cada estudiante.
- Calificación máxima y mínima.
- Estado académico: **APROBADO o REPROBADO**.
- Cantidad total de estudiantes registrados.
- Cantidad de estudiantes aprobados y reprobados.
- Promedio general del curso.
- Porcentaje de estudiantes aprobados.
- Estudiante con el promedio más alto y más bajo.
- Listado de estudiantes ordenado según su promedio.

---

## 🧮 3. Variables y tipos de datos

Para el desarrollo del sistema se utilizarán las siguientes variables:

| Variable | Tipo de dato | Descripción |
|:---|:---|:---|
| `codigo` | `String` | Código identificador del estudiante. |
| `nombre` | `String` | Nombre completo del estudiante. |
| `notas` | `int[]` | Arreglo que almacena tres calificaciones. |
| `promedio` | `double` | Promedio individual del estudiante. |
| `notaMaxima` | `int` | Calificación más alta. |
| `notaMinima` | `int` | Calificación más baja. |
| `estado` | `String` | Estado académico del estudiante. |
| `estudiantes` | `ArrayList` | Lista dinámica de estudiantes. |
| `aprobados` | `int` | Contador de estudiantes aprobados. |
| `reprobados` | `int` | Contador de estudiantes reprobados. |
| `promedioGeneral` | `double` | Promedio general del curso. |
| `porcentajeAprobados` | `double` | Porcentaje de estudiantes aprobados. |
| `opcion` | `int` | Opción seleccionada en el menú. |

---

## 🛡️ 4. Restricciones y validaciones

Para garantizar la integridad de la información, el sistema deberá cumplir las siguientes restricciones:

1. El código del estudiante no puede repetirse.
2. El código y el nombre no pueden estar vacíos.
3. El código y el nombre no pueden contener el carácter punto y coma (`;`).
4. Las calificaciones deben estar comprendidas entre 0 y 20.
5. El promedio debe calcularse utilizando división decimal para evitar resultados enteros.
6. El estado académico dependerá de la variante asignada.
7. El programa debe controlar los casos en los que las listas estén vacías.
8. No se deben realizar divisiones entre cero.
9. Se deben controlar los errores relacionados con la lectura y escritura de archivos.

---

## 🏗️ 5. Arquitectura del sistema

El sistema estará organizado en cuatro clases principales, cada una con responsabilidades específicas.

### 📄 Estudiante.java

Representa a cada estudiante mediante los siguientes atributos:

- Código.
- Nombre completo.
- Arreglo de calificaciones.

**Responsabilidades:**

- Calcular el promedio individual.
- Obtener la nota máxima.
- Obtener la nota mínima.
- Determinar el estado académico.

### 📄 GestionAcademica.java

Administra la información de los estudiantes mediante una estructura `ArrayList`.

**Responsabilidades:**

- Registrar estudiantes.
- Validar la información ingresada.
- Buscar estudiantes por código.
- Listar los estudiantes registrados.
- Procesar las calificaciones.
- Generar reportes académicos.
- Ordenar estudiantes según su promedio.

### 📄 GestorArchivos.java

Se encarga de administrar el almacenamiento de información mediante archivos de texto.

**Responsabilidades:**

- Guardar los registros de estudiantes.
- Recuperar la información almacenada.
- Actualizar los registros del archivo.
- Controlar errores durante las operaciones de lectura y escritura.

**Clases de Java utilizadas:**

- `FileWriter`
- `BufferedWriter`
- `FileReader`
- `BufferedReader`

### 📄 Main.java

Contiene el método principal `main()` y coordina el funcionamiento general del programa.

**Responsabilidades:**

- Inicializar el sistema.
- Mostrar el menú principal.
- Solicitar opciones al usuario.
- Ejecutar las operaciones correspondientes.
- Coordinar las clases del sistema.
- Finalizar la ejecución del programa.

---

## 🔁 6. Algoritmo general

El funcionamiento general de AulaLogic seguirá la siguiente secuencia:

1. Iniciar el programa.
2. Crear las instancias necesarias.
3. Recuperar los registros almacenados en el archivo.
4. Mostrar el menú principal.
5. Solicitar una opción al usuario.
6. Evaluar la opción seleccionada.
7. Ejecutar la operación correspondiente.
8. Volver a mostrar el menú mientras la opción seleccionada no sea salir.
9. Guardar los registros antes de finalizar.
10. Terminar la ejecución del programa.

### Representación del flujo general

```text
          ┌──────────────────┐
          │      INICIO      │
          └────────┬─────────┘
                   │
          ┌────────▼─────────┐
          │ Inicializar el   │
          │     sistema      │
          └────────┬─────────┘
                   │
          ┌────────▼─────────┐
          │ Recuperar datos  │
          │   del archivo    │
          └────────┬─────────┘
                   │
          ┌────────▼─────────┐
          │ Mostrar menú     │
          │    principal     │
          └────────┬─────────┘
                   │
          ┌────────▼─────────┐
          │ Solicitar opción │
          └────────┬─────────┘
                   │
          ┌────────▼─────────┐
          │ Evaluar opción   │
          └────────┬─────────┘
                   │
          ┌────────▼─────────┐
          │ Ejecutar acción  │
          │   seleccionada   │
          └────────┬─────────┘
                   │
             ¿Desea salir?
                /     \
              NO       SÍ
              │         │
              └───┐     │
                  │  ┌──▼────────────┐
                  │  │ Guardar datos │
                  │  └──┬────────────┘
                  │     │
                  │  ┌──▼────────────┐
                  │  │      FIN      │
                  │  └───────────────┘
                  │
                  └── Volver al menú
```

---

## 📋 7. Menú principal

El sistema presentará un menú interactivo mediante consola con las siguientes opciones:

```text
=====================================
          SISTEMA AULALOGIC
       GESTIÓN DE CALIFICACIONES
=====================================

  1. Registrar estudiante
  2. Listar estudiantes
  3. Buscar estudiante
  4. Generar reporte académico
  5. Guardar registros
  6. Salir

=====================================
Seleccione una opción:
```

| Opción | Funcionalidad |
|:---:|:---|
| 1 | Registrar un nuevo estudiante. |
| 2 | Visualizar todos los estudiantes. |
| 3 | Buscar un estudiante mediante su código. |
| 4 | Generar un reporte del rendimiento académico. |
| 5 | Guardar los registros en el archivo de texto. |
| 6 | Finalizar la ejecución del programa. |

---

## ✅ 8. Resultado esperado

Se espera obtener un sistema funcional que permita administrar las calificaciones de los estudiantes, procesar información académica y conservar los registros mediante archivos de texto.

El desarrollo de AulaLogic permitirá aplicar los conocimientos adquiridos en la asignatura de Algoritmos y Lógica de Programación, utilizando:

- Variables y tipos de datos.
- Operadores aritméticos y lógicos.
- Estructuras de control.
- Ciclos y estructuras repetitivas.
- Arreglos unidimensionales.
- Listas dinámicas mediante `ArrayList`.
- Programación orientada a objetos.
- Manejo de archivos.
- Validaciones y manejo de excepciones.

---

## 👨‍💻 Información del proyecto

| Campo | Información |
|:---|:---|
| **Estudiante** | Sebastián Navas |
| **Proyecto** | AulaLogic |
| **Asignatura** | Algoritmos y Lógica de Programación |
| **Universidad** | Universidad Técnica de Ambato |
| **Carrera** | Ingeniería de Software |
| **Nivel** | Primero |

---

<p align="center">
  <strong>🎓 SISTEMA AULALOGIC</strong>
  <br>
  <em>Organizando calificaciones, facilitando la gestión académica.</em>
  <br><br>
  Desarrollado con ☕ Java
</p>
