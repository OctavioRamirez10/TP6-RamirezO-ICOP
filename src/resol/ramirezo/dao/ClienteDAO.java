package resol.ramirezo.dao;

import resol.ramirezo.dto.ClienteDTO;
import java.util.List;

public interface ClienteDAO {
    String crearCliente(ClienteDTO cliente) throws Exception;
    ClienteDTO obtenerCliente(String id) throws Exception;
    List<ClienteDTO> listarClientes() throws Exception;
    void actualizarCliente(ClienteDTO cliente) throws Exception;
    void eliminarCliente(String id) throws Exception;
}
