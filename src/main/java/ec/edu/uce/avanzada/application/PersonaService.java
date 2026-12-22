package ec.edu.uce.avanzada.application;

import ec.edu.uce.avanzada.domain.model.Persona;
import ec.edu.uce.avanzada.infraestructure.persistence.repository.PersonaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PersonaService {

    @Inject
    PersonaRepositoryImpl personaRepositoryImpl;

    public void insertar(Persona persona){
        this.personaRepositoryImpl.insertar(persona);
    }

    public Persona buscarPorId(Integer id){
        return this.personaRepositoryImpl.buscarPorId(id);
    }

    public void actualizar(Persona persona){
        this.personaRepositoryImpl.actualizar(persona);
    }

    public void eliminar(Integer id){
        this.personaRepositoryImpl.eliminar(id);
    }
}
