package Expedientes;

public class Padecimiento {
    private String nombrePadecimiento;


    public Padecimiento(String nombrePadecimiento) {
        this.nombrePadecimiento = nombrePadecimiento;
    }

    @Override
    public String toString() {
        return nombrePadecimiento;

    }
}