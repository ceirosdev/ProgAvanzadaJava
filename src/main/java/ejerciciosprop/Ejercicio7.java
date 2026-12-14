package ejerciciosprop;

import static java.lang.IO.println;

public class Ejercicio7 {

  static void main() throws InterruptedException {
    Thread ventas = new Thread(() -> println("Ventas listas"));
    Thread stock = new Thread(() -> println("Stock listo"));

    ventas.start();
    stock.start();

    // Espera a que ambos trabajadores finalicen.
    ventas.join();
    stock.join();

    println("Informe completo");
  }
}