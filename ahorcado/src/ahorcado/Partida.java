package ahorcado;

import java.util.Arrays;

public class Partida {
    private final String palabraSecreta;
    private final char[] progreso;

    public Partida(String palabraSecreta) {
        this.palabraSecreta = palabraSecreta.toUpperCase();
        this.progreso = new char[this.palabraSecreta.length()];
        Arrays.fill(this.progreso, '_');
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