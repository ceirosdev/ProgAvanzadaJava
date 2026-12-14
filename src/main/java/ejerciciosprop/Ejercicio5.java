package ejerciciosprop;

import static java.lang.IO.println;

public class Ejercicio5 {

  // Tarea que muestra los números del 1 al 3.
  static class Trabajador implements Runnable {

    @Override
    public void run() {
      for (int i = 1; i <= 3; i++) {
        println(Thread.currentThread().getName() + ": " + i);
      }
    }
  }

  static void main() throws InterruptedException {
    Thread trabajador1 = new Thread(new Trabajador(), "Trabajador 1");
    Thread trabajador2 = new Thread(new Trabajador(), "Trabajador 2");

    trabajador1.start();
    trabajador2.start();

    // Espera a que ambos trabajadores finalicen.
    trabajador1.join();
    trabajador2.join();
  }
}