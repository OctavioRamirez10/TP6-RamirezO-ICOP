package resol.ramirezo.dto;

public class EmpleadoDTO {
    private int idEmpleado;
    private String nombreCompleto;
    private int antiguedad;
    private double bonificacionPorcentaje;
    private String localidad;

    public EmpleadoDTO() {}

    public EmpleadoDTO(int idEmpleado, String nombreCompleto, int antiguedad, double bonificacionPorcentaje, String localidad) {
        this.idEmpleado = idEmpleado;
        this.nombreCompleto = nombreCompleto;
        this.antiguedad = antiguedad;
        this.bonificacionPorcentaje = bonificacionPorcentaje;
        this.localidad = localidad;
    }

    public int getIdEmpleado() { return idEmpleado; }
    public void setIdEmpleado(int idEmpleado) { this.idEmpleado = idEmpleado; }
    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }
    public int getAntiguedad() { return antiguedad; }
    public void setAntiguedad(int antiguedad) { this.antiguedad = antiguedad; }
    public double getBonificacionPorcentaje() { return bonificacionPorcentaje; }
    public void setBonificacionPorcentaje(double bonificacionPorcentaje) { this.bonificacionPorcentaje = bonificacionPorcentaje; }
    public String getLocalidad() { return localidad; }
    public void setLocalidad(String localidad) { this.localidad = localidad; }

    @Override
    public String toString() {
        return "EmpleadoDTO{" +
                "idEmpleado=" + idEmpleado +
                ", nombreCompleto='" + nombreCompleto + '\'' +
                ", antiguedad=" + antiguedad +
                ", bonificacionPorcentaje=" + bonificacionPorcentaje +
                ", localidad='" + localidad + '\'' +
                '}';
    }
}
