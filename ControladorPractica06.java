package Practica6;

public class ControladorPractica06 {

    public static final int NUM_DOCENTES = 5;

    private final VistaPractica06 vista;

    public ControladorPractica06(VistaPractica06 vista) {
        this.vista = vista;
    }

    public void ejecutar() {
        Docente[] docentes = new Docente[NUM_DOCENTES];

        for (int i = 0; i < NUM_DOCENTES; i++) {
            docentes[i] = new Docente(i + 1);
            docentes[i].start();
        }

        for (int i = 0; i < NUM_DOCENTES; i++) {
            try {
                docentes[i].join();
                vista.imprimirDocente(docentes[i]);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Interrumpido esperando a DOCENTE " + (i + 1));
            }
        }

        vista.imprimirResumen(docentes);
    }
}