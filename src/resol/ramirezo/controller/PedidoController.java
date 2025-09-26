package resol.ramirezo.controller;

import resol.ramirezo.dao.InMemoryPedidoDAO;
import resol.ramirezo.dao.PedidoDAO;
import resol.ramirezo.dto.PedidoDTO;
import resol.ramirezo.model.Pedido;
import resol.ramirezo.model.ReglaNegocioException;
import resol.ramirezo.view.PedidoView;

import java.sql.SQLException;
import java.util.List;

public class PedidoController {
    private final PedidoDAO dao = new InMemoryPedidoDAO();
    private final PedidoView view = new PedidoView();

    public void start() {
        while (true) {
            int opt = view.mostrarMenu();
            try {
                switch (opt) {
                    case 1 -> {
                        String idCliente = view.pedirIdCliente();
                        view.mostrarPedidos(dao.listarPedidosDeCliente(idCliente));
                    }
                    case 2 -> {
                        PedidoDTO p = view.pedirDatosPedidoBasico();
                        Pedido.validarPedido(p);
                        Pedido.validarFechasPedido(p);
                        p.setEstado(Pedido.calcularEstado(p));
                        int id = dao.crearPedido(p);
                        view.mostrarMensaje("Pedido creado con id: " + id + 
                                          " - Prioridad: " + Pedido.obtenerPrioridadPedido(p));
                    }
                    case 3 -> {
                        int id = view.pedirId();
                        PedidoDTO exist = dao.obtenerPedido(id);
                        if (exist == null) { view.mostrarMensaje("Pedido no encontrado"); break; }
                        PedidoDTO updated = view.pedirDatosPedidoBasico();
                        updated.setIdPedido(id);
                        Pedido.validarPedido(updated);
                        Pedido.validarFechasPedido(updated);
                        updated.setEstado(Pedido.calcularEstado(updated));
                        dao.actualizarPedido(updated);
                        view.mostrarMensaje("Pedido actualizado - Prioridad: " + Pedido.obtenerPrioridadPedido(updated));
                    }
                    case 4 -> {
                        int id = view.pedirId();
                        PedidoDTO p = dao.obtenerPedido(id);
                        if (p == null) { view.mostrarMensaje("Pedido no encontrado"); break; }
                        view.mostrarMensaje("Estado: " + p.getEstado() + 
                                          " | Prioridad: " + Pedido.obtenerPrioridadPedido(p) +
                                          " | Días transcurridos: " + Pedido.calcularDiasTranscurridos(p));
                    }
                    case 5 -> {
                        int id = view.pedirId();
                        PedidoDTO p = dao.obtenerPedido(id);
                        if (p == null) { view.mostrarMensaje("Pedido no encontrado"); break; }
                        String nuevoEstado = view.pedirNuevoEstado();
                        if (nuevoEstado == null) { view.mostrarMensaje("Estado inválido"); break; }
                        Pedido.cambiarEstado(p, nuevoEstado);
                        dao.actualizarPedido(p);
                        view.mostrarMensaje("Estado del pedido cambiado a: " + nuevoEstado);
                    }
                    case 6 -> {
                        int id = view.pedirId();
                        dao.eliminarPedido(id);
                        view.mostrarMensaje("Pedido eliminado (si existía)");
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
