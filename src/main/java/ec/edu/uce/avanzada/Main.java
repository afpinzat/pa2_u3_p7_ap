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

        // Insertar una persona desde pasaporte (cascada)
        Estudiante estudiante = new Estudiante();
        estudiante.setNombre("Anderson");
        estudiante.setCedula("123456789");
        estudiante.setCorreoInstitucional("afpinzat@uce.edu.ec");
        estudiante.setFechaNacimiento(LocalDate.of(1990, 5, 15));
       
        Matricula matricula = new Matricula();
        matricula.setCodigoMatricula("M-001");
        matricula.setFechaMatricula(LocalDate.now());
        matricula.setEstudiante(estudiante); // Establecer la relación con la persona
        matricula.setEstado("Activo");
      //  this.pasaporteService.insertar(matricula);
         

        Estudiante estudiante2 = new Estudiante();
        estudiante2.setNombre("Fabricio");
        estudiante2.setCedula("987654321");
        estudiante2.setCorreoInstitucional("fabricio@uce.edu.ec");
        estudiante2.setFechaNacimiento(LocalDate.of(1992, 8, 20));
        // this.personaService.insertar(estudiante2); //comento pero debo generar el desencadenamiento en cascada

        Matricula matricula2 = new Matricula();
        matricula2.setCodigoMatricula("M-002");
        matricula2.setFechaMatricula(LocalDate.now());
        matricula2.setEstudiante(estudiante2); // Establecer la relación con la persona
        matricula2.setEstado("Activo");
       // this.pasaporteService.insertar(matricula2);
        
       
        Matricula matricula3 = this.pasaporteService.buscarPorId(1);
        System.out.println("Matricula encontrada: " +matricula3);

        Matricula matricula4 = this.pasaporteService.buscarPorId(2);
        System.out.println("Matricula encontrada: " +matricula4);

        return 0;
    }

}
