package ejerciciosprop;

import static java.lang.IO.println;

public class Ejercicio6 {

  // Tarea que identifica el hilo que la está ejecutando.
  static class IdentificarHilo implements Runnable {

    @Override
    public void run() {
      println(Thread.currentThread().getName());
    }
  }

  static void main() throws InterruptedException {
    Thread trabajador = new Thread(new IdentificarHilo());

    // Ejecuta run() directamente desde el hilo principal.
    trabajador.run();

    // Inicia la ejecución en un hilo independiente.
    trabajador.start();

    trabajador.join();
  }
}