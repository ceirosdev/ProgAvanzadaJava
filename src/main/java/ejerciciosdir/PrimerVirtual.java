package ejerciciosdir;

import static java.lang.IO.println;

public class PrimerVirtual {
  static void main() throws InterruptedException {
    Thread hilo1 = Thread.ofVirtual().name("consulta1").start(() -> {
      Thread actual = Thread.currentThread();
      println("{hilo: " + actual.getName() + ", virtual: " + actual.isVirtual() + "}");
    });

    Thread hilo2 = Thread.ofPlatform().name("consulta2").start(() -> {
      Thread actual = Thread.currentThread();
      println("{hilo: " + actual.getName() + ", virtual: " + actual.isVirtual() + "}");
    });

    hilo1.join();
    hilo2.join();
    println("Consultas terminada");
  }
}
