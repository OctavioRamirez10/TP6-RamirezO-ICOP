package resol.ramirezo;

import resol.ramirezo.dao.InMemoryClienteDAO;
import resol.ramirezo.dao.InMemoryPedidoDAO;
import resol.ramirezo.dto.ClienteDTO;
import resol.ramirezo.dto.PedidoDTO;

import java.time.LocalDate;
import java.util.ArrayList;

public class TestVerify {
    public static void main(String[] args) throws Exception {
        System.out.println("Iniciando verificación automática...");

        InMemoryClienteDAO clienteDAO = new InMemoryClienteDAO();
        InMemoryPedidoDAO pedidoDAO = new InMemoryPedidoDAO();

        // Crear cliente
        ClienteDTO c = new ClienteDTO();
        c.setNombreCompleto("Juan Perez");
        c.setNombreEmpresa("MiEmpresa");
        c.setTipoEmpresa("PyME");
        c.setLocalidad("Mendoza");
        int idCliente = clienteDAO.crearCliente(c);
        System.out.println("Cliente creado con id: " + idCliente);

        // Listar clientes
        System.out.println("Clientes actuales:");
        for (ClienteDTO cli : clienteDAO.listarClientes()) {
            System.out.println(cli);
        }

        // Crear pedido
        PedidoDTO p = new PedidoDTO();
        p.setFechaPedido(LocalDate.now());
        p.setFechaEnvio(LocalDate.now());
        p.setFechaEntrega(LocalDate.now().plusDays(1));
        p.setEstado("Pendiente");
        p.setMontoTotal(150.0);
        p.setClienteNombreCompleto(c.getNombreCompleto());
        p.setClienteNombreEmpresa(c.getNombreEmpresa());
        p.setClienteTipoEmpresa(c.getTipoEmpresa());
        p.setClienteLocalidad(c.getLocalidad());
        p.setEmpleadoNombreCompleto("Empleado Test");
        p.setEmpleadoCargo("Vendedor");
        p.setDetalle(new ArrayList<>());
        int idPedido = pedidoDAO.crearPedido(p);
        System.out.println("Pedido creado con id: " + idPedido);

        // Listar pedidos
        System.out.println("Pedidos actuales:");
        for (PedidoDTO ped : pedidoDAO.listarPedidos()) {
            System.out.println(ped);
        }

        System.out.println("Verificación finalizada.");
    }
}
