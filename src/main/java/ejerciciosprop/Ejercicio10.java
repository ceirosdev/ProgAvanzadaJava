package ejerciciosprop;

import static java.lang.IO.println;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Ejercicio10 {

  static void main() throws InterruptedException, ExecutionException {
    ExecutorService ejecutor = Executors.newFixedThreadPool(2);

    try {
      Callable<Integer> tarea1 = () -> 7 * 8;
      Callable<Integer> tarea2 = () -> 5 * 5;

      Future<Integer> resultado1 = ejecutor.submit(tarea1);
      Future<Integer> resultado2 = ejecutor.submit(tarea2);

      int total = resultado1.get() + resultado2.get();

      println("Total: " + total);

    } finally {
      ejecutor.shutdown();
    }
  }
}
