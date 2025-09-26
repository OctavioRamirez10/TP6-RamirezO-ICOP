package resol.ramirezo.controller;

import resol.ramirezo.dao.ClienteDAO;
import resol.ramirezo.dao.InMemoryClienteDAO;
import resol.ramirezo.dto.ClienteDTO;
import resol.ramirezo.model.Cliente;
import resol.ramirezo.model.ReglaNegocioException;
import resol.ramirezo.view.ClienteView;

import java.sql.SQLException;

public class ClienteController {
    private final ClienteDAO dao = new InMemoryClienteDAO();
    private final ClienteView view = new ClienteView();

    public void start() {
        while (true) {
            int opt = view.mostrarMenu();
            try {
                switch (opt) {
                    case 1 -> view.mostrarClientes(dao.listarClientes());
                    case 2 -> {
                        ClienteDTO c = view.pedirDatosCliente();
                        Cliente.validarCliente(c);
                        dao.crearCliente(c);
                        view.mostrarMensaje("Cliente creado con id: " + c.getIdCliente());
                    }
                    case 3 -> {
                        String id = view.pedirId();
                        ClienteDTO exist = dao.obtenerCliente(id);
                        if (exist == null) { view.mostrarMensaje("Cliente no encontrado"); break; }
                        ClienteDTO updated = view.pedirDatosCliente();
                        updated.setIdCliente(id);
                        Cliente.validarCliente(updated);
                        dao.actualizarCliente(updated);
                        view.mostrarMensaje("Cliente actualizado");
                    }
                    case 4 -> {
                        String id = view.pedirId();
                        dao.eliminarCliente(id);
                        view.mostrarMensaje("Cliente eliminado (si existía)");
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
