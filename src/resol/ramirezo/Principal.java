package resol.ramirezo;

import resol.ramirezo.controller.ClienteController;
import resol.ramirezo.controller.EmpleadoController;
import resol.ramirezo.controller.PedidoController;
import resol.ramirezo.controller.ProductoController;
import resol.ramirezo.view.MenuView;

public class Principal {
    public static void main(String[] args) {
        MenuView menu = new MenuView();
        EmpleadoController empleadoController = new EmpleadoController();
        ProductoController productoController = new ProductoController();
        ClienteController clienteController = new ClienteController();
        PedidoController pedidoController = new PedidoController();

        while (true) {
            int opt = menu.mostrarMenuPrincipal();
            switch (opt) {
                case 1 -> empleadoController.start();
                case 2 -> productoController.start();
                case 3 -> clienteController.start();
                case 4 -> pedidoController.start();
                case 0 -> { System.out.println("Saliendo..."); return; }
                default -> System.out.println("Opción inválida");
            }
        }
    }
}
