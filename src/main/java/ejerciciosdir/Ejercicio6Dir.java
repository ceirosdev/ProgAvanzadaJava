package ejerciciosdir;

import static java.lang.IO.println;

public class Ejercicio6Dir {
  static void main() throws InterruptedException {
    Thread a = new Thread(() -> println("Informe A listo"));
    Thread b = new Thread(() -> println("Informe B listo"));

    a.start();
    b.start();

    a.join();
    b.join();
    println("Ambos informes listos");
  }
}
