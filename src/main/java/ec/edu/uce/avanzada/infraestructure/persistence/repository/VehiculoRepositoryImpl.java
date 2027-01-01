package ec.edu.uce.avanzada.infraestructure.persistence.repository;

import ec.edu.uce.avanzada.domain.model.Vehiculo;
import ec.edu.uce.avanzada.domain.repository.VehiculoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class VehiculoRepositoryImpl implements VehiculoRepository {

    @Inject
    EntityManager entityManager;

    @Override
    public void insertar(Vehiculo vehiculo) {
        this.entityManager.persist(vehiculo);
    }

    @Override
    public Vehiculo buscarPorId(Long id) {
        Vehiculo vehiculo = this.entityManager.find(Vehiculo.class, id);
        return vehiculo;
    }

    @Override
    public void actualizar(Vehiculo vehiculo) {
        this.entityManager.merge(vehiculo);
    }

    @Override
    public void eliminar(Long id) {
        Vehiculo vehiculo = this.entityManager.find(Vehiculo.class, id);
        if (vehiculo != null) {
            this.entityManager.remove(vehiculo);
        }
    }
}
