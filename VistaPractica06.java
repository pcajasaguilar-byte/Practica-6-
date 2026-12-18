package Practica6;

import java.util.Locale;

public class VistaPractica06 {

    public void imprimirDocente(Docente docente) {
        double[][] notas = docente.getNotas();
        double[] promedios = docente.getPromedios100();
        EstadoEstudiante[] estados = docente.getEstados();

        System.out.println("==========================================================================================");
        System.out.println("DOCENTE " + docente.getNumeroDocente());
        System.out.println("==========================================================================================");
        System.out.printf(Locale.US, "%-14s %-7s %-7s %-7s %-7s %-10s %-10s%n",
                "ESTUDIANTE", "NOTA1", "NOTA2", "NOTA9", "NOTA10", "PROMEDIO", "ESTADO");

        for (int est = 0; est < Docente.NUM_ESTUDIANTES; est++) {
            System.out.printf(Locale.US, "%-14s %-7.1f %-7.1f %-7.1f %-7.1f %-10.1f %-10s%n",
                    "estudiante" + (est + 1),
                    notas[est][0],
                    notas[est][1],
                    notas[est][8],
                    notas[est][9],
                    promedios[est],
                    estados[est].name());
        }

        System.out.println("------------------------------------------------------------------------------------------");
        System.out.printf(Locale.US, "Promedio total: %.1f/100%n", docente.getPromedioTotal100());
        System.out.printf(Locale.US, "%% de Aprobados:  %.1f%%%n", docente.getPorcentajeAprobados());
        System.out.printf(Locale.US, "%% de Suspensos:  %.1f%%%n", docente.getPorcentajeSuspensos());
        System.out.printf(Locale.US, "%% de Reprobados: %.1f%%%n%n", docente.getPorcentajeReprobados());
    }

    public void imprimirResumen(Docente[] docentes) {
        int total = docentes.length;
        double sumaProm = 0.0;
        double sumaApr = 0.0;
        double sumaSusp = 0.0;
        double sumaRep = 0.0;

        for (Docente d : docentes) {
            sumaProm += d.getPromedioTotal100();
            sumaApr += d.getPorcentajeAprobados();
            sumaSusp += d.getPorcentajeSuspensos();
            sumaRep += d.getPorcentajeReprobados();
        }

        System.out.println("******************************************************************************************");
        System.out.println("RESUMEN GENERAL DEL CURSO");
        System.out.printf(Locale.US, "Promedio general:      %.1f/100%n", sumaProm / total);
        System.out.printf(Locale.US, "%% promedio Aprobados:  %.1f%%%n", sumaApr / total);
        System.out.printf(Locale.US, "%% promedio Suspensos:  %.1f%%%n", sumaSusp / total);
        System.out.printf(Locale.US, "%% promedio Reprobados: %.1f%%%n", sumaRep / total);
    }
}