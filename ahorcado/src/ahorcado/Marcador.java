package ahorcado;

public class Marcador {
    public static final int MAX_PARTIDAS = 5;
    public static final int VICTORIAS_OBJETIVO = 3;

    private final String jugador1;
    private final String jugador2;
    private int victoriasJ1;
    private int victoriasJ2;
    private int partidasJugadas;

    public Marcador(String jugador1, String jugador2) {
        this.jugador1 = jugador1;
        this.jugador2 = jugador2;
        this.victoriasJ1 = 0;
        this.victoriasJ2 = 0;
        this.partidasJugadas = 0;
    }

    public void registrarVictoria(boolean ganoJugador1) {
        if (ganoJugador1) {
            victoriasJ1++;
        } else {
            victoriasJ2++;
        }
        partidasJugadas++;
    }

    public boolean hayGanadorDefinitivo() {
        return victoriasJ1 >= VICTORIAS_OBJETIVO
                || victoriasJ2 >= VICTORIAS_OBJETIVO
                || partidasJugadas >= MAX_PARTIDAS;
    }

    public String obtenerGanador() {
        if (victoriasJ1 > victoriasJ2) {
            return jugador1;
        }
        if (victoriasJ2 > victoriasJ1) {
            return jugador2;
        }
        return null;
    }

    public int getVictoriasJ1() {
        return victoriasJ1;
    }

    public int getVictoriasJ2() {
        return victoriasJ2;
    }

    public int getPartidasJugadas() {
        return partidasJugadas;
    }

    public String getResumen() {
        return jugador1 + ": " + victoriasJ1 + " | " + jugador2 + ": " + victoriasJ2
                + " (Partidas: " + partidasJugadas + "/" + MAX_PARTIDAS + ")";
    }
}