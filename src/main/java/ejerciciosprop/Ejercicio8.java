package ejerciciosprop;

import static java.lang.IO.println;

public class Ejercicio8 {

  // Contador compartido entre los tres trabajadores.
  static class Contador {

    private int valor = 0;

    // Evita que varios hilos modifiquen el contador simultáneamente.
    synchronized void incrementar() {
      valor++;
    }

    int obtenerValor() {
      return valor;
    }
  }

  static void main() throws InterruptedException {
    Contador contador = new Contador();

    Thread[] trabajadores = new Thread[3];

    for (int i = 0; i < trabajadores.length; i++) {
      trabajadores[i] = new Thread(() -> {
        for (int j = 0; j < 500; j++) {
          contador.incrementar();
        }
      });

      trabajadores[i].start();
    }

    // Espera a que terminen los tres trabajadores.
    for (Thread trabajador : trabajadores) {
      trabajador.join();
    }

    println("Total: " + contador.obtenerValor());
  }
}