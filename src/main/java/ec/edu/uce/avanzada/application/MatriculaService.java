package ec.edu.uce.avanzada.application;

import ec.edu.uce.avanzada.domain.model.Matricula;
import ec.edu.uce.avanzada.infraestructure.persistence.repository.MatriculaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MatriculaService {

    @Inject
    MatriculaRepositoryImpl matriculaRepositoryImpl;

    public void insertar(Matricula matricula){
        this.matriculaRepositoryImpl.insertar(matricula);
    }

    public Matricula buscarPorId(Integer id){
        return this.matriculaRepositoryImpl.buscarPorId(id);
    }

    public void actualizar(Matricula matricula){
        this.matriculaRepositoryImpl.actualizar(matricula);
    }

    public void eliminar(Integer id){
        this.matriculaRepositoryImpl.eliminar(id);
    }
}
