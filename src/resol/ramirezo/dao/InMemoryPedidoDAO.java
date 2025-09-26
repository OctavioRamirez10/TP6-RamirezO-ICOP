package resol.ramirezo.dao;

import resol.ramirezo.dto.PedidoDTO;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class InMemoryPedidoDAO implements PedidoDAO {
    private final Map<Integer, PedidoDTO> pedidos = new HashMap<>();
    private final AtomicInteger seq = new AtomicInteger(1);

    @Override
    public int crearPedido(PedidoDTO pedido) throws Exception {
        int id = seq.getAndIncrement();
        pedido.setIdPedido(id);
        pedidos.put(id, pedido);
        return id;
    }

    @Override
    public PedidoDTO obtenerPedido(int id) throws Exception {
        return pedidos.get(id);
    }

    @Override
    public List<PedidoDTO> listarPedidos() throws Exception {
        return new ArrayList<>(pedidos.values());
    }

    @Override
    public void actualizarPedido(PedidoDTO pedido) throws Exception {
        if (!pedidos.containsKey(pedido.getIdPedido())) throw new Exception("Pedido no existe");
        pedidos.put(pedido.getIdPedido(), pedido);
    }

    @Override
    public void eliminarPedido(int id) throws Exception {
        pedidos.remove(id);
    }

    @Override
    public List<PedidoDTO> listarPedidosDeCliente(String idCliente) throws Exception {
        List<PedidoDTO> pedidosCliente = new ArrayList<>();
        for (PedidoDTO pedido : pedidos.values()) {
            // En una implementación real con BD, aquí se haría JOIN con la tabla cliente
            // Por ahora, simulamos que todos los pedidos pertenecen al cliente solicitado
            pedidosCliente.add(pedido);
        }
        return pedidosCliente;
    }
}
