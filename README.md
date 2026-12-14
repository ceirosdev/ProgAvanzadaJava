# Programación Avanzada en Java

Proyecto de prácticas correspondiente a la unidad de **Programación avanzada en Java: Interfaces e hilos**, del ciclo formativo de Desarrollo de Aplicaciones Multiplataforma (DAM).

El proyecto reúne ejercicios dirigidos, ejercicios de desarrollo propio y retos prácticos orientados a comprender y aplicar las interfaces, la programación concurrente y la coordinación entre hilos en Java.

## Objetivos

- Comprender el funcionamiento de las interfaces y su papel como contratos entre clases.
- Aplicar polimorfismo mediante diferentes implementaciones de una misma interfaz.
- Utilizar interfaces funcionales, expresiones lambda y referencias a métodos.
- Comprender la diferencia entre ejecutar `run()` e iniciar un hilo mediante `start()`.
- Coordinar la ejecución de varios hilos mediante `join()`.
- Proteger los datos compartidos mediante `synchronized`.
- Implementar mecanismos de interrupción y cancelación cooperativa.
- Ejecutar tareas mediante `ExecutorService`.
- Enviar y recuperar resultados utilizando `Callable` y `Future`.
- Coordinar productores y consumidores mediante `BlockingQueue`.
- Aplicar los conocimientos anteriores a situaciones prácticas.

## Tecnologías y herramientas

- **Lenguaje:** Java.
- **Gestión del proyecto:** Gradle.
- **IDE:** IntelliJ IDEA.
- **Control de versiones:** Git.

El proyecto utiliza características modernas de Java, como clases `record`, métodos `main` simplificados y la importación estática de `java.lang.IO.println`.

> **Compatibilidad:** aunque el documento de referencia contempla una preparación inicial con JDK 17 o posterior, algunas prácticas de ampliación requieren Java 21 y el código desarrollado en este proyecto utiliza características de versiones posteriores. Por tanto, debe utilizarse un JDK compatible con las características efectivamente empleadas.

## Estructura del proyecto

```text
ProgAvanzadaJava/
│
├── .gradle/
├── .idea/
├── gradle/
├── build/
│
├── src/
│   └── main/
│       └── java/
│           │
│           ├── ejerciciosdir/
│           │   └── Ejemplos dirigidos del documento
│           │
│           ├── ejerciciosprop/
│           │   ├── Ejercicio1.java
│           │   ├── Ejercicio2.java
│           │   ├── Ejercicio3.java
│           │   ├── Ejercicio4.java
│           │   ├── Ejercicio5.java
│           │   ├── Ejercicio6.java
│           │   ├── Ejercicio7.java
│           │   ├── Ejercicio8.java
│           │   ├── Ejercicio9.java
│           │   ├── Ejercicio10.java
│           │   ├── Ejercicio11.java
│           │   └── Ejercicio12.java
│           │
│           └── retos/
│               ├── Reto1.java
│               └── Reto2.java
│
├── build.gradle
├── settings.gradle
├── gradlew
├── gradlew.bat
└── README.md
```

*La estructura muestra la organización lógica del código y los archivos principales del proyecto. Los directorios de configuración y compilación pertenecen al entorno de Gradle e IntelliJ IDEA.*

## Contenido

### 1. Ejercicios dirigidos (`ejerciciosdir`)

Contiene los ejemplos de referencia del documento, organizados alrededor de los siguientes conceptos:

| Ejercicio | Contenido |
|---|---|
| 1 | Interfaces: definición e implementación de contratos. |
| 2 | Polimorfismo: distintas implementaciones de una interfaz. |
| 3 | Métodos `default` y `static` en interfaces. |
| 4 | Interfaces funcionales, lambdas y referencias a métodos. |
| 5 | `Runnable`, `Thread`, `run()` y `start()`. |
| 6 | Coordinación de hilos mediante `join()`. |
| 7 | Estado compartido y sincronización con `synchronized`. |
| 8 | Interrupción y cancelación cooperativa. |
| 9 | `ExecutorService`, `Callable` y `Future`. |
| 10 | Patrón productor-consumidor mediante `BlockingQueue`. |

### 2. Ejercicios propios (`ejerciciosprop`)

Contiene doce ejercicios desarrollados a partir de los enunciados del documento.

#### Interfaces

| Archivo | Descripción |
|---|---|
| `Ejercicio1.java` | Jerarquía de figuras geométricas mediante la interfaz `Figura`. |
| `Ejercicio2.java` | Implementación de distintos canales de aviso. |
| `Ejercicio3.java` | Uso de métodos `default` en interfaces. |
| `Ejercicio4.java` | Operaciones intercambiables mediante una interfaz funcional. |

#### Hilos y coordinación

| Archivo | Descripción |
|---|---|
| `Ejercicio5.java` | Ejecución de dos trabajadores mediante `Runnable`. |
| `Ejercicio6.java` | Diferencias entre invocar `run()` e iniciar un hilo con `start()`. |
| `Ejercicio7.java` | Coordinación de dos hilos y presentación de un informe final. |
| `Ejercicio8.java` | Acceso concurrente a un contador compartido y sincronización. |

#### Cancelación y tareas

| Archivo | Descripción |
|---|---|
| `Ejercicio9.java` | Cancelación cooperativa mediante `interrupt()`. |
| `Ejercicio10.java` | Ejecución de tareas con `Callable`, `Future` y `ExecutorService`. |
| `Ejercicio11.java` | Comunicación entre productor y consumidor mediante `BlockingQueue`. |
| `Ejercicio12.java` | Integración de interfaces funcionales, hilos y recuperación de resultados. |

### 3. Retos (`retos`)

