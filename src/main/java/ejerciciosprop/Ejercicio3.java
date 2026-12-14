
package ejerciciosprop;

import static java.lang.IO.println;

public class Ejercicio3 {

  // Interfaz con una implementación predeterminada.
  interface Formato {

    default String presentar(String texto) {
      return "[" + texto + "]";
    }
  }

  // Hereda el comportamiento predeterminado.
  static class FormatoCorchetes implements Formato {
  }

  // Sobrescribe el método para utilizar paréntesis.
  static class FormatoParentesis implements Formato {

    @Override
    public String presentar(String texto) {
      return "(" + texto + ")";
    }
  }

  static void main() {

    Formato corchetes = new FormatoCorchetes();
    Formato parentesis = new FormatoParentesis();

    println(corchetes.presentar("Java"));
    println(parentesis.presentar("Java"));
  }
}
