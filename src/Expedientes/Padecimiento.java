package Expedientes;

public class Padecimiento {
    private String nombrePadecimiento;
    private String gravedad;

    public Padecimiento(String nombrePadecimiento, String gravedad) {

        this.nombrePadecimiento = nombrePadecimiento;
        this.gravedad = gravedad;
    }

    public String getNombrePadecimiento(){
    return nombrePadecimiento;
}
 public void setNombrePadecimiento(String nombrePadecimiento) {
        this.nombrePadecimiento = nombrePadecimiento;
    }
    public void setGravedad(String gravedad) {
            this.gravedad = gravedad;
    }
    public String getgravedad(){
return gravedad;
}
    @Override
    public String toString() {
        return nombrePadecimiento+ " (Gravedad: " + gravedad + ")";


    }
}
