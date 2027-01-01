package ec.edu.uce.avanzada.application;

import ec.edu.uce.avanzada.domain.model.Multa;
import ec.edu.uce.avanzada.infraestructure.persistence.repository.MultaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MultaService {

    @Inject
    MultaRepositoryImpl multaRepositoryImpl;

    public void insertar(Multa multa){
        this.multaRepositoryImpl.insertar(multa);
    }

    public Multa buscarPorId(Long id){
        return this.multaRepositoryImpl.buscarPorId(id);
    }

    public void actualizar(Multa multa){
        this.multaRepositoryImpl.actualizar(multa);
    }

    public void eliminar(Long id){
        this.multaRepositoryImpl.eliminar(id);
    }
}
