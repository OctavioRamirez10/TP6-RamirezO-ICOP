package resol.ramirezo.dao;

import resol.ramirezo.dto.ProductoDTO;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class InMemoryProductoDAO implements ProductoDAO {
    private final Map<Integer, ProductoDTO> productos = new HashMap<>();
    private final AtomicInteger seq = new AtomicInteger(1);

    @Override
    public int crearProducto(ProductoDTO producto) throws Exception {
        int id = seq.getAndIncrement();
        producto.setIdProducto(id);
        productos.put(id, producto);
        return id;
    }

    @Override
    public ProductoDTO obtenerProducto(int id) throws Exception {
        return productos.get(id);
    }

    @Override
    public List<ProductoDTO> listarProductos() throws Exception {
        return new ArrayList<>(productos.values());
    }

    @Override
    public void actualizarProducto(ProductoDTO producto) throws Exception {
        if (!productos.containsKey(producto.getIdProducto())) 
            throw new Exception("Producto no existe");
        productos.put(producto.getIdProducto(), producto);
    }

    @Override
    public void eliminarProducto(int id) throws Exception {
        productos.remove(id);
    }
}
