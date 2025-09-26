package resol.ramirezo.dto;

public class ClienteDTO {
    private String idCliente;
    private String nombreCompleto;
    private String nombreEmpresa;
    private String tipoEmpresa;
    private String localidad;

    public ClienteDTO() {}

    public ClienteDTO(String idCliente, String nombreCompleto, String nombreEmpresa, String tipoEmpresa, String localidad) {
        this.idCliente = idCliente;
        this.nombreCompleto = nombreCompleto;
        this.nombreEmpresa = nombreEmpresa;
        this.tipoEmpresa = tipoEmpresa;
        this.localidad = localidad;
    }

    public String getIdCliente() { return idCliente; }
    public void setIdCliente(String idCliente) { this.idCliente = idCliente; }
    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }
    public String getNombreEmpresa() { return nombreEmpresa; }
    public void setNombreEmpresa(String nombreEmpresa) { this.nombreEmpresa = nombreEmpresa; }
    public String getTipoEmpresa() { return tipoEmpresa; }
    public void setTipoEmpresa(String tipoEmpresa) { this.tipoEmpresa = tipoEmpresa; }
    public String getLocalidad() { return localidad; }
    public void setLocalidad(String localidad) { this.localidad = localidad; }

    @Override
    public String toString() {
        return "ClienteDTO{" +
                "idCliente=" + idCliente +
                ", nombreCompleto='" + nombreCompleto + '\'' +
                ", nombreEmpresa='" + nombreEmpresa + '\'' +
                ", tipoEmpresa='" + tipoEmpresa + '\'' +
                ", localidad='" + localidad + '\'' +
                '}';
    }
}
