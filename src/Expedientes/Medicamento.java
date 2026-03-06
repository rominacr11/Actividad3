package Expedientes;

public class Medicamento {
    private String nombre;
    private String dosis;
    private String frecuencia;

    public Medicamento(String nombre, String dosis, String frecuencia) {
        this.nombre = nombre;
        this.dosis = dosis;
        this.frecuencia = frecuencia;
    }

    @Override
    public String toString() {
        return nombre + " (" + dosis + ", " + frecuencia + ")";
    }
}


