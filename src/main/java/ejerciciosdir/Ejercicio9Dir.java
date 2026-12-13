package ejerciciosdir;

import java.util.concurrent.*;

import static java.lang.IO.println;

public class Ejercicio9Dir {
  static void main() throws ExecutionException, InterruptedException {
    ExecutorService ejecutor = Executors.newFixedThreadPool(2);
    try {
      Callable<Integer> primera = () -> 6 * 7;
      Future<Integer> a = ejecutor.submit(primera);
      Future<Integer> b = ejecutor.submit(() -> 10 + 5);
      println("A: " + a.get());
      println("B: " + b.get());
    } finally {
      ejecutor.shutdown();
    }
  }
}
