package ejerciciosdir;

import static java.lang.IO.println;

public class Ejercicio7Dir {
  static class Contador {
    private int valor;

    synchronized void incrementar() {
      valor++;
    }
  }

  static void main() throws InterruptedException {
    Contador contador = new Contador();
    Runnable sumar = () -> {
      for (int i = 0; i < 1_000; i++) {
        contador.incrementar();
      }
    };
    Thread a = new Thread(sumar);
    Thread b = new Thread(sumar);
    a.start();
    b.start();
    a.join();
    b.join();
    println("Total: " + contador.valor);
  }
}
