package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.Estudiante;

public interface EstudianteRepository {

    public void insertar(Estudiante estudiante);

    public Estudiante buscarPorId(Integer id);

    public void actualizar(Estudiante estudiante);

    public void eliminar(Integer id);
}
