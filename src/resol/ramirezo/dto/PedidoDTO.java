package resol.ramirezo.dto;

import java.time.LocalDate;
import java.util.List;

public class PedidoDTO {
    // Datos del pedido
    private int idPedido;
    private LocalDate fechaPedido;
    private LocalDate fechaEntrega;
    private LocalDate fechaEnvio;
    private String estado;
    private double montoTotal;

    // Cliente asociado (campos reducidos)
    private String clienteNombreCompleto;
    private String clienteNombreEmpresa;
    private String clienteTipoEmpresa;
    private String clienteLocalidad;

    // Empleado asociado (campos reducidos)
    private String empleadoNombreCompleto;
    private String empleadoCargo;

    // Detalle: lista reducida con nombre producto y subtotal
    public static class ItemDetalle {
        public String nombreProducto;
        public double subtotal;

        public ItemDetalle() {}
        public ItemDetalle(String nombreProducto, double subtotal) {
            this.nombreProducto = nombreProducto;
            this.subtotal = subtotal;
        }

        @Override
        public String toString() {
            return nombreProducto + " - $" + subtotal;
        }
    }

    private List<ItemDetalle> detalle;

    public PedidoDTO() {}

    // getters y setters
    public int getIdPedido() { return idPedido; }
    public void setIdPedido(int idPedido) { this.idPedido = idPedido; }
    public LocalDate getFechaPedido() { return fechaPedido; }
    public void setFechaPedido(LocalDate fechaPedido) { this.fechaPedido = fechaPedido; }
    public LocalDate getFechaEntrega() { return fechaEntrega; }
    public void setFechaEntrega(LocalDate fechaEntrega) { this.fechaEntrega = fechaEntrega; }
    public LocalDate getFechaEnvio() { return fechaEnvio; }
    public void setFechaEnvio(LocalDate fechaEnvio) { this.fechaEnvio = fechaEnvio; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public double getMontoTotal() { return montoTotal; }
    public void setMontoTotal(double montoTotal) { this.montoTotal = montoTotal; }
    public String getClienteNombreCompleto() { return clienteNombreCompleto; }
    public void setClienteNombreCompleto(String clienteNombreCompleto) { this.clienteNombreCompleto = clienteNombreCompleto; }
    public String getClienteNombreEmpresa() { return clienteNombreEmpresa; }
    public void setClienteNombreEmpresa(String clienteNombreEmpresa) { this.clienteNombreEmpresa = clienteNombreEmpresa; }
    public String getClienteTipoEmpresa() { return clienteTipoEmpresa; }
    public void setClienteTipoEmpresa(String clienteTipoEmpresa) { this.clienteTipoEmpresa = clienteTipoEmpresa; }
    public String getClienteLocalidad() { return clienteLocalidad; }
    public void setClienteLocalidad(String clienteLocalidad) { this.clienteLocalidad = clienteLocalidad; }
    public String getEmpleadoNombreCompleto() { return empleadoNombreCompleto; }
    public void setEmpleadoNombreCompleto(String empleadoNombreCompleto) { this.empleadoNombreCompleto = empleadoNombreCompleto; }
    public String getEmpleadoCargo() { return empleadoCargo; }
    public void setEmpleadoCargo(String empleadoCargo) { this.empleadoCargo = empleadoCargo; }
    public List<ItemDetalle> getDetalle() { return detalle; }
    public void setDetalle(List<ItemDetalle> detalle) { this.detalle = detalle; }

    @Override
    public String toString() {
        return "PedidoDTO{" +
                "idPedido=" + idPedido +
                ", fechaPedido=" + fechaPedido +
                ", fechaEntrega=" + fechaEntrega +
                ", fechaEnvio=" + fechaEnvio +
                ", estado='" + estado + '\'' +
                ", montoTotal=" + montoTotal +
                ", cliente=('" + clienteNombreCompleto + "', '" + clienteNombreEmpresa + "')" +
                ", empleado=('" + empleadoNombreCompleto + "', '" + empleadoCargo + "')" +
                ", detalle=" + detalle +
                '}';
    }
}
