package ec.edu.uce.avanzada.infraestructure.persistence.repository;

import ec.edu.uce.avanzada.domain.model.Persona;
import ec.edu.uce.avanzada.domain.repository.PersonaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PersonaRepositoryImpl implements PersonaRepository {

    @Inject
    EntityManager entityManager; 

    @Override
    public void insertar(Persona persona) {
       this.entityManager.persist(persona); 
    }

    @Override
    public Persona buscarPorId(Integer id) {
        Persona persona = this.entityManager.find(Persona.class, id); 
        return persona; 
    }

    @Override
    public void actualizar(Persona persona) {
        this.entityManager.merge(persona);
    }

    @Override
    public void eliminar(Integer id) {
        Persona persona = this.entityManager.find(Persona.class, id);
        if (persona != null) {
            this.entityManager.remove(persona);
        }
    }
}
