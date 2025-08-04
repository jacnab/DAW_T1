package com.cibertec.dawi_t1_alvarez_pelaez_jacobo.repository.p2;

import com.cibertec.dawi_t1_alvarez_pelaez_jacobo.entity.p2.Matricula;
import com.cibertec.dawi_t1_alvarez_pelaez_jacobo.entity.p2.MatriculaVista;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MatriculaRepository extends JpaRepository<Matricula, Long>{

    @Query("SELECT new com.cibertec.dawi_t1_alvarez_pelaez_jacobo.entity.p2.MatriculaVista (c.nombre, a.email) FROM Matricula m " +
            "JOIN m.alumno a " +
            "JOIN m.curso c " +
            "WHERE a.email = :email")
    List<MatriculaVista> listarPorEmailAlumno(@Param("email") String email);

}
