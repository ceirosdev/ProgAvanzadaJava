package ejerciciosprop;

import static java.lang.IO.println;

public class Ejercicio1 {

  // Contrato común para todas las figuras.
  interface Figura {
    double area();
  }

  // Implementación para rectángulos.
  static class Rectangulo implements Figura {

    private final double base;
    private final double altura;

    public Rectangulo(double base, double altura) {
      this.base = base;
      this.altura = altura;
    }

    @Override
    public double area() {
      return base * altura;
    }
  }

  // Implementación para cuadrados.
  static class Cuadrado implements Figura {

    private final double lado;

    public Cuadrado(double lado) {
      this.lado = lado;
    }

    @Override
    public double area() {
      return lado * lado;
    }
  }

  static void main() {

    Figura[] figuras = {
        new Rectangulo(3, 4),
        new Cuadrado(5)
    };

    for (Figura figura : figuras) {
      println(figura.area());
    }
  }
}
