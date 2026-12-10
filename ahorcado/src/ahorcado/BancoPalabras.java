package ahorcado;

import java.util.Random;

public class BancoPalabras {
    private static final String[] PALABRAS = {
        "PERRO", "GATO", "MAPACHE", "LIEBRE",
        "PELICANO", "MUERCIELAGO", "PUMA", "TIGRE"
    };
    private final Random random;

    public BancoPalabras() {
        this.random = new Random();
    }

    public String obtenerPalabraAleatoria() {
        int indice = random.nextInt(PALABRAS.length);
        return PALABRAS[indice];
    }
}