package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.Multa;

public interface MultaRepository {

    public void insertar(Multa multa);

    public Multa buscarPorId(Long id);

    public void actualizar(Multa multa);

    public void eliminar(Long id);

}
