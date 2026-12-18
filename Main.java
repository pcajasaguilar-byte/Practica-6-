package Practica6;

public class Main {

    public static void main(String[] args) {
        VistaPractica06 vista = new VistaPractica06();
        ControladorPractica06 controlador = new ControladorPractica06(vista);
        controlador.ejecutar();
    }
}