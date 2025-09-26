package resol.ramirezo.controller;

import resol.ramirezo.dao.EmpleadoDAO;
import resol.ramirezo.dao.InMemoryEmpleadoDAO;
import resol.ramirezo.dto.EmpleadoDTO;
import resol.ramirezo.model.Empleado;
import resol.ramirezo.model.ReglaNegocioException;
import resol.ramirezo.view.EmpleadoView;

import java.sql.SQLException;

public class EmpleadoController {
    private final EmpleadoDAO dao = new InMemoryEmpleadoDAO();
    private final EmpleadoView view = new EmpleadoView();

    public void start() {
        while (true) {
            int opt = view.mostrarMenu();
            try {
                switch (opt) {
                    case 1 -> view.mostrarEmpleados(dao.listarEmpleados());
                    case 2 -> {
                        EmpleadoDTO e = view.pedirDatosEmpleado();
                        Empleado.validarEmpleado(e);
                        dao.crearEmpleado(e);
                        view.mostrarMensaje("Empleado creado con id: " + e.getIdEmpleado());
                    }
                    case 3 -> {
                        int id = view.pedirId();
                        EmpleadoDTO exist = dao.obtenerEmpleado(id);
                        if (exist == null) { 
                            view.mostrarMensaje("Empleado no encontrado"); 
                            break; 
                        }
                        EmpleadoDTO updated = view.pedirDatosEmpleado();
                        updated.setIdEmpleado(id);
                        Empleado.validarEmpleado(updated);
                        dao.actualizarEmpleado(updated);
                        view.mostrarMensaje("Empleado actualizado");
                    }
                    case 4 -> {
                        int id = view.pedirId();
                        dao.eliminarEmpleado(id);
                        view.mostrarMensaje("Empleado eliminado (si existía)");
                    }
                    case 0 -> { return; }
                    default -> view.mostrarMensaje("Opción inválida");
                }
            } catch (ReglaNegocioException e) {
                view.mostrarMensaje("Error de negocio: " + e.getMessage());
            } catch (SQLException e) {
                view.mostrarMensaje("Error de base de datos: " + e.getMessage());
            } catch (Exception e) {
                view.mostrarMensaje("Error: " + e.getMessage());
            }
        }
    }
}