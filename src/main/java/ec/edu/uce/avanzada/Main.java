package ec.edu.uce.avanzada;

import java.time.LocalDate;

import ec.edu.uce.avanzada.application.MatriculaService;
import ec.edu.uce.avanzada.application.EstudianteService;
import ec.edu.uce.avanzada.domain.model.Matricula;
import ec.edu.uce.avanzada.domain.model.Estudiante;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    EstudianteService personaService;
    @Inject
    MatriculaService pasaporteService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println("Hello World!");
       
        Matricula matricula = this.pasaporteService.buscarPorId(2);
        System.out.println("Matricula encontrada: " +matricula);

        return 0;
    }

}
