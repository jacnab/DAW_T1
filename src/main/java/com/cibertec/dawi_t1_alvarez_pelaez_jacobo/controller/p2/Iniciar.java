package com.cibertec.dawi_t1_alvarez_pelaez_jacobo.controller.p2;

import com.cibertec.dawi_t1_alvarez_pelaez_jacobo.entity.p2.Curso;
import com.cibertec.dawi_t1_alvarez_pelaez_jacobo.entity.p2.MatriculaVista;
import com.cibertec.dawi_t1_alvarez_pelaez_jacobo.repository.p2.CursoRepository;
import com.cibertec.dawi_t1_alvarez_pelaez_jacobo.repository.p2.MatriculaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class Iniciar implements CommandLineRunner {
    private final CursoRepository cursoRepository;
    private final MatriculaRepository matriculaRepository;

    @Override
        public void run(String... args) throws Exception {
        List<Curso> cursos = cursoRepository.buscarPorNombreParcial("Datos");
        cursos.forEach(c -> System.out.println("Curso: " + c.getNombre() + "Créditos: " + c.getCreditos()));

        List<MatriculaVista> matriculaVistas = matriculaRepository.listarPorEmailAlumno("maria.lopez@email.com");
        matriculaVistas.forEach(m -> System.out.println("Matricula: " + m.getNombre() + " Email: " + m.getEmail()));
    }
}
