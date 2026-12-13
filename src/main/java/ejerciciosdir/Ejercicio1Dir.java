package ejerciciosdir;

import static java.lang.IO.println;

public class Ejercicio1Dir {
  interface Canal {
    void enviar(String mensaje);
  }

  static class Consola implements Canal {
    @Override
    public void enviar(String mensaje) {
      println("Consola: " + mensaje);
    }
  }

  static void main() {
    Canal canal1 = new Consola();
    canal1.enviar("Copia1 completada");

    // Definir la implementación del método abstracto sin clase intermedia
    Canal canal2 = str -> println("Consola: " + str);
    canal2.enviar("Copia2 completada");
  }
}
