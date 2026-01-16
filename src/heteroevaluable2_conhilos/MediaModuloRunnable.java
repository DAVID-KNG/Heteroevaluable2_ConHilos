package heteroevaluable2_conhilos;

public class MediaModuloRunnable implements Runnable {

    private int modulo;
    private int[][][] notas;
    private int N;
    private int mediaModulo;

    public MediaModuloRunnable(int modulo, int[][][] notas, int N) {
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
