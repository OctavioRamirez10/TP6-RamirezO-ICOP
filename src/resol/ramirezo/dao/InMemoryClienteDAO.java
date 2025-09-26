package resol.ramirezo.dao;

import resol.ramirezo.dto.ClienteDTO;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class InMemoryClienteDAO implements ClienteDAO {
    private final Map<String, ClienteDTO> clientes = new HashMap<>();
    private final AtomicInteger seq = new AtomicInteger(1);

    @Override
    public String crearCliente(ClienteDTO cliente) throws Exception {
        String id = "CLI" + seq.getAndIncrement();
        cliente.setIdCliente(id);
        clientes.put(id, cliente);
        return id;
    }

    @Override
    public ClienteDTO obtenerCliente(String id) throws Exception {
        return clientes.get(id);
    }

    @Override
    public List<ClienteDTO> listarClientes() throws Exception {
        return new ArrayList<>(clientes.values());
    }

    @Override
    public void actualizarCliente(ClienteDTO cliente) throws Exception {
        if (!clientes.containsKey(cliente.getIdCliente())) throw new Exception("Cliente no existe");
        clientes.put(cliente.getIdCliente(), cliente);
    }

    @Override
    public void eliminarCliente(String id) throws Exception {
        clientes.remove(id);
    }
}
