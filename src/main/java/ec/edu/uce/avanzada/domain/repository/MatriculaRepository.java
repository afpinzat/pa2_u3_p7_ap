package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.Matricula;

public interface MatriculaRepository {

    public void insertar(Matricula matricula);

    public Matricula buscarPorId(Integer id);

    public void actualizar(Matricula matricula);

    public void eliminar(Integer id);
}
