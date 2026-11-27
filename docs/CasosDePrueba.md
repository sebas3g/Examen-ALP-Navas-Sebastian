# 🧪 CASOS DE PRUEBA – AULALOGIC
### Examen Práctico Integrador – Algoritmos y Lógica de Programación

<p align="center">
  <strong>Documento de validación y verificación del sistema</strong>
  <br>
  Proyecto académico desarrollado en Java
</p>

---

## 📌 1. Información general

| Campo | Información |
|:---|:---|
| **Estudiante** | Sebastián Navas |
| **Asignatura** | Algoritmos y Lógica de Programación |
| **Proyecto** | Sistema de seguimiento del rendimiento académico – AulaLogic |
| **Variante asignada** | Pendiente de confirmación |
| **Total de casos de prueba** | 8 |

---

## 🎯 2. Objetivo de las pruebas

Verificar el correcto funcionamiento del sistema AulaLogic mediante la ejecución de diferentes casos de prueba que permitan comprobar el registro de estudiantes, las validaciones de datos, el procesamiento de calificaciones, las consultas académicas, la generación de reportes y el almacenamiento de información.

---

## 🔍 3. Casos de prueba

### CP01. Registro correcto de un estudiante

<badge color="success">APROBADO</badge>

**Objetivo:** Comprobar que el sistema permita registrar un estudiante correctamente.

**Entrada:**

| Campo | Valor |
|:---|:---|
| Código | `EST001` |
| Nombre | Ana Torres |
| Primera calificación | 18 |
| Segunda calificación | 17 |
| Tercera calificación | 19 |

**Resultado esperado:**

El estudiante se registra correctamente y el sistema muestra un mensaje de confirmación.

**Resultado obtenido:**

El sistema registró correctamente al estudiante y mostró el mensaje `Estudiante registrado`.

---

### CP02. Intento de registrar un código duplicado

<badge color="success">APROBADO</badge>

**Objetivo:** Comprobar que no se permita registrar dos estudiantes con el mismo código.

**Entrada:**

| Campo | Valor |
|:---|:---|
| Código | `EST001` |
| Nombre | Pedro López |
| Calificaciones | 15, 16, 14 |

**Resultado esperado:**

El sistema rechaza el registro y muestra un mensaje indicando que el código ya existe.

**Resultado obtenido:**

El sistema detectó que el código `EST001` ya estaba registrado y rechazó el nuevo registro.

---

### CP03. Calificación fuera del rango permitido

<badge color="success">APROBADO</badge>

**Objetivo:** Comprobar que las calificaciones ingresadas estén comprendidas entre 0 y 20.

**Entrada:**

| Campo | Valor |
|:---|:---|
| Código | `EST002` |
| Nombre | Luis Pérez |
| Calificaciones | 18, 25, 16 |

**Resultado esperado:**

El sistema rechaza la calificación 25 y solicita ingresar nuevamente una nota válida.

**Resultado obtenido:**

El sistema detectó que la calificación 25 estaba fuera del rango permitido, mostró un mensaje de error y solicitó ingresar nuevamente una calificación válida.

---

### CP04. Promedio igual al límite de aprobación

<badge color="success">APROBADO</badge>

**Objetivo:** Comprobar que un estudiante con promedio exactamente igual al límite asignado sea aprobado.

**Entrada:**

| Campo | Valor |
|:---|:---|
| Código | `EST0004` |
| Nombre | Carlos Ruiz |
| Calificaciones | 10, 11, 12 |
| Promedio | 11.0 |
| Límite configurado para la prueba | 11 |

**Resultado esperado:**

El estudiante aparece con el estado académico `APROBADO`.

**Resultado obtenido:**

El sistema calculó correctamente el promedio de 11.0 y mostró el estado `APROBADO`.

---

### CP05. Búsqueda de un estudiante existente

<badge color="success">APROBADO</badge>

**Objetivo:** Comprobar que el sistema encuentre un estudiante previamente registrado.

**Entrada:**

| Campo | Valor |
|:---|:---|
| Código de búsqueda | `EST001` |

**Resultado esperado:**

