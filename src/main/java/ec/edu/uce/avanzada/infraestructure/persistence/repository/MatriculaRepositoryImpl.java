package ec.edu.uce.avanzada.infraestructure.persistence.repository;

import ec.edu.uce.avanzada.domain.model.Matricula;
import ec.edu.uce.avanzada.domain.repository.MatriculaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MatriculaRepositoryImpl implements MatriculaRepository {

    @Inject
    EntityManager entityManager; 

    @Override
    public void insertar(Matricula matricula) {
       this.entityManager.persist(matricula); 
    }

    @Override
    public Matricula buscarPorId(Integer id) {
        Matricula matricula = this.entityManager.find(Matricula.class, id); 
        return matricula; 
    }

    @Override
    public void actualizar(Matricula matricula) {
        this.entityManager.merge(matricula);
    }

    @Override
    public void eliminar(Integer id) {
        Matricula matricula = this.entityManager.find(Matricula.class, id);
        if (matricula != null) {
            this.entityManager.remove(matricula);
        }
    }



}
