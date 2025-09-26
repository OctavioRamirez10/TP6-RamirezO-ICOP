package resol.ramirezo.view;

import java.util.List;
import java.util.Scanner;
import resol.ramirezo.dto.ClienteDTO;

public class ClienteView {
    private final Scanner sc = new Scanner(System.in);

    public int mostrarMenu() {
        System.out.println("===== MENÚ CLIENTES =====");
        System.out.println("1. Listar clientes");
        System.out.println("2. Agregar cliente");
        System.out.println("3. Actualizar cliente");
        System.out.println("4. Eliminar cliente");
        System.out.println("0. Volver al menú principal");
        System.out.print("Seleccione una opción: ");
        try { return Integer.parseInt(sc.nextLine().trim()); } catch (Exception e) { return -1; }
    }

    public ClienteDTO pedirDatosCliente() {
        ClienteDTO c = new ClienteDTO();
        System.out.print("Nombre completo: "); c.setNombreCompleto(sc.nextLine());
        System.out.print("Nombre empresa: "); c.setNombreEmpresa(sc.nextLine());
        System.out.print("Tipo empresa: "); c.setTipoEmpresa(sc.nextLine());
        System.out.print("Localidad: "); c.setLocalidad(sc.nextLine());
        return c;
    }

    public void mostrarClientes(List<ClienteDTO> clientes) {
        System.out.println("--- Clientes ---");
        for (ClienteDTO c : clientes) {
            System.out.println(c);
        }
    }

    public String pedirId() {
        System.out.print("Id del cliente: ");
        return sc.nextLine().trim();
    }

    public void mostrarMensaje(String msg) { System.out.println(msg); }
}
