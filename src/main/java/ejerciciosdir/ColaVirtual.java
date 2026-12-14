package ejerciciosdir;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;

import static java.lang.IO.println;

public class ColaVirtual {
  static void main() throws ExecutionException, InterruptedException {
    BlockingQueue<String> cola = new ArrayBlockingQueue<>(1);
    try (var ejecutor = Executors.newVirtualThreadPerTaskExecutor()) {
      var consumidor = ejecutor.submit(() -> {
        while (true) {
          String pedido = cola.take();
          if (pedido.equals("FIN")) {
            return null;
          }
          println("Procesado: " + pedido);
        }
      });
      var productor = ejecutor.submit(() -> {
        cola.put("PDF01");
        cola.put("PDF02");
        cola.put("FIN");
        return null;
      });
      productor.get();
      consumidor.get();
    }
  }
}
