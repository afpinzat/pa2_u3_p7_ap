package ec.edu.uce.avanzada.infraestructure.persistence.repository;

import ec.edu.uce.avanzada.domain.model.Pedido;
import ec.edu.uce.avanzada.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PedidoRepositoryImpl implements PedidoRepository {

    @Inject
    EntityManager entityManager;

    @Override
    public void insertar(Pedido pedido) {
        this.entityManager.persist(pedido);
    }

    @Override
    public Pedido buscarPorId(Integer id) {
        Pedido pedido = this.entityManager.find(Pedido.class, id);
        return pedido;
    }

    @Override
    public void actualizar(Pedido pedido) {
        this.entityManager.merge(pedido);
    }

    @Override
    public void eliminar(Integer id) {
        Pedido pedido = this.entityManager.find(Pedido.class, id);
        if (pedido != null) {
            this.entityManager.remove(pedido);
        }
    }

}
