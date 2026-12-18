package Practica6;

import java.util.concurrent.ThreadLocalRandom;

public class Docente extends Thread {

    public static final int NUM_ESTUDIANTES = 30;
    public static final int NUM_NOTAS = 10;

    private final int numeroDocente;
    private final double[][] notas = new double[NUM_ESTUDIANTES][NUM_NOTAS];
    private final double[] promedios100 = new double[NUM_ESTUDIANTES];
    private final EstadoEstudiante[] estados = new EstadoEstudiante[NUM_ESTUDIANTES];

    private double promedioTotal100;
    private double porcentajeAprobados;
    private double porcentajeSuspensos;
    private double porcentajeReprobados;

    public Docente(int numeroDocente) {
        super("DOCENTE " + numeroDocente);
        this.numeroDocente = numeroDocente;
    }

    @Override
    public void run() {
        ThreadLocalRandom random = ThreadLocalRandom.current();

        int aprobados = 0;
        int suspensos = 0;
        int reprobados = 0;
        double sumaPromedios100 = 0.0;

        for (int est = 0; est < NUM_ESTUDIANTES; est++) {
            double sumaNotas = 0.0;

            for (int n = 0; n < NUM_NOTAS; n++) {
                double nota = redondear(random.nextDouble(0.0, 10.01));

                while (nota <= 2.0) {
                    nota = redondear(random.nextDouble(2.1, 10.01));
                }

                notas[est][n] = nota;
                sumaNotas += nota;
            }

            double promedio100 = redondear((sumaNotas / NUM_NOTAS) * 10.0);
            promedios100[est] = promedio100;
            estados[est] = EstadoEstudiante.desdePromedio100(promedio100);
            sumaPromedios100 += promedio100;

            switch (estados[est]) {
                case APROBADO -> aprobados++;
                case SUSPENSO -> suspensos++;
                case REPROBADO -> reprobados++;
            }
        }

        this.promedioTotal100 = redondear(sumaPromedios100 / NUM_ESTUDIANTES);
        this.porcentajeAprobados = (aprobados * 100.0) / NUM_ESTUDIANTES;
        this.porcentajeSuspensos = (suspensos * 100.0) / NUM_ESTUDIANTES;
        this.porcentajeReprobados = (reprobados * 100.0) / NUM_ESTUDIANTES;
    }

    private double redondear(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }

    public int getNumeroDocente() {
        return numeroDocente;
    }

    public double[][] getNotas() {
        return notas;
    }

    public double[] getPromedios100() {
        return promedios100;
    }

    public EstadoEstudiante[] getEstados() {
        return estados;
    }

    public double getPromedioTotal100() {
        return promedioTotal100;
    }

    public double getPorcentajeAprobados() {
        return porcentajeAprobados;
    }

    public double getPorcentajeSuspensos() {
        return porcentajeSuspensos;
    }

    public double getPorcentajeReprobados() {
        return porcentajeReprobados;
    }
}