Esta sección contiene dos ejercicios de integración que aplican varios de los conceptos estudiados.

#### Reto 1: Gestor concurrente de avisos

Archivo: `Reto1.java`

Simula el envío concurrente de avisos a través de distintos canales.

Características:

- Define la interfaz `Canal` con el método `enviar(String mensaje)`.
- Implementa los canales `Consola` y `Pantalla`.
- Representa los avisos mediante un `record`.
- Ejecuta los envíos en un `ExecutorService` con dos hilos.
- Utiliza `Future` para recuperar los resultados.
- Mantiene el orden de presentación de los resultados según el orden de envío.
- Gestiona los errores mediante `ExecutionException`.
- Garantiza el cierre del ejecutor mediante `finally`.

**Pruebas realizadas:**

1. Envío correcto de los tres avisos: A01, A02 y A03.
2. Simulación de un fallo durante el envío de A02, identificando el error y contabilizando los dos envíos completados.

#### Reto 2: Reserva concurrente de plazas

Archivo: `Reto2.java`

Simula la reserva concurrente de plazas para un taller por parte de dos empleados.

Características:

- Define la interfaz `Reservable` con el método `boolean reservar()`.
- Implementa la clase `Taller`, que mantiene el número de plazas disponibles.
- Comparte una misma instancia de `Taller` entre dos hilos.
- Utiliza `synchronized` para proteger la comprobación de disponibilidad y el descuento de plazas.
- Registra las reservas aceptadas y rechazadas.
- Utiliza `join()` para esperar a que ambos empleados terminen antes de mostrar el balance.

**Pruebas realizadas:**

1. Cinco plazas disponibles y cuatro intentos por empleado: cinco reservas aceptadas, tres rechazadas y ninguna plaza restante.
2. Ninguna plaza disponible y cuatro intentos por empleado: cero reservas aceptadas, ocho rechazadas y ninguna plaza restante.

La distribución de los resultados entre los empleados puede variar debido a la planificación de los hilos.

## Conceptos fundamentales aplicados

### Interfaces y polimorfismo

Una interfaz establece un contrato que deben cumplir las clases que la implementan. Permite trabajar con diferentes objetos mediante un tipo común, sin depender de sus implementaciones concretas.

### Interfaces funcionales y expresiones lambda

Una interfaz funcional contiene un único método abstracto. Puede implementarse mediante expresiones lambda o referencias a métodos, facilitando la definición de comportamientos intercambiables.

### Hilos y concurrencia

Un hilo representa una secuencia independiente de ejecución dentro de un proceso.

- `Runnable`: define una tarea que no devuelve un resultado.
- `Thread`: representa un hilo de ejecución.
- `start()`: inicia un nuevo hilo.
- `run()`: contiene el código de la tarea, pero su invocación directa no inicia un hilo nuevo.
- `join()`: permite esperar a que otro hilo termine.

### Sincronización

Cuando varios hilos acceden a un mismo objeto, es necesario controlar las operaciones que modifican su estado.

`synchronized` permite proteger secciones críticas mediante el monitor asociado al objeto, evitando que varios hilos ejecuten simultáneamente el mismo bloque sincronizado sobre ese monitor.

### Interrupción y cancelación

`interrupt()` permite solicitar a un hilo que interrumpa su trabajo. La interrupción es cooperativa: el código de la tarea debe responder adecuadamente a esa solicitud.

### Ejecución de tareas y resultados

`ExecutorService` permite delegar tareas a un ejecutor que administra los hilos.

- `Callable<T>`: representa una tarea que puede devolver un resultado.
- `Future<T>`: representa el resultado pendiente de una tarea.
- `submit()`: envía una tarea al ejecutor.
- `get()`: recupera el resultado y espera si todavía no está disponible.
- `shutdown()`: inicia el cierre ordenado del ejecutor.

### Comunicación entre hilos

`BlockingQueue` facilita la comunicación entre productores y consumidores.

- `put()`: inserta un elemento y espera si la cola está llena.
- `take()`: extrae un elemento y espera si la cola está vacía.

## Ejecución del proyecto

El proyecto puede abrirse desde IntelliJ IDEA como un proyecto Gradle.

Para ejecutar un ejercicio:

1. Abre el proyecto en IntelliJ IDEA.
2. Localiza la clase correspondiente dentro de `src/main/java`.
3. Abre el archivo que deseas ejecutar.
4. Ejecuta su método `main` mediante la opción de ejecución del IDE.
5. Comprueba los resultados en la consola.

También es posible utilizar Gradle desde la terminal:

```powershell
.\gradlew.bat build
```

En macOS o Linux:

```bash
./gradlew build
```

La compilación requiere que el JDK configurado sea compatible con las características de Java utilizadas por el proyecto.

## Observaciones sobre la concurrencia

Los programas concurrentes no garantizan necesariamente un orden concreto de ejecución entre sus hilos.

Por ello, al comprobar los resultados conviene distinguir entre:

- **Resultados deterministas:** valores que deben mantenerse en todas las ejecuciones, como el balance final de las reservas.
- **Orden variable:** secuencia en la que los hilos imprimen sus mensajes.
- **Puntos de sincronización:** operaciones como `join()`, `synchronized` y `Future.get()` que permiten coordinar la ejecución o el acceso a los resultados.

El objetivo de las prácticas no es solamente obtener una salida determinada, sino comprender qué garantías proporciona cada mecanismo de concurrencia.

## Documento de referencia

**Programación avanzada en Java: Interfaces e hilos.**

Unidad 7 · Programación · 1.º DAM y DAW.

Material de referencia para los ejercicios dirigidos, ejercicios propios y retos desarrollados en este proyecto.