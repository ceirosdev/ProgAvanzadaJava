package retos;

import static java.lang.IO.println;

import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Reto1 {

  interface Canal {
    void enviar(String mensaje);
  }

  static class Consola implements Canal {
    @Override
    public void enviar(String mensaje) {
      println("Consola: " + mensaje);
    }
  }

  static class Pantalla implements Canal {
    private final boolean fallar;

    Pantalla(boolean fallar) {
      this.fallar = fallar;
    }

    @Override
    public void enviar(String mensaje) {
      if (fallar) {
        throw new IllegalStateException("Fallo de prueba");
      }

      println("Pantalla: " + mensaje);
    }
  }

  record Aviso(String codigo, String mensaje, Canal canal) {}

  record Resultado(String codigo, String canal) {}

  static void ejecutar(boolean provocarFallo) throws InterruptedException {
    List<Aviso> avisos = List.of(
        new Aviso("A01", "Entrega recibida", new Consola()),
        new Aviso("A02", "Pedido preparado", new Pantalla(provocarFallo)),
        new Aviso("A03", "Envío completado", new Consola())
    );

    ExecutorService ejecutor = Executors.newFixedThreadPool(2);

    try {
      // Enviamos las tres tareas al pool.
      List<Future<Resultado>> resultados = avisos.stream()
          .map(aviso -> ejecutor.submit(() -> {
            aviso.canal().enviar(aviso.mensaje());

            return new Resultado(
                aviso.codigo(),
                aviso.canal().getClass().getSimpleName()
            );
          }))
          .toList();

      int completados = 0;

      // Recuperamos los resultados en el orden de envío.
      for (int i = 0; i < resultados.size(); i++) {
        try {
          Resultado resultado = resultados.get(i).get();

          println(resultado.codigo() + " completado por " + resultado.canal());
          completados++;

        } catch (ExecutionException e) {
          println(avisos.get(i).codigo() + " fallido: " + e.getCause().getMessage());
        }
      }

      println("Total de envíos completados: " + completados);

    } finally {
      ejecutor.shutdown();
    }
  }

  static void main() throws InterruptedException {
    println("=== PRUEBA 1: Todos los envíos correctos ===");
    ejecutar(false);

    println("\n=== PRUEBA 2: Fallo en A02 ===");
    ejecutar(true);
  }
}