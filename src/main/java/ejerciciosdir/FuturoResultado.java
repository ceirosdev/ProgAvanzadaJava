package ejerciciosdir;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import static java.lang.IO.println;

public class FuturoResultado {
  static void main() throws ExecutionException, InterruptedException {
    try (var ejecutor = Executors.newFixedThreadPool(2)) {
      Callable<Integer> primera = () -> 7 * 8;
      Callable<Integer> segunda = () -> 5 * 5;

      // Enviamos las dos tareas antes de esperar.
      Future<Integer> a = ejecutor.submit(primera);
      Future<Integer> b = ejecutor.submit(segunda);

      println("Total: " + (a.get() + b.get()));
    }
  }
}
