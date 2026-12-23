package ec.edu.uce.avanzada.infraestructure.persistence.repository;

import ec.edu.uce.avanzada.domain.model.Estudiante;
import ec.edu.uce.avanzada.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EstudianteRepositoryImpl implements EstudianteRepository {

    @Inject
    EntityManager entityManager; 

    @Override
    public void insertar(Estudiante estudiante) {
       this.entityManager.persist(estudiante); 
    }

    @Override
    public Estudiante buscarPorId(Integer id) {
        Estudiante estudiante = this.entityManager.find(Estudiante.class, id); 
        return estudiante; 
    }

    @Override
    public void actualizar(Estudiante estudiante) {
        this.entityManager.merge(estudiante);
    }

    @Override
    public void eliminar(Integer id) {
        Estudiante estudiante = this.entityManager.find(Estudiante.class, id);
        if (estudiante != null) {
            this.entityManager.remove(estudiante);
        }
    }
}
