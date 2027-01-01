package ec.edu.uce.avanzada.infraestructure.persistence.repository;

import ec.edu.uce.avanzada.domain.model.Multa;
import ec.edu.uce.avanzada.domain.repository.MultaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MultaRepositoryImpl implements MultaRepository {

    @Inject
    EntityManager entityManager;

    @Override
    public void insertar(Multa multa) {
        this.entityManager.persist(multa);
    }

    @Override
    public Multa buscarPorId(Long id) {
        Multa multa = this.entityManager.find(Multa.class, id);
        return multa;
    }

    @Override
    public void actualizar(Multa multa) {
        this.entityManager.merge(multa);
    }

    @Override
    public void eliminar(Long id) {
        Multa multa = this.entityManager.find(Multa.class, id);
        if (multa != null) {
            this.entityManager.remove(multa);
        }
    }

}
