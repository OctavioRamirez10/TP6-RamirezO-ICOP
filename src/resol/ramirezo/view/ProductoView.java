package resol.ramirezo.view;

import java.util.List;
import java.util.Scanner;
import resol.ramirezo.dto.ProductoDTO;

public class ProductoView {
    private final Scanner sc = new Scanner(System.in);

    public int mostrarMenu() {
        System.out.println("===== MENÚ PRODUCTOS =====");
        System.out.println("1. Listar productos");
        System.out.println("2. Agregar producto");
        System.out.println("3. Actualizar producto");
        System.out.println("4. Eliminar producto");
        System.out.println("0. Volver al menú principal");
        System.out.print("Seleccione una opción: ");
        try { 
            return Integer.parseInt(sc.nextLine().trim()); 
        } catch (Exception e) { 
            return -1; 
        }
    }

    public ProductoDTO pedirDatosProducto() {
        ProductoDTO p = new ProductoDTO();
        System.out.print("Nombre del producto: "); 
        p.setNombre(sc.nextLine());
        
        System.out.print("Stock: "); 
        try { 
            p.setStock(Integer.parseInt(sc.nextLine().trim())); 
        } catch (Exception e) { 
            p.setStock(0); 
        }
        
        System.out.print("¿Disponible? (s/n): "); 
        String disponible = sc.nextLine().trim().toLowerCase();
        p.setDisponible(disponible.equals("s") || disponible.equals("si") || disponible.equals("sí"));
        
        System.out.print("¿Necesita reposición? (s/n): "); 
        String necesitaReposicion = sc.nextLine().trim().toLowerCase();
        p.setNecesitaReposicion(necesitaReposicion.equals("s") || necesitaReposicion.equals("si") || necesitaReposicion.equals("sí"));
        
        return p;
    }

    public void mostrarProductos(List<ProductoDTO> productos) {
        System.out.println("--- Productos ---");
        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
        } else {
            for (ProductoDTO p : productos) {
                System.out.println("ID: " + p.getIdProducto() + 
                                 " | Nombre: " + p.getNombre() + 
                                 " | Stock: " + p.getStock() + 
                                 " | Disponible: " + (p.isDisponible() ? "Sí" : "No") + 
                                 " | Necesita reposición: " + (p.isNecesitaReposicion() ? "Sí" : "No"));
            }
        }
    }

    public int pedirId() {
        System.out.print("Id del producto: ");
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
