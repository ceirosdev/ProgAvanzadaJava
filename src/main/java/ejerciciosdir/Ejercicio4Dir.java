package ejerciciosdir;

import static java.lang.IO.println;

public class Ejercicio4Dir {
  @FunctionalInterface
  interface Operacion {
    int aplicar(int numero);
  }

  static int calcular(int numero, Operacion operacion) {
    return operacion.aplicar(numero);
  }

  static void main() {
    Operacion doble = n -> 2 * n;

    println(calcular(5, doble));
    println(calcular(-7, Math::abs));
    println(calcular(7, n -> n * n)); // Cuadrado de un número
  }
}
