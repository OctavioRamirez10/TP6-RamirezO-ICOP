package resol.ramirezo.dao;

import resol.ramirezo.dto.EmpleadoDTO;
import java.util.List;

public interface EmpleadoDAO {
    int crearEmpleado(EmpleadoDTO e) throws Exception;
    EmpleadoDTO obtenerEmpleado(int id) throws Exception;
    List<EmpleadoDTO> listarEmpleados() throws Exception;
    void actualizarEmpleado(EmpleadoDTO e) throws Exception;
    void eliminarEmpleado(int id) throws Exception;
}
