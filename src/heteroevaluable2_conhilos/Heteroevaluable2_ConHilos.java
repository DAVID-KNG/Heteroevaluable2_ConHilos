package heteroevaluable2_conhilos;

import java.util.Random;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Heteroevaluable2_ConHilos {

    public static final int N = 10;

    public static void main(String[] args) throws InterruptedException {

        int suma;
        int[][][] notas = new int[5][N][2];

        rellenar(notas);

        imprimir(notas);

        // Con una clase que extiende de Thread
        MediaModuloHilo[] hilos = new MediaModuloHilo[5];
        for (int modulo = 0; modulo < 5; modulo++) {
            hilos[modulo] = new MediaModuloHilo(modulo, notas, N);
            hilos[modulo].start();
        }

        System.out.println("Con Thread");
        for (int modulo = 0; modulo < 5; modulo++) {
            hilos[modulo].join();
            System.out.println("La nota media para el modulo " + modulo + " es " + hilos[modulo].MediaModulo());
        }

        // Implementando la interfaz Runnable 
        // Se podia haber usado la misma clase MediaModuloHilo, porque imlpementa
        // Runnable, pero he querido hacerlo con otra clase
        Thread[] threads = new Thread[5];
        for (int modulo = 0; modulo < 5; modulo++) {
            MediaModuloRunnable tarea = new MediaModuloRunnable(modulo, notas, N);
            threads[modulo] = new Thread(tarea);
            threads[modulo].start();
        }

        System.out.println("Con Runnable");
        for (int modulo = 0; modulo < 5; modulo++) {
            hilos[modulo].join();
            System.out.println("La nota media para el modulo " + modulo + " es " + hilos[modulo].MediaModulo());
        }

        // Utilizando un pool de hilos
        ThreadPoolExecutor executor = (ThreadPoolExecutor) Executors.newFixedThreadPool(5);
        final Future<?>[] futuros = new Future<?>[5];
        MediaModuloRunnable[] tareas = new MediaModuloRunnable[5];
        for (int modulo = 0; modulo < 5; modulo++) {
            tareas[modulo] = new MediaModuloRunnable(modulo, notas, N);
            futuros[modulo] = executor.submit(tareas[modulo]);
        }

        try {
            System.out.println("Con Pool de Hilos");
            for (int modulo = 0; modulo < 5; modulo++) {
                futuros[modulo].get();
            }
            for (int modulo = 0; modulo < 5; modulo++) {
                System.out.println("La nota media para el modulo " + modulo + " es " + tareas[modulo].MediaModulo());
            }
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }

    }

    public static void rellenar(int[][][] notas) {
        Random random = new Random();
        for (int modulo = 0; modulo < 5; modulo++) {
            for (int alumno = 0; alumno < N; alumno++) {
                for (int año = 0; año < 2; año++) {
                    notas[modulo][alumno][año] = random.nextInt(11);
                }
            }
        }
    }

    public static void imprimir(int [][][] notas) {
        for (int modulo = 0; modulo < 5; modulo++) {
            for (int alumno = 0; alumno < N; alumno++) {
                System.out.print(" "+notas[modulo][alumno][1]);
            }
            System.out.println("");
        }
    } 
}
