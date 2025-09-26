package resol.ramirezo.model;

import resol.ramirezo.dto.ProductoDTO;

public class Producto {
    
    public static void validarProducto(ProductoDTO producto) throws ReglaNegocioException {
        // Validaciones de campos obligatorios
        if (producto.getNombre() == null || producto.getNombre().trim().isEmpty()) {
            throw new ReglaNegocioException("El nombre del producto es obligatorio");
        }
        
        // Validaciones de formato
        if (producto.getNombre().length() < 2) {
            throw new ReglaNegocioException("El nombre del producto debe tener al menos 2 caracteres");
        }
        
        if (producto.getNombre().length() > 100) {
            throw new ReglaNegocioException("El nombre del producto no puede tener más de 100 caracteres");
        }
        
        // Validaciones de rangos
        if (producto.getStock() < 0) {
            throw new ReglaNegocioException("El stock no puede ser negativo");
        }
        
        if (producto.getStock() > 10000) {
            throw new ReglaNegocioException("El stock no puede ser mayor a 10,000 unidades");
        }
    }
    
    public static void actualizarDisponibilidad(ProductoDTO producto) {
        // Actualiza automáticamente la disponibilidad basada en el stock
        producto.setDisponible(producto.getStock() > 0);
    }
    
    public static void actualizarNecesidadReposicion(ProductoDTO producto, int stockMinimo) {
        // Actualiza si necesita reposición basado en el stock mínimo
        producto.setNecesitaReposicion(producto.getStock() <= stockMinimo);
    }
    
    public static boolean necesitaReposicion(ProductoDTO producto, int stockMinimo) {
        return producto.getStock() <= stockMinimo;
    }
    
    public static boolean estaDisponible(ProductoDTO producto) {
        return producto.getStock() > 0;
    }
    
    public static String obtenerEstadoStock(ProductoDTO producto, int stockMinimo) {
        if (producto.getStock() == 0) {
            return "Sin Stock";
        } else if (producto.getStock() <= stockMinimo) {
            return "Stock Bajo";
        } else if (producto.getStock() <= stockMinimo * 2) {
            return "Stock Medio";
        } else {
            return "Stock Alto";
        }
    }
    
    public static void reducirStock(ProductoDTO producto, int cantidad) throws ReglaNegocioException {
        if (cantidad <= 0) {
            throw new ReglaNegocioException("La cantidad a reducir debe ser positiva");
        }
        
        if (producto.getStock() < cantidad) {
            throw new ReglaNegocioException("No hay suficiente stock disponible");
        }
        
        producto.setStock(producto.getStock() - cantidad);
        actualizarDisponibilidad(producto);
    }
    
    public static void aumentarStock(ProductoDTO producto, int cantidad) throws ReglaNegocioException {
        if (cantidad <= 0) {
            throw new ReglaNegocioException("La cantidad a aumentar debe ser positiva");
        }
        
        producto.setStock(producto.getStock() + cantidad);
        actualizarDisponibilidad(producto);
    }
}
