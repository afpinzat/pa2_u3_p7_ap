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

        // Insertar una persona sin pasaporte
       /*
        Persona persona = new Persona();
        persona.setNombre("Anderson");
        persona.setCedula("123456789");
        this.personaService.insertar(persona);
        */

        /* 
        // Insertar una persona con pasaporte
        Persona persona2 = new Persona();
        persona2.setNombre("Fabricio");
        persona2.setCedula("987654321");
       // this.personaService.insertar(persona2); //comento pero debo generar el desencadenamiento en cascada


        Pasaporte pasaporte2 = new Pasaporte();
        pasaporte2.setNumero("A987654321");
        pasaporte2.setFechaEmision(LocalDate.now());
        pasaporte2.setPersona(persona2); // Establecer la relación con la persona
        this.pasaporteService.insertar(pasaporte2);
        */

      /*Persona persona3 = this.personaService.buscarPorId(1);
        System.out.println("Persona encontrada: " +persona3);
        */
       
        Pasaporte pasaporte3 = this.pasaporteService.buscarPorId(1);
        System.out.println("Pasaporte encontrado: " +pasaporte3);

        return 0;
    }

}
