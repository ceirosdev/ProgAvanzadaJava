package ejerciciosprop;

import static java.lang.IO.println;

public class Ejercicio9 {

  // Tarea que puede ser interrumpida mientras duerme.
  static class Trabajador implements Runnable {

    @Override
    public void run() {
      try {
        Thread.sleep(5000);
      } catch (InterruptedException e) {
        println("Cancelada");
      }
    }
  }

  static void main() throws InterruptedException {
    Thread trabajador = new Thread(new Trabajador());

    trabajador.start();

    // Solicita la interrupción del trabajador.
    trabajador.interrupt();

    trabajador.join();

    println("Programa terminado");
  }
}