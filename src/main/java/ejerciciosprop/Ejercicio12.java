package ejerciciosprop;

import static java.lang.IO.println;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Ejercicio12 {

  // 1. Intercambiar la forma de aplicar un descuento.
  @FunctionalInterface
  interface Descuento {
    double aplicar(double precio);
  }

  static double aplicarDescuento(double precio, Descuento descuento) {
    return descuento.aplicar(precio);
  }

  static void main() throws InterruptedException, ExecutionException {

    // Dos implementaciones intercambiables mediante lambdas.
    Descuento descuento10 = precio -> precio * 0.90;
    Descuento descuento15 = precio -> precio * 0.85;

    println(aplicarDescuento(100, descuento10));
    println(aplicarDescuento(100, descuento15));

    // 2. Esperar a que terminen dos hilos.
    Thread hilo1 = new Thread(() -> println("Hilo 1 terminado"));
    Thread hilo2 = new Thread(() -> println("Hilo 2 terminado"));

    hilo1.start();
    hilo2.start();

    hilo1.join();
    hilo2.join();

    println("Ambos hilos han terminado");

    // 3. Obtener un resultado de una tarea ejecutada en un pool.
    ExecutorService ejecutor = Executors.newSingleThreadExecutor();

    try {
      Future<Integer> resultado = ejecutor.submit(() -> 7 * 8);

      println("Resultado: " + resultado.get());

    } finally {
      ejecutor.shutdown();
    }
  }
}