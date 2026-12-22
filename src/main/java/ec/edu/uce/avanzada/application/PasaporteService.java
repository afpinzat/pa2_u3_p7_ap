package ec.edu.uce.avanzada.application;

import ec.edu.uce.avanzada.domain.model.Pasaporte;
import ec.edu.uce.avanzada.infraestructure.persistence.repository.PasaporteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PasaporteService {

    @Inject
    PasaporteRepositoryImpl pasaporteRepositoryImpl;

    public void insertar(Pasaporte pasaporte){
        this.pasaporteRepositoryImpl.insertar(pasaporte);
    }

    public Pasaporte buscarPorId(Integer id){
        return this.pasaporteRepositoryImpl.buscarPorId(id);
    }

    public void actualizar(Pasaporte pasaporte){
        this.pasaporteRepositoryImpl.actualizar(pasaporte);
    }

    public void eliminar(Integer id){
        this.pasaporteRepositoryImpl.eliminar(id);
    }
}
