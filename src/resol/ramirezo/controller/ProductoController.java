package resol.ramirezo.controller;

import resol.ramirezo.dao.InMemoryProductoDAO;
import resol.ramirezo.dao.ProductoDAO;
import resol.ramirezo.dto.ProductoDTO;
import resol.ramirezo.model.Producto;
import resol.ramirezo.model.ReglaNegocioException;
import resol.ramirezo.view.ProductoView;

import java.sql.SQLException;

public class ProductoController {
    private final ProductoDAO dao = new InMemoryProductoDAO();
    private final ProductoView view = new ProductoView();

    public void start() {
        while (true) {
            int opt = view.mostrarMenu();
            try {
                switch (opt) {
                    case 1 -> view.mostrarProductos(dao.listarProductos());
                    case 2 -> {
                        ProductoDTO p = view.pedirDatosProducto();
                        Producto.validarProducto(p);
                        Producto.actualizarDisponibilidad(p);
                        Producto.actualizarNecesidadReposicion(p, 5); // stock mínimo de 5
                        dao.crearProducto(p);
                        view.mostrarMensaje("Producto creado con id: " + p.getIdProducto());
                    }
                    case 3 -> {
                        int id = view.pedirId();
                        ProductoDTO exist = dao.obtenerProducto(id);
                        if (exist == null) { 
                            view.mostrarMensaje("Producto no encontrado"); 
                            break; 
                        }
                        ProductoDTO updated = view.pedirDatosProducto();
                        updated.setIdProducto(id);
                        Producto.validarProducto(updated);
                        Producto.actualizarDisponibilidad(updated);
                        Producto.actualizarNecesidadReposicion(updated, 5); // stock mínimo de 5
                        dao.actualizarProducto(updated);
                        view.mostrarMensaje("Producto actualizado");
                    }
                    case 4 -> {
                        int id = view.pedirId();
                        dao.eliminarProducto(id);
                        view.mostrarMensaje("Producto eliminado (si existía)");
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
