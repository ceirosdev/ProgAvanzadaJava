package ejerciciosdir;

import static java.lang.IO.println;

public class Ejercicio8Dir {
  static void main() throws InterruptedException {
    Thread trabajador = new Thread(() -> {
      try {
        Thread.sleep(60_000);
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        println("Trabajo interrumpido");
      }
    });

    trabajador.start();
    trabajador.interrupt();
    trabajador.join();
    println("Hilo terminado");
  }
}
