package ahorcado;

import java.util.Arrays;

public class Partida {
    public static final int MAX_FALLOS = 6;

    private final String palabraSecreta;
    private final char[] progreso;
    private int fallos;

    public Partida(String palabraSecreta) {
        this.palabraSecreta = palabraSecreta.toUpperCase();
        this.progreso = new char[this.palabraSecreta.length()];
        Arrays.fill(this.progreso, '_');
        this.fallos = 0;
    }

    public boolean intentarLetra(char letra) {
        char letraMayus = Character.toUpperCase(letra);
        boolean acierto = false;
        for (int i = 0; i < palabraSecreta.length(); i++) {
            if (palabraSecreta.charAt(i) == letraMayus) {
                progreso[i] = letraMayus;
                acierto = true;
            }
        }
        if (!acierto) {
            fallos++;
        }
        return acierto;
    }

    public boolean estaGanada() {
        for (char c : progreso) {
            if (c == '_') {
                return false;
            }
        }
        return true;
    }

    public boolean estaPerdida() {
        return fallos >= MAX_FALLOS;
    }

    public int getFallos() {
        return fallos;
    }

    public int getIntentosRestantes() {
        return MAX_FALLOS - fallos;
    }

    public String getPalabraSecreta() {
        return palabraSecreta;
    }

    public String getProgresoFormateado() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < progreso.length; i++) {
            sb.append(progreso[i]);
            if (i < progreso.length - 1) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public int getLongitudPalabra() {
        return palabraSecreta.length();
    }
}