El sistema encuentra al estudiante y muestra su información académica.

**Resultado obtenido:**

El sistema encontró correctamente a Ana Torres y mostró su nombre, promedio y estado académico.

---

### CP06. Búsqueda de un estudiante inexistente

<badge color="success">APROBADO</badge>

**Objetivo:** Comprobar el comportamiento del sistema cuando el código buscado no existe.

**Entrada:**

| Campo | Valor |
|:---|:---|
| Código de búsqueda | `EST999` |

**Resultado esperado:**

El sistema muestra un mensaje indicando que el estudiante no fue encontrado.

**Resultado obtenido:**

El sistema informó correctamente que el estudiante no fue encontrado.

---

### CP07. Reporte sin estudiantes registrados

<badge color="success">APROBADO</badge>

**Objetivo:** Comprobar que el sistema controle la generación de reportes cuando no existen estudiantes registrados.

**Entrada:**

```text
Lista de estudiantes: vacía
```

**Resultado esperado:**

El sistema informa que no existen datos para generar el reporte y evita realizar divisiones entre cero.

**Resultado obtenido:**

El sistema detectó que no existían estudiantes registrados y mostró el mensaje `No hay datos para el reporte`, sin realizar cálculos innecesarios.

---

### CP08. Guardado y recuperación al reiniciar

<badge color="success">APROBADO</badge>

**Objetivo:** Comprobar que los estudiantes se guarden y puedan recuperarse después de cerrar y ejecutar nuevamente el programa.

**Entrada:**

1. Registrar estudiantes en el sistema.
2. Seleccionar la opción 5 para guardar los registros.
3. Cerrar el programa.
4. Ejecutar nuevamente la aplicación.

**Resultado esperado:**

Los estudiantes guardados aparecen nuevamente al iniciar el programa, sin duplicarse.

**Resultado obtenido:**

El sistema guardó correctamente los registros en el archivo `estudiantes.txt` y permitió recuperarlos al iniciar nuevamente la aplicación.

---

## 📊 4. Resumen general de pruebas

A continuación, se presenta el resumen de los ocho casos de prueba ejecutados:

| Código | Caso de prueba | Estado |
|:---:|:---|:---:|
| CP01 | Registro correcto | ✅ APROBADO |
| CP02 | Código duplicado | ✅ APROBADO |
| CP03 | Nota fuera de rango | ✅ APROBADO |
| CP04 | Promedio igual al límite | ✅ APROBADO |
| CP05 | Búsqueda existente | ✅ APROBADO |
| CP06 | Búsqueda inexistente | ✅ APROBADO |
| CP07 | Reporte vacío | ✅ APROBADO |
| CP08 | Guardado y recuperación | ✅ APROBADO |

### Indicadores de resultados

<p align="center">
  <strong>Resultados de las pruebas</strong>
</p>

| Indicador | Resultado |
|:---|:---:|
| Total de pruebas | 8 |
| Pruebas aprobadas | 8 |
| Pruebas rechazadas | 0 |
| Porcentaje de éxito | 100 % |

**Resultado general:** 8 de 8 pruebas aprobadas.

**Porcentaje de pruebas satisfactorias:** 100 %.

---

## 📝 5. Conclusión

Mediante la ejecución de los ocho casos de prueba se comprobó el funcionamiento de las principales operaciones del sistema AulaLogic.

Se verificaron los procesos de registro de estudiantes, validación de códigos y calificaciones, cálculo de promedios, búsqueda de información, generación de reportes académicos y persistencia de datos mediante archivos de texto.

Los resultados obtenidos evidenciaron que el sistema respondió correctamente ante las situaciones evaluadas y cumplió con los resultados esperados en cada caso de prueba.

Estas pruebas permitieron validar los componentes principales de la aplicación y comprobar el cumplimiento de los requisitos establecidos para el proyecto.

---


<p align="center">
  <strong>🎓 SISTEMA AULALOGIC</strong>
  <br>
  <em>Organizando calificaciones, facilitando la gestión académica.</em>
  <br><br>
  Desarrollado con ☕ Java
</p>
