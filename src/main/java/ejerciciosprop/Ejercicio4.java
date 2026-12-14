package ejerciciosprop;

import static java.lang.IO.println;

public class Ejercicio4 {

  // Contrato funcional para realizar una operación.
  @FunctionalInterface
  interface Operacion {
    int aplicar(int n);
  }

  // Ejecuta una operación sobre un número.
  static int calcular(Operacion operacion, int n) {
    return operacion.aplicar(n);
  }

  static void main() {
    // Definición de las operaciones mediante lambdas.
    Operacion cuadrado = n -> n * n;
    Operacion triple = n -> n * 3;

    println(calcular(cuadrado, 4));
    println(calcular(triple, 4));
  }
}