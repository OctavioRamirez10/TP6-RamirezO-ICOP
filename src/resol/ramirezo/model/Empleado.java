package resol.ramirezo.model;

import resol.ramirezo.dto.EmpleadoDTO;
import java.time.LocalDate;

public class Empleado {
    
    public static void validarEmpleado(EmpleadoDTO empleado) throws ReglaNegocioException {
        // Validaciones de campos obligatorios
        if (empleado.getNombreCompleto() == null || empleado.getNombreCompleto().trim().isEmpty()) {
            throw new ReglaNegocioException("El nombre completo es obligatorio");
        }
        
        if (empleado.getLocalidad() == null || empleado.getLocalidad().trim().isEmpty()) {
            throw new ReglaNegocioException("La localidad es obligatoria");
        }
        
        // Validaciones de formato
        if (empleado.getNombreCompleto().length() < 2) {
            throw new ReglaNegocioException("El nombre completo debe tener al menos 2 caracteres");
        }
        
        // Validaciones de rangos
        if (empleado.getAntiguedad() < 0) {
            throw new ReglaNegocioException("La antigüedad no puede ser negativa");
        }
        
        if (empleado.getAntiguedad() > 50) {
            throw new ReglaNegocioException("La antigüedad no puede ser mayor a 50 años");
        }
        
        if (empleado.getBonificacionPorcentaje() < 0) {
            throw new ReglaNegocioException("La bonificación no puede ser negativa");
        }
        
        if (empleado.getBonificacionPorcentaje() > 100) {
            throw new ReglaNegocioException("La bonificación no puede ser mayor al 100%");
        }
    }
    
    public static double calcularBonificacionMensual(EmpleadoDTO empleado, double salarioBase) {
        return salarioBase * (empleado.getBonificacionPorcentaje() / 100.0);
    }
    
    public static boolean esEmpleadoSenior(EmpleadoDTO empleado) {
        return empleado.getAntiguedad() >= 10;
    }
    
    public static boolean esEmpleadoJunior(EmpleadoDTO empleado) {
        return empleado.getAntiguedad() < 3;
    }
    
    public static String obtenerCategoriaEmpleado(EmpleadoDTO empleado) {
        if (esEmpleadoSenior(empleado)) {
            return "Senior";
        } else if (esEmpleadoJunior(empleado)) {
            return "Junior";
        } else {
            return "Semi-Senior";
        }
    }
    
    public static void validarFechaContratacion(LocalDate fechaContratacion) throws ReglaNegocioException {
        if (fechaContratacion != null && fechaContratacion.isAfter(LocalDate.now())) {
            throw new ReglaNegocioException("La fecha de contratación no puede ser futura");
        }
    }
}
