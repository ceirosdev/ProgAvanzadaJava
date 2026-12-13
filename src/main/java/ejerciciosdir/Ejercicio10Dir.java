package ejerciciosdir;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class Ejercicio10Dir {
  static void main() throws InterruptedException {
    BlockingQueue<String> cola = new ArrayBlockingQueue<>(1);
    Thread consumidor = new Thread(() -> {
      try {
        String pedido = cola.take();
        while (!pedido.equals("FIN")) {
          System.out.println("Procesado: " + pedido);
          pedido = cola.take();
        }
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
      }
    });

    consumidor.start();
    cola.put("P01");
    cola.put("FIN");
    consumidor.join();
    System.out.println("Turno cerrado");
  }
}
