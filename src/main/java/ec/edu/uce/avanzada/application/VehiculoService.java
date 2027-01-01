package ec.edu.uce.avanzada.application;

import ec.edu.uce.avanzada.domain.model.Vehiculo;
import ec.edu.uce.avanzada.infraestructure.persistence.repository.VehiculoRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class VehiculoService {

    @Inject
    VehiculoRepositoryImpl vehiculoRepositoryImpl;

    public void insertar(Vehiculo vehiculo){
        this.vehiculoRepositoryImpl.insertar(vehiculo);
    }

    public Vehiculo buscarPorId(Long id){
        return this.vehiculoRepositoryImpl.buscarPorId(id);
    }

    public void actualizar(Vehiculo vehiculo){
        this.vehiculoRepositoryImpl.actualizar(vehiculo);
    }

    public void eliminar(Long id){
        this.vehiculoRepositoryImpl.eliminar(id);
    }
}
