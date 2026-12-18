package Practica6;
public enum EstadoEstudiante {
    APROBADO(1),
    SUSPENSO(2),
    REPROBADO(3);

    private final int codigo;

    EstadoEstudiante(int codigo) {
        this.codigo = codigo;
    }

    public int getCodigo() {
        return codigo;
    }

    public static EstadoEstudiante desdePromedio100(double promedio100) {
        if (promedio100 >= 70.0) {
            return APROBADO;
        } else if (promedio100 >= 65.0) {
            return SUSPENSO;
        } else {
            return REPROBADO;
        }
    }
}