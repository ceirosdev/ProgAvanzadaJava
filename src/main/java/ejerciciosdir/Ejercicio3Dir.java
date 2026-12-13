package ejerciciosdir;

import static java.lang.IO.println;

public class Ejercicio3Dir {
  interface Formato {
    default String presentar(String texto) {
      return "[" + limpiar(texto) + "]";
    }

    static String limpiar(String texto) {
      return texto.trim();
    }
  }

  static class FormatoSimple implements Formato {
  }

  static void main() {
    Formato formato = new FormatoSimple();

    println(formato.presentar("   Java    "));
    println(Formato.limpiar("   DAM   "));
  }
}
