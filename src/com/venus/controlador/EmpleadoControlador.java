package com.venus.controlador;

import com.venus.dto.EmpleadoDTO;
import com.venus.modelo.Empleado;
import com.venus.modelo.EmpleadoDAO;
import java.util.ArrayList;
import java.util.List;

/**
 * CONTROLADOR - EmpleadoControlador
 * Retorna EmpleadoDTO a la vista.
 */
public class EmpleadoControlador {

    private EmpleadoDAO dao = new EmpleadoDAO();

    public void guardar(String nombre, String apellido, String cargo,
                        String telefono, String email, String salarioTexto) throws Exception {
        if (nombre.trim().isEmpty())   throw new Exception("El nombre es obligatorio.");
        if (apellido.trim().isEmpty()) throw new Exception("El apellido es obligatorio.");
        if (cargo.trim().isEmpty())    throw new Exception("El cargo es obligatorio.");
        if (telefono.trim().isEmpty()) throw new Exception("El telefono es obligatorio.");
        if (email.trim().isEmpty())    throw new Exception("El email es obligatorio.");
        double salario;
        try {
            salario = Double.parseDouble(salarioTexto.trim().replace(",", "."));
        } catch (NumberFormatException e) {
            throw new Exception("El salario debe ser un numero valido.");
        }
        if (salario < 0) throw new Exception("El salario no puede ser negativo.");
        dao.guardar(new Empleado(nombre.trim(), apellido.trim(), cargo.trim(),
                telefono.trim(), email.trim(), salario));
    }

    public void actualizar(int id, String nombre, String apellido, String cargo,
                           String telefono, String email, String salarioTexto) throws Exception {
        if (nombre.trim().isEmpty())   throw new Exception("El nombre es obligatorio.");
        if (apellido.trim().isEmpty()) throw new Exception("El apellido es obligatorio.");
        if (cargo.trim().isEmpty())    throw new Exception("El cargo es obligatorio.");
        if (telefono.trim().isEmpty()) throw new Exception("El telefono es obligatorio.");
        if (email.trim().isEmpty())    throw new Exception("El email es obligatorio.");
        double salario;
        try {
            salario = Double.parseDouble(salarioTexto.trim().replace(",", "."));
        } catch (NumberFormatException e) {
            throw new Exception("El salario debe ser un numero valido.");
        }
        Empleado e = new Empleado(nombre.trim(), apellido.trim(), cargo.trim(),
                telefono.trim(), email.trim(), salario);
        e.setId(id);
        dao.actualizar(e);
    }

    public void eliminar(int id) throws Exception {
        dao.eliminar(id);
    }

    /**
     * Devuelve todos los empleados como lista de EmpleadoDTO.
     */
    public List<EmpleadoDTO> listarTodos() throws Exception {
        List<Empleado> empleados = dao.listarTodos();
        List<EmpleadoDTO> resultado = new ArrayList<>();
        for (Empleado e : empleados) {
            resultado.add(new EmpleadoDTO(e.getId(), e.getNombre(), e.getApellido(),
                    e.getCargo(), e.getTelefono(), e.getEmail(), e.getSalario()));
        }
        return resultado;
    }
}
