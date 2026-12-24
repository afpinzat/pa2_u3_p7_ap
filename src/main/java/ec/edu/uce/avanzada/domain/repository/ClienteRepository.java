package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.Cliente;

public interface ClienteRepository {

    public void insertar(Cliente cliente);

    public Cliente buscarPorId(Integer id);

    public void actualizar(Cliente cliente);

    public void eliminar(Integer id);
}
