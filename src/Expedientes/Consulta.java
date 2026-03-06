package Expedientes;

import java.util.List;

import java.time.LocalDate;

public class Consulta {
    private LocalDate fecha;
    private List<Sintoma> sintomas;
    private List<Padecimiento> diagnostico;
    private List<Medicamento> receta;

    public Consulta(LocalDate fecha, List<Sintoma> sintomas, List<Padecimiento> diagnostico, List<Medicamento> receta) {
        this.fecha = fecha;
        this.sintomas = sintomas;
        this.diagnostico = diagnostico;
        this.receta = receta;

    }

    @Override
    public String toString() {
        return "Consulta{" +
                "Fecha de consulta= " + fecha +
                ", Sintomas= " + sintomas +
                ", Diagnostico: " + diagnostico +
                ", Receta: " + receta +
                "}";
    }
}