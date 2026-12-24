package ec.edu.uce.avanzada.application;

import ec.edu.uce.avanzada.domain.model.Pedido;
import ec.edu.uce.avanzada.infraestructure.persistence.repository.PedidoRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PedidoService {

     @Inject
    PedidoRepositoryImpl pedidoRepositoryImpl;

    public void insertar(Pedido pedido){
        this.pedidoRepositoryImpl.insertar(pedido);
    }

    public Pedido buscarPorId(Integer id){
        return this.pedidoRepositoryImpl.buscarPorId(id);
    }

    public void actualizar(Pedido pedido){
        this.pedidoRepositoryImpl.actualizar(pedido);
    }

    public void eliminar(Integer id){
        this.pedidoRepositoryImpl.eliminar(id);
    }
}
