package ahorcado;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BancoPalabras banco = new BancoPalabras();
        String palabra = banco.obtenerPalabraAleatoria();
        Partida partida = new Partida(palabra);
        Scanner sc = new Scanner(System.in);

        System.out.println("=== AHORCADO (v1.0) ===");

        while (!partida.estaGanada() && !partida.estaPerdida()) {
            System.out.println();
            DibujoAhorcado.mostrar(partida.getFallos());
            System.out.println("Palabra: " + partida.getProgresoFormateado());
            System.out.println("Fallos: " + partida.getFallos() + "/" + Partida.MAX_FALLOS
                    + " (intentos restantes: " + partida.getIntentosRestantes() + ")");

            char letra = leerLetra(sc);

            if (partida.intentarLetra(letra)) {
                System.out.println("¡Acertaste! La letra '" + letra + "' está en la palabra.");
            } else {
                System.out.println("Fallaste: la letra '" + letra + "' no está en la palabra.");
            }
        }

        System.out.println();
        if (partida.estaGanada()) {
            System.out.println("¡VICTORIA! Has adivinado la palabra: " + partida.getPalabraSecreta()
                    + " (fallos cometidos: " + partida.getFallos() + "/" + Partida.MAX_FALLOS + ").");
        } else if (partida.estaPerdida()) {
            DibujoAhorcado.mostrar(partida.getFallos());
            System.out.println("DERROTA. Has agotado los " + Partida.MAX_FALLOS + " intentos.");
            System.out.println("La palabra secreta era: " + partida.getPalabraSecreta());
        }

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