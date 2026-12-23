package ec.edu.uce.avanzada.application;

import ec.edu.uce.avanzada.domain.model.Estudiante;
import ec.edu.uce.avanzada.infraestructure.persistence.repository.EstudianteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EstudianteService {

    @Inject
    EstudianteRepositoryImpl estudianteRepositoryImpl;

    public void insertar(Estudiante estudiante){
        this.estudianteRepositoryImpl.insertar(estudiante);
    }

    public Estudiante buscarPorId(Integer id){
        return this.estudianteRepositoryImpl.buscarPorId(id);
    }

    public void actualizar(Estudiante estudiante){
        this.estudianteRepositoryImpl.actualizar(estudiante);
    }

    public void eliminar(Integer id){
        this.estudianteRepositoryImpl.eliminar(id);
    }
}
