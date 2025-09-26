package resol.ramirezo.model;

import resol.ramirezo.dto.PedidoDTO;
import java.time.LocalDate;

public class Pedido {
    
    public static String calcularEstado(PedidoDTO pedido) {
        LocalDate fechaEnvio = pedido.getFechaEnvio();
        LocalDate fechaEntrega = pedido.getFechaEntrega();
        
        if (fechaEnvio == null) {
            return "Pendiente";
        } else if (fechaEntrega == null) {
            return "Enviado";
        } else {
            return "Entregado";
        }
    }
    
    public static void validarPedido(PedidoDTO pedido) throws ReglaNegocioException {
        // Validar que fecha_pedido <= fecha_entrega
        if (pedido.getFechaPedido() != null && pedido.getFechaEntrega() != null) {
            if (pedido.getFechaPedido().isAfter(pedido.getFechaEntrega())) {
                throw new ReglaNegocioException("La fecha de pedido debe ser menor o igual a la fecha de entrega");
            }
        }
        
        // Validar que monto total > 0
        if (pedido.getMontoTotal() <= 0) {
            throw new ReglaNegocioException("El monto total debe ser mayor a 0");
        }
    }
    
    public static void cambiarEstado(PedidoDTO pedido, String nuevoEstado) throws ReglaNegocioException {
        String estadoActual = calcularEstado(pedido);
        
        // Validar transiciones de estado válidas
        switch (estadoActual) {
            case "Pendiente":
                if (!nuevoEstado.equals("Enviado")) {
                    throw new ReglaNegocioException("Desde 'Pendiente' solo se puede cambiar a 'Enviado'");
                }
                pedido.setFechaEnvio(LocalDate.now());
                break;
            case "Enviado":
                if (!nuevoEstado.equals("Entregado")) {
                    throw new ReglaNegocioException("Desde 'Enviado' solo se puede cambiar a 'Entregado'");
                }
                pedido.setFechaEntrega(LocalDate.now());
                break;
            case "Entregado":
                throw new ReglaNegocioException("No se puede cambiar el estado de un pedido ya entregado");
            default:
                throw new ReglaNegocioException("Estado inválido: " + estadoActual);
        }
        
        pedido.setEstado(nuevoEstado);
    }
    
    public static void validarFechasPedido(PedidoDTO pedido) throws ReglaNegocioException {
        LocalDate fechaPedido = pedido.getFechaPedido();
        LocalDate fechaEntrega = pedido.getFechaEntrega();
        LocalDate fechaEnvio = pedido.getFechaEnvio();
        
        // Validar que fecha_pedido <= fecha_entrega
        if (fechaPedido != null && fechaEntrega != null) {
            if (fechaPedido.isAfter(fechaEntrega)) {
                throw new ReglaNegocioException("La fecha de pedido debe ser menor o igual a la fecha de entrega");
            }
        }
        
        // Validar que fecha_envio <= fecha_entrega (si ambas están presentes)
        if (fechaEnvio != null && fechaEntrega != null) {
            if (fechaEnvio.isAfter(fechaEntrega)) {
                throw new ReglaNegocioException("La fecha de envío debe ser menor o igual a la fecha de entrega");
            }
        }
        
        // Validar que fecha_pedido <= fecha_envio (si ambas están presentes)
        if (fechaPedido != null && fechaEnvio != null) {
            if (fechaPedido.isAfter(fechaEnvio)) {
                throw new ReglaNegocioException("La fecha de pedido debe ser menor o igual a la fecha de envío");
            }
        }
    }
    
    public static boolean puedeCambiarEstado(PedidoDTO pedido, String nuevoEstado) {
        String estadoActual = calcularEstado(pedido);
        
        switch (estadoActual) {
            case "Pendiente":
                return "Enviado".equals(nuevoEstado);
            case "Enviado":
                return "Entregado".equals(nuevoEstado);
            case "Entregado":
                return false; // No se puede cambiar de entregado
            default:
                return false;
        }
    }
    
    public static int calcularDiasTranscurridos(PedidoDTO pedido) {
        LocalDate fechaPedido = pedido.getFechaPedido();
        if (fechaPedido == null) {
            return 0;
        }
        
        LocalDate fechaReferencia = pedido.getFechaEntrega() != null ? 
            pedido.getFechaEntrega() : 
            java.time.LocalDate.now();
            
        return (int) java.time.temporal.ChronoUnit.DAYS.between(fechaPedido, fechaReferencia);
    }
    
    public static boolean esPedidoUrgente(PedidoDTO pedido) {
        int diasTranscurridos = calcularDiasTranscurridos(pedido);
        return diasTranscurridos > 7; // Más de 7 días sin entregar
    }
    
    public static String obtenerPrioridadPedido(PedidoDTO pedido) {
        if (esPedidoUrgente(pedido)) {
            return "Alta";
        } else if (calcularDiasTranscurridos(pedido) > 3) {
            return "Media";
        } else {
            return "Baja";
        }
    }
}
