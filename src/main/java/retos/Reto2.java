package retos;

import static java.lang.IO.println;

public class Reto2 {

  interface Reservable {
    boolean reservar();
  }

  static class Taller implements Reservable {
    private int plazas;

    private int aceptadas;
    private int rechazadas;

    Taller(int plazas) {
      this.plazas = plazas;
    }

    @Override
    public synchronized boolean reservar() {
      if (plazas > 0) {
        plazas--;
        aceptadas++;
        return true;
      }

      rechazadas++;
      return false;
    }

    synchronized void mostrarBalance() {
      println("Aceptadas: " + aceptadas);
      println("Rechazadas: " + rechazadas);
      println("Plazas restantes: " + plazas);
    }
  }

  static void ejecutar(int plazasIniciales) throws InterruptedException {
    Taller taller = new Taller(plazasIniciales);

    Runnable empleadoA = () -> reservarPlazas(taller, "A");
    Runnable empleadoB = () -> reservarPlazas(taller, "B");

    Thread hiloA = new Thread(empleadoA);
    Thread hiloB = new Thread(empleadoB);

    hiloA.start();
    hiloB.start();

    hiloA.join();
    hiloB.join();

    taller.mostrarBalance();
  }

  static void reservarPlazas(Taller taller, String empleado) {
    for (int i = 1; i <= 4; i++) {
      boolean reservada = taller.reservar();

      println(
          "Empleado " + empleado + " - Intento " + i + ": "
              + (reservada ? "Aceptada" : "Rechazada")
      );
    }
  }

  static void main() throws InterruptedException {
    println("=== PRUEBA 1: Cinco plazas ===");
    ejecutar(5);

    println("\n=== PRUEBA 2: Cero plazas ===");
    ejecutar(0);
  }
}