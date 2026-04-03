package com.venus.controlador;

import com.venus.dto.ProveedorDTO;
import com.venus.modelo.Proveedor;
import com.venus.modelo.ProveedorDAO;
import java.util.ArrayList;
import java.util.List;

/**
 * CONTROLADOR - ProveedorControlador
 * Retorna ProveedorDTO a la vista.
 */
public class ProveedorControlador {

    private ProveedorDAO dao = new ProveedorDAO();

    public void guardar(String nombre, String contacto, String telefono,
                        String email, String direccion) throws Exception {
        if (nombre.trim().isEmpty())    throw new Exception("El nombre es obligatorio.");
        if (contacto.trim().isEmpty())  throw new Exception("El contacto es obligatorio.");
        if (telefono.trim().isEmpty())  throw new Exception("El telefono es obligatorio.");
        if (email.trim().isEmpty())     throw new Exception("El email es obligatorio.");
        if (direccion.trim().isEmpty()) throw new Exception("La direccion es obligatoria.");
        dao.guardar(new Proveedor(nombre.trim(), contacto.trim(),
                telefono.trim(), email.trim(), direccion.trim()));
    }

    public void actualizar(int id, String nombre, String contacto, String telefono,
                           String email, String direccion) throws Exception {
        if (nombre.trim().isEmpty())    throw new Exception("El nombre es obligatorio.");
        if (contacto.trim().isEmpty())  throw new Exception("El contacto es obligatorio.");
        if (telefono.trim().isEmpty())  throw new Exception("El telefono es obligatorio.");
        if (email.trim().isEmpty())     throw new Exception("El email es obligatorio.");
        if (direccion.trim().isEmpty()) throw new Exception("La direccion es obligatoria.");
        Proveedor p = new Proveedor(nombre.trim(), contacto.trim(),
                telefono.trim(), email.trim(), direccion.trim());
        p.setId(id);
        dao.actualizar(p);
    }

    public void eliminar(int id) throws Exception {
        dao.eliminar(id);
    }

    /**
     * Devuelve todos los proveedores como lista de ProveedorDTO.
     */
    public List<ProveedorDTO> listarTodos() throws Exception {
        List<Proveedor> proveedores = dao.listarTodos();
        List<ProveedorDTO> resultado = new ArrayList<>();
        for (Proveedor p : proveedores) {
            resultado.add(new ProveedorDTO(p.getId(), p.getNombre(), p.getContacto(),
                    p.getTelefono(), p.getEmail(), p.getDireccion()));
        }
        return resultado;
    }
}
