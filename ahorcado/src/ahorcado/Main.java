package ahorcado;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            System.out.println("\n=== MENU PRINCIPAL - AHORCADO ===");
            System.out.println("1. Contra el sistema (v1.0)");
            System.out.println("2. Dos jugadores (v1.1)");
            System.out.println("0. Salir");
            System.out.print("Elige una opcion: ");
            String opcion = sc.nextLine().trim();

            switch (opcion) {
                case "1":
                    jugarContraSistema(sc);
                    break;
                case "2":
                    jugarDosJugadores(sc);
                    break;
                case "0":
                    salir = true;
                    System.out.println("Hasta luego.");
                    break;
                default:
                    System.out.println("Opcion no valida. Introduce 1, 2 o 0.");
            }
        }

        sc.close();
    }

    private static void jugarContraSistema(Scanner sc) {
        BancoPalabras banco = new BancoPalabras();
        String palabra = banco.obtenerPalabraAleatoria();
        jugarRonda(sc, palabra, "=== AHORCADO (v1.0) ===", "Jugador");
    }

    private static void jugarDosJugadores(Scanner sc) {
        System.out.println("\n=== MODO DOS JUGADORES - MEJOR DE " + Marcador.MAX_PARTIDAS + " (v1.1) ===");
        System.out.print("Nombre del Jugador 1: ");
        String j1 = leerNombre(sc, "Jugador 1");
        System.out.print("Nombre del Jugador 2: ");
        String j2 = leerNombre(sc, "Jugador 2");

        Marcador marcador = new Marcador(j1, j2);
        int numPartida = 1;

        while (!marcador.hayGanadorDefinitivo()) {
            boolean j1EsAdivinador = (numPartida % 2 == 0);
            String proponente = j1EsAdivinador ? j2 : j1;
            String adivinador = j1EsAdivinador ? j1 : j2;

            System.out.println("\n--- Partida " + numPartida + " de " + Marcador.MAX_PARTIDAS + " ---");
            System.out.println("Marcador actual -> " + marcador.getResumen());
            System.out.println("Propone la palabra: " + proponente);
            System.out.println("Adivina: " + adivinador);

            String palabra = leerPalabraSecreta(sc, proponente);
            limpiarPantalla();

            System.out.println("Turno de " + adivinador + ". ¡La palabra ya esta lista!");
            boolean adivinadorGano = jugarRonda(
                    sc, palabra, "=== PARTIDA " + numPartida + " (2 JUGADORES) ===", adivinador);

            boolean ganoJ1 = (adivinadorGano == j1EsAdivinador);
            String ganadorRonda = ganoJ1 ? j1 : j2;
            marcador.registrarVictoria(ganoJ1);

            System.out.println("Punto para: " + ganadorRonda);
            System.out.println("Marcador actualizado -> " + marcador.getResumen());

            if (!marcador.hayGanadorDefinitivo()) {
                System.out.print("\nPulsa Enter para pasar a la siguiente partida...");
                sc.nextLine();
            }
            numPartida++;
        }

        System.out.println("\n==========================================");
        System.out.println("FIN DE LA COMPETICION AL MEJOR DE " + Marcador.MAX_PARTIDAS);
        System.out.println("Resultado final -> " + marcador.getResumen());
        System.out.println("¡GANADOR FINAL: " + marcador.obtenerGanador() + "!");
        System.out.println("==========================================");
    }
    
    private static boolean jugarRonda(Scanner sc, String palabraSecreta, String titulo, String adivinador) {
        Partida partida = new Partida(palabraSecreta);
        System.out.println("\n" + titulo);

        while (!partida.estaGanada() && !partida.estaPerdida()) {
            System.out.println();
            DibujoAhorcado.mostrar(partida.getFallos());
            System.out.println("Palabra: " + partida.getProgresoFormateado());
            System.out.println("Fallos: " + partida.getFallos() + "/" + Partida.MAX_FALLOS
                    + " (intentos restantes: " + partida.getIntentosRestantes() + ")");
            if (!partida.getLetrasIntentadasFormateadas().isEmpty()) {
                System.out.println("Letras probadas: " + partida.getLetrasIntentadasFormateadas());
            }

            char letra = leerLetra(sc);

            if (partida.yaIntentada(letra)) {
                System.out.println("Ya probaste la letra '" + letra + "'. No consume intento.");
                continue;
            }

            if (partida.intentarLetra(letra)) {
                System.out.println("¡Acertaste! La letra '" + letra + "' está en la palabra.");
            } else {
                System.out.println("Fallaste: la letra '" + letra + "' no está en la palabra.");
            }
        }

        System.out.println();
        if (partida.estaGanada()) {
            System.out.println("¡VICTORIA de " + adivinador + "! Has adivinado la palabra: "
                    + partida.getPalabraSecreta()
                    + " (fallos cometidos: " + partida.getFallos() + "/" + Partida.MAX_FALLOS + ").");
            return true;
        } else {
            DibujoAhorcado.mostrar(partida.getFallos());
            System.out.println("DERROTA de " + adivinador + ". Has agotado los "
                    + Partida.MAX_FALLOS + " intentos.");
            System.out.println("La palabra secreta era: " + partida.getPalabraSecreta());
            return false;
        }
    }

    private static String leerNombre(Scanner sc, String defecto) {
        String nombre = sc.nextLine().trim();
        return nombre.isEmpty() ? defecto : nombre;
    }

    private static String leerPalabraSecreta(Scanner sc, String proponente) {
        while (true) {
            System.out.print(proponente + ", introduce la palabra secreta (sin que mire tu rival): ");
            String entrada = sc.nextLine().trim().toUpperCase();
            if (esPalabraValida(entrada)) {
                return entrada;
            }
            System.out.println("Palabra no válida. Usa al menos 2 letras (solo A-Z o Ñ, sin tildes ni espacios).");
        }
    }

    private static boolean esPalabraValida(String palabra) {
        if (palabra.length() < 2) {
            return false;
        }
        for (int i = 0; i < palabra.length(); i++) {
            char c = palabra.charAt(i);
            if (!((c >= 'A' && c <= 'Z') || c == 'Ñ')) {
                return false;
            }
        }
        return true;
    }

    private static void limpiarPantalla() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
        System.out.println("--------------------------------------------");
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