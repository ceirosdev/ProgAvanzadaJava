package ejerciciosdir;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import static java.lang.IO.println;

public class FichaPedido {
  static void main() throws ExecutionException, InterruptedException {
    try (var ejecutor = Executors.newVirtualThreadPerTaskExecutor()) {
      Future<String> stock =
          ejecutor.submit(() -> consultar("Stock: 8", 150));
      Future<String> envio =
          ejecutor.submit(() -> consultar("Envío: 24 h", 100));

      println(stock.get());
      println(envio.get());
    }
  }

  private static String consultar(String dato, long espera)
      throws InterruptedException {
    Thread.sleep(espera); // Simula la espera de un servicio.
    return dato;
  }
}
