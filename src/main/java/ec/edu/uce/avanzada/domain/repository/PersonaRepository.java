package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.Persona;

public interface PersonaRepository {

    public void insertar(Persona persona);

    public Persona buscarPorId(Integer id);

    public void actualizar(Persona persona);

    public void eliminar(Integer id);
}
