package ec.edu.uce.avanzada;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.avanzada.application.ClienteService;
import ec.edu.uce.avanzada.application.PasaporteService;
import ec.edu.uce.avanzada.application.PedidoService;
import ec.edu.uce.avanzada.application.PersonaService;
import ec.edu.uce.avanzada.domain.model.Cliente;
import ec.edu.uce.avanzada.domain.model.Pasaporte;
import ec.edu.uce.avanzada.domain.model.Pedido;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    PersonaService personaService;
    @Inject
    PasaporteService pasaporteService;
    @Inject
    ClienteService clienteService;
    @Inject
    PedidoService pedidoService;
    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println("Hello World!");

        List<Pedido> pedidos = new ArrayList<>();

        Cliente c1 = new Cliente();
        c1.setCedula("1777889900");
        c1.setNombre("Camila");
        c1.setPedidos(pedidos);

        Pedido p1 = new Pedido();
        p1.setFecha(LocalDate.now());
        p1.setNumero("P-001");
        p1.setCliente(c1);
        pedidos.add(p1);

        Pedido p2 = new Pedido();
        p2.setFecha(LocalDate.now());
        p2.setNumero("P-002");
        p2.setCliente(c1);
        pedidos.add(p2);

        Pedido p3 = new Pedido();
        p3.setFecha(LocalDate.now());
        p3.setNumero("P-003");
        p3.setCliente(c1);
        pedidos.add(p3);

        clienteService.insertar(c1);
     

        return 0;
    }

}
