package ec.edu.uce.avanzada;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.avanzada.application.MultaService;
import ec.edu.uce.avanzada.application.VehiculoService;
import ec.edu.uce.avanzada.domain.model.Multa;
import ec.edu.uce.avanzada.domain.model.Vehiculo;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    VehiculoService vehiculoService;
    @Inject
    MultaService multaService;
    
    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println("Hello World!");

        List<Multa> multas = new ArrayList<>();

        Vehiculo v1 = new Vehiculo();
        v1.setPlaca("ABC-123");
        v1.setMarca("Toyota");
        v1.setModelo("Corolla");
        v1.setMultas(multas);

        Multa m1 = new Multa();
        m1.setFecha(LocalDateTime.now());
        m1.setMotivo("Exceso de velocidad");
        m1.setValor(100.0);
        m1.setVehiculo(v1);
        multas.add(m1);

        Multa m2 = new Multa();
        m2.setFecha(LocalDateTime.now());
        m2.setMotivo("Estacionamiento prohibido");
        m2.setValor(200.0);
        m2.setVehiculo(v1);
        multas.add(m2);

        vehiculoService.insertar(v1);
     
        return 0;
    }

}
