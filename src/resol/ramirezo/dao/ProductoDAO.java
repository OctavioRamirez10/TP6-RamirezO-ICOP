package resol.ramirezo.dao;

import resol.ramirezo.dto.ProductoDTO;
import java.util.List;

public interface ProductoDAO {
    int crearProducto(ProductoDTO producto) throws Exception;
    ProductoDTO obtenerProducto(int id) throws Exception;
    List<ProductoDTO> listarProductos() throws Exception;
    void actualizarProducto(ProductoDTO producto) throws Exception;
    void eliminarProducto(int id) throws Exception;
}
