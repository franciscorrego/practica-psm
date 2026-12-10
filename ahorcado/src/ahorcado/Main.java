package ahorcado;

public class Main {
    public static void main(String[] args) {
        BancoPalabras banco = new BancoPalabras();
        String palabra = banco.obtenerPalabraAleatoria();
        Partida partida = new Partida(palabra);

        System.out.println("=== AHORCADO (v1.0) ===");
        System.out.println("Palabra seleccionada (" + partida.getLongitudPalabra() + " letras):");
        System.out.println(partida.getProgresoFormateado());
    }
}