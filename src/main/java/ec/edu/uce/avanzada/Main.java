package ec.edu.uce.avanzada;

import java.time.LocalDate;

import ec.edu.uce.avanzada.application.PasaporteService;
import ec.edu.uce.avanzada.application.PersonaService;
import ec.edu.uce.avanzada.domain.model.Pasaporte;
import ec.edu.uce.avanzada.domain.model.Persona;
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

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println("Hello World!");

       
        Pasaporte pasaporte3 = this.pasaporteService.buscarPorId(1);
        System.out.println(pasaporte3.getNumero());
        System.out.println(pasaporte3.getFechaEmision());
     

        return 0;
    }

}
