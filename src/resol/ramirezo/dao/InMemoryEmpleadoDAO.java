package resol.ramirezo.dao;

import resol.ramirezo.dto.EmpleadoDTO;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class InMemoryEmpleadoDAO implements EmpleadoDAO {
    private final Map<Integer, EmpleadoDTO> empleados = new HashMap<>();
    private final AtomicInteger seq = new AtomicInteger(1);

    @Override
    public int crearEmpleado(EmpleadoDTO e) throws Exception {
        int id = seq.getAndIncrement();
        e.setIdEmpleado(id);
        empleados.put(id, e);
        return id;
    }

    @Override
    public EmpleadoDTO obtenerEmpleado(int id) throws Exception { return empleados.get(id); }

    @Override
    public List<EmpleadoDTO> listarEmpleados() throws Exception { return new ArrayList<>(empleados.values()); }

    @Override
    public void actualizarEmpleado(EmpleadoDTO e) throws Exception {
        if (!empleados.containsKey(e.getIdEmpleado())) throw new Exception("Empleado no existe");
        empleados.put(e.getIdEmpleado(), e);
    }

    @Override
    public void eliminarEmpleado(int id) throws Exception { empleados.remove(id); }
}
