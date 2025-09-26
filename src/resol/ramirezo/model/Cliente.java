package resol.ramirezo.model;

import resol.ramirezo.dto.ClienteDTO;
import java.time.LocalDate;

public class Cliente {
    
    public static void validarCliente(ClienteDTO cliente) throws ReglaNegocioException {
        // Validaciones de campos obligatorios
        if (cliente.getNombreCompleto() == null || cliente.getNombreCompleto().trim().isEmpty()) {
            throw new ReglaNegocioException("El nombre completo es obligatorio");
        }
        
        if (cliente.getNombreEmpresa() == null || cliente.getNombreEmpresa().trim().isEmpty()) {
            throw new ReglaNegocioException("El nombre de empresa es obligatorio");
        }
        
        if (cliente.getTipoEmpresa() == null || cliente.getTipoEmpresa().trim().isEmpty()) {
            throw new ReglaNegocioException("El tipo de empresa es obligatorio");
        }
        
        if (cliente.getLocalidad() == null || cliente.getLocalidad().trim().isEmpty()) {
            throw new ReglaNegocioException("La localidad es obligatoria");
        }
        
        // Validaciones de formato
        if (cliente.getNombreCompleto().length() < 2) {
            throw new ReglaNegocioException("El nombre completo debe tener al menos 2 caracteres");
        }
        
        if (cliente.getNombreEmpresa().length() < 2) {
            throw new ReglaNegocioException("El nombre de empresa debe tener al menos 2 caracteres");
        }
    }
    
    public static void validarFechaAlta(LocalDate fechaAlta) throws ReglaNegocioException {
        if (fechaAlta != null && fechaAlta.isAfter(LocalDate.now())) {
            throw new ReglaNegocioException("La fecha de alta no puede ser futura a la actual");
        }
    }
    
    public static boolean esClienteActivo(ClienteDTO cliente) {
        // En una implementación real con BD, aquí se verificaría
        // si el cliente está activo según alguna lógica de negocio
        return cliente != null && cliente.getIdCliente() != null;
    }
    
    public static String generarIdCliente(String nombreEmpresa) {
        // Genera un ID único basado en el nombre de la empresa
        String prefijo = nombreEmpresa.substring(0, Math.min(3, nombreEmpresa.length())).toUpperCase();
        return prefijo + System.currentTimeMillis() % 10000;
    }
}
