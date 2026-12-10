package ahorcado;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BancoPalabras banco = new BancoPalabras();
        String palabra = banco.obtenerPalabraAleatoria();
        Partida partida = new Partida(palabra);
        Scanner sc = new Scanner(System.in);

        System.out.println("===AHORCADO (v1.0) ===");

        while (!partida.estaGanada()) {
            System.out.println("\nPalabra: " + partida.getProgresoFormateado());
            char letra = leerLetra(sc);

            if (partida.intentarLetra(letra)) {
                System.out.println("¡Acertaste! La letra '" + letra + "' está en la palabra.");
            } else {
                System.out.println("Fallaste: la letra '" + letra + "' no está en la palabra.");
            }
        }

        System.out.println("\n¡Palabra adivinada!: " + partida.getProgresoFormateado());
        sc.close();
    }

    private static char leerLetra(Scanner sc) {
        while (true) {
            System.out.print("Introduce una letra: ");
            String entrada = sc.nextLine().trim();
            if (entrada.length() == 1 && Character.isLetter(entrada.charAt(0))) {
                return Character.toUpperCase(entrada.charAt(0));
            }
            System.out.println("Entrada no válida. Introduce exactamente una letra.");
        }
    }
}