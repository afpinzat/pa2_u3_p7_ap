package ec.edu.uce.avanzada.infraestructure.persistence.repository;

import ec.edu.uce.avanzada.domain.model.Pasaporte;
import ec.edu.uce.avanzada.domain.repository.PasaporteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PasaporteRepositoryImpl implements PasaporteRepository {

    @Inject
    EntityManager entityManager; 

    @Override
    public void insertar(Pasaporte pasaporte) {
       this.entityManager.persist(pasaporte); 
    }

    @Override
    public Pasaporte buscarPorId(Integer id) {
        Pasaporte pasaporte = this.entityManager.find(Pasaporte.class, id); 
        return pasaporte; 
    }

    @Override
    public void actualizar(Pasaporte pasaporte) {
        this.entityManager.merge(pasaporte);
    }

    @Override
    public void eliminar(Integer id) {
        Pasaporte pasaporte = this.entityManager.find(Pasaporte.class, id);
        if (pasaporte != null) {
            this.entityManager.remove(pasaporte);
        }
    }



}
