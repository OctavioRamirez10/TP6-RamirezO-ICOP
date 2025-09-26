package resol.ramirezo.dao;

import java.util.List;
import resol.ramirezo.dto.PedidoDTO;

public interface PedidoDAO {
    int crearPedido(PedidoDTO pedido) throws Exception; // retorna id generado
    PedidoDTO obtenerPedido(int id) throws Exception;
    List<PedidoDTO> listarPedidos() throws Exception;
    void actualizarPedido(PedidoDTO pedido) throws Exception;
    void eliminarPedido(int id) throws Exception;
    List<PedidoDTO> listarPedidosDeCliente(String idCliente) throws Exception;
}
