package ejerciciosprop;

import static java.lang.IO.println;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class Ejercicio11 {

  static void main() throws InterruptedException {
    BlockingQueue<String> cola = new ArrayBlockingQueue<>(2);

    Thread consumidor = new Thread(() -> {
      try {
        while (true) {
          String documento = cola.take();

          if (documento.equals("FIN")) {
            break;
          }

          println("Imprimiendo: " + documento);
        }
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
      }
    });

    consumidor.start();

    cola.put("PDF01");
    cola.put("PDF02");
    cola.put("PDF03");
    cola.put("FIN");

    consumidor.join();
  }
}