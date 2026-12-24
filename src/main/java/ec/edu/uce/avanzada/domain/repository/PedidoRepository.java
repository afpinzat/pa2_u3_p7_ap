package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.Pedido;

public interface PedidoRepository {

    public void insertar(Pedido pedido);

    public Pedido buscarPorId(Integer id);

    public void actualizar(Pedido pedido);

    public void eliminar(Integer id);
}
