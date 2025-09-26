package resol.ramirezo.view;

import java.util.List;
import java.util.Scanner;
import resol.ramirezo.dto.PedidoDTO;

public class PedidoView {
    private final Scanner sc = new Scanner(System.in);

    public int mostrarMenu() {
        System.out.println("===== MENÚ PEDIDOS =====");
        System.out.println("1. Listar pedidos de un cliente");
        System.out.println("2. Crear nuevo pedido");
        System.out.println("3. Actualizar pedido");
        System.out.println("4. Ver estado de un pedido");
        System.out.println("5. Cambiar estado de pedido");
        System.out.println("6. Eliminar pedido");
        System.out.println("0. Volver al menú principal");
        System.out.print("Seleccione una opción: ");
        try { return Integer.parseInt(sc.nextLine().trim()); } catch (Exception e) { return -1; }
    }

    public PedidoDTO pedirDatosPedidoBasico() {
        PedidoDTO p = new PedidoDTO();
        System.out.print("Fecha pedido (YYYY-MM-DD): ");
        try { p.setFechaPedido(java.time.LocalDate.parse(sc.nextLine().trim())); } catch (Exception ignored) {}
        System.out.print("Fecha entrega (YYYY-MM-DD) o vacío: ");
        try { String s = sc.nextLine().trim(); if (!s.isEmpty()) p.setFechaEntrega(java.time.LocalDate.parse(s)); } catch (Exception ignored) {}
        System.out.print("Fecha envio (YYYY-MM-DD) o vacío: ");
        try { String s = sc.nextLine().trim(); if (!s.isEmpty()) p.setFechaEnvio(java.time.LocalDate.parse(s)); } catch (Exception ignored) {}
        System.out.print("Monto total: ");
        try { p.setMontoTotal(Double.parseDouble(sc.nextLine().trim())); } catch (Exception ignored) {}
        System.out.print("Cliente nombre completo: "); p.setClienteNombreCompleto(sc.nextLine());
        System.out.print("Cliente nombre empresa: "); p.setClienteNombreEmpresa(sc.nextLine());
        System.out.print("Cliente tipo empresa: "); p.setClienteTipoEmpresa(sc.nextLine());
        System.out.print("Cliente localidad: "); p.setClienteLocalidad(sc.nextLine());
        System.out.print("Empleado nombre completo: "); p.setEmpleadoNombreCompleto(sc.nextLine());
        System.out.print("Empleado cargo: "); p.setEmpleadoCargo(sc.nextLine());
        return p;
    }

    public void mostrarPedidos(List<PedidoDTO> pedidos) {
        System.out.println("--- Pedidos ---");
        for (PedidoDTO p : pedidos) {
            System.out.println(p);
        }
    }

    public int pedirId() {
        System.out.print("Id pedido: ");
        try { return Integer.parseInt(sc.nextLine().trim()); } catch (Exception e) { return -1; }
    }
    
    public String pedirIdCliente() {
        System.out.print("Id del cliente: ");
        return sc.nextLine().trim();
    }

    public void mostrarMensaje(String msg) { System.out.println(msg); }
    
    public String pedirNuevoEstado() {
        System.out.println("Estados disponibles:");
        System.out.println("1. Pendiente");
        System.out.println("2. Enviado");
        System.out.println("3. Entregado");
        System.out.print("Seleccione el nuevo estado (1-3): ");
        try {
            int opcion = Integer.parseInt(sc.nextLine().trim());
            switch (opcion) {
                case 1: return "Pendiente";
                case 2: return "Enviado";
                case 3: return "Entregado";
                default: return null;
            }
        } catch (Exception e) {
            return null;
        }
    }
}
