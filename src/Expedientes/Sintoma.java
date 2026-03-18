package Expedientes;

public class Sintoma {
    private String nombreSintoma;
    private String valor;

    public Sintoma(String nombreSintoma, String valor) {
        this.nombreSintoma = nombreSintoma;
        this.valor = valor;
    }

    public String getNombreSintoma() {
        return nombreSintoma;
    }

    public void setNombreSintoma(String nombreSintoma) {
        this.nombreSintoma = nombreSintoma;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    @Override
    public String toString() {
        return nombreSintoma + " (" + valor + ")";
    }
}
