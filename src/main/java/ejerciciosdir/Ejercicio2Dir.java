package ejerciciosdir;

import static java.lang.IO.println;

public class Ejercicio2Dir {
  interface Canal {
    void enviar(String mensaje);
  }

  static class Consola implements Canal {
    @Override
    public void enviar(String mensaje) {
      println("Consola: " + mensaje);
    }
  }

  static void notificar(Canal canal) {
    canal.enviar("Hay una entrega nueva");
  }

  static class Pantalla implements Canal {
    @Override
    public void enviar(String mensaje) {
      println("Pantalla: " + mensaje);
    }
  }

  static void main() {
    notificar(new Consola());
    notificar(new Pantalla());

    // Implementar directamente el método abstracto de Canal
    notificar(mensaje -> println("Monitor: " + mensaje));
  }
}
