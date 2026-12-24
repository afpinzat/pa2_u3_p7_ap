package ec.edu.uce.avanzada.application;

import ec.edu.uce.avanzada.domain.model.Cliente;
import ec.edu.uce.avanzada.infraestructure.persistence.repository.ClienteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ClienteService {

     @Inject
    ClienteRepositoryImpl clienteRepositoryImpl;

    public void insertar(Cliente cliente){
        this.clienteRepositoryImpl.insertar(cliente);
    }

    public Cliente buscarPorId(Integer id){
        return this.clienteRepositoryImpl.buscarPorId(id);
    }

    public void actualizar(Cliente cliente){
        this.clienteRepositoryImpl.actualizar(cliente);
    }

    public void eliminar(Integer id){
        this.clienteRepositoryImpl.eliminar(id);
    }
}
