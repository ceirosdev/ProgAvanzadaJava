
package ejerciciosprop;

import static java.lang.IO.println;

public class Ejercicio2 {

  // Contrato común para los canales de aviso.
  interface Canal {
    void enviar(String mensaje);
  }

  // Implementación que muestra los avisos por consola.
  static class Consola implements Canal {

    @Override
    public void enviar(String mensaje) {
      println("Consola: " + mensaje);
    }
  }

  // Implementación que registra los avisos.
  static class Registro implements Canal {

    @Override
    public void enviar(String mensaje) {
      println("Registro: " + mensaje);
    }
  }

  // Método que recibe cualquier implementación de Canal.
  static void avisar(Canal canal, String mensaje) {
    canal.enviar(mensaje);
  }

  static void main() {

    avisar(new Consola(), "Entrega recibida");
    avisar(new Registro(), "Entrega recibida");
  }
}
