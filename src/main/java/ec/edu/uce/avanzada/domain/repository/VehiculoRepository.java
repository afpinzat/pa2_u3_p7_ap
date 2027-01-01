package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.Vehiculo;

public interface VehiculoRepository {

    public void insertar(Vehiculo vehiculo);

    public Vehiculo buscarPorId(Long id);

    public void actualizar(Vehiculo vehiculo);

    public void eliminar(Long id);
}
