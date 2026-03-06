package Expedientes;

import java.util.List;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;

public class Paciente {
    private String nombre;
    private String RFC;
    private LocalDate fechaNacimiento;
    private List<Consulta> consultas;
    public Paciente(String nombre, String RFC, LocalDate fechaNacimiento) {
        this.nombre = nombre;
        this.RFC = RFC;
        this.fechaNacimiento = fechaNacimiento;
        this.consultas = new ArrayList<Consulta>();
    }
    public void agregarConsulta(Consulta consultas) {
        this.consultas.add(consultas);
    }
    public int calcularEdad(LocalDate fechaActual) {
        return Period.between(fechaNacimiento, fechaActual).getYears();
    }
    public int obtenerEdad() {
        return calcularEdad(LocalDate.now());
    }
    public List<Consulta> getConsultas() {
        return consultas;
    }
    @Override
    public String toString() {
        return "Paciente{" +
                "paciente= " + nombre +
                ", RFC= " + RFC+
                ", Fecha de nacimiento: " + fechaNacimiento+
                ", Edad: " + obtenerEdad()+
                ", Consultas: " + consultas.size() +
                "}";
}
}
