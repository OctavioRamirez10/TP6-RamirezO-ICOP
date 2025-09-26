package resol.ramirezo.view;

import java.util.List;
import java.util.Scanner;
import resol.ramirezo.dto.EmpleadoDTO;

public class EmpleadoView {
    private final Scanner sc = new Scanner(System.in);

    public int mostrarMenu() {
        System.out.println("===== MENÚ EMPLEADOS =====");
        System.out.println("1. Listar empleados");
        System.out.println("2. Agregar empleado");
        System.out.println("3. Actualizar empleado");
        System.out.println("4. Eliminar empleado");
        System.out.println("0. Volver al menú principal");
        System.out.print("Seleccione una opción: ");
        try { 
            return Integer.parseInt(sc.nextLine().trim()); 
        } catch (Exception e) { 
            return -1; 
        }
    }

    public EmpleadoDTO pedirDatosEmpleado() {
        EmpleadoDTO e = new EmpleadoDTO();
        System.out.print("Nombre completo: "); 
        e.setNombreCompleto(sc.nextLine());
        
        System.out.print("Antigüedad (años): "); 
        try { 
            e.setAntiguedad(Integer.parseInt(sc.nextLine().trim())); 
        } catch (Exception ex) { 
            e.setAntiguedad(0); 
        }
        
        System.out.print("Bonificación (%): "); 
        try { 
            e.setBonificacionPorcentaje(Double.parseDouble(sc.nextLine().trim())); 
        } catch (Exception ex) { 
            e.setBonificacionPorcentaje(0.0); 
        }
        
        System.out.print("Localidad: "); 
        e.setLocalidad(sc.nextLine());
        
        return e;
    }

    public void mostrarEmpleados(List<EmpleadoDTO> empleados) {
        System.out.println("--- Empleados ---");
        if (empleados.isEmpty()) {
            System.out.println("No hay empleados registrados.");
        } else {
            for (EmpleadoDTO e : empleados) {
                System.out.println("ID: " + e.getIdEmpleado() + 
                                 " | Nombre: " + e.getNombreCompleto() + 
                                 " | Antigüedad: " + e.getAntiguedad() + " años" +
                                 " | Bonificación: " + e.getBonificacionPorcentaje() + "%" +
                                 " | Localidad: " + e.getLocalidad());
            }
        }
    }

    public int pedirId() {
        System.out.print("Id del empleado: ");
        try { 
            return Integer.parseInt(sc.nextLine().trim()); 
        } catch (Exception e) { 
            return -1; 
        }
    }

    public void mostrarMensaje(String msg) { 
        System.out.println(msg); 
    }
}
