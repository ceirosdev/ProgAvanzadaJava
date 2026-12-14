package ejerciciosdir;

import java.util.concurrent.*;

import static java.lang.IO.println;

public class ConsultaConLimite {
  static void main() {
    // La respuesta simulada queda pendiente hasta cancelar.
    var respuesta = new CountDownLatch(1);
    try (var ejecutor = Executors.newVirtualThreadPerTaskExecutor()) {
      var futuro = ejecutor.submit(() -> {
        respuesta.await();
        return "Respuesta recibida";
      });

      try {
        println(futuro.get(100, TimeUnit.MILLISECONDS));
      } catch (TimeoutException | InterruptedException | ExecutionException ex) {
        futuro.cancel(true);
        println("Consulta fuera de plazo");
      }
    }
  }
}