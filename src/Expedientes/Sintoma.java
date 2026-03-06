package Expedientes;

public class Sintoma {
    private String nombreSintoma;
    private String valor;

    public Sintoma(String nombreSintoma, String valor) {
        this.nombreSintoma = nombreSintoma;
        this.valor = valor;
    }

    @Override
    public String toString() {
        return nombreSintoma + " (" + valor + ")";
    }
}
