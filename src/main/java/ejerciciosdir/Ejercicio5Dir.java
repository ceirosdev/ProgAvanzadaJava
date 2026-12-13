package ejerciciosdir;

import static java.lang.IO.println;

public class Ejercicio5Dir {
  static void main() throws InterruptedException {
    Thread.currentThread().setName("principal");
    Runnable tarea = () ->
        println(Thread.currentThread().getName());

    Thread hilo = new Thread(tarea, "trabajador");
    hilo.run();
    hilo.start();
    hilo.join();
  }
}
