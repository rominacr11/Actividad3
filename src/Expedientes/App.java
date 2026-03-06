package Expedientes;

import java.time.LocalDate;
import java.util.Arrays;

    class Main {
         static void main(String[] args) {
            Paciente paciente = new Paciente("Juan Pérez", "JUAP890123ABC", LocalDate.of(1990, 1, 23));

            Sintoma s1 = new Sintoma("Fiebre", "38°C");

            Padecimiento p1 = new Padecimiento("Gripe");

            Medicamento m1 = new Medicamento("Paracetamol", "500mg", "Cada 8 horas");

            Consulta consulta1 = new Consulta(
                    LocalDate.of(2026, 3, 5),
                    Arrays.asList(s1),
                    Arrays.asList(p1),
                    Arrays.asList(m1)
            );
            paciente.agregarConsulta(consulta1);

            System.out.println(paciente);
            System.out.println("\n=== Consultas ===");
            for (Consulta c : paciente.getConsultas()) {
                System.out.println(c);
                System.out.println("-------------------");
            }
        }
    }

