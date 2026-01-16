package heteroevaluable2_conhilos;

import java.util.Random;

public class MediaModuloHilo extends Thread {

    private int modulo;
    private int[][][] notas;
    private int N;
    private float mediaModulo;

    public MediaModuloHilo(int modulo, int[][][] notas, int N) {
        this.modulo = modulo;
        this.notas = notas;
        this.N = N;
    }

    @Override
    public void run() {
        mediaModulo = 0;
        for (int alumno = 0; alumno < N; alumno++) {
            mediaModulo += notas[modulo][alumno][1];
        }
    }

    public float MediaModulo() {
        return this.mediaModulo;
    }
}
