package com.cibertec.dawi_t1_alvarez_pelaez_jacobo.repository.p2;


import com.cibertec.dawi_t1_alvarez_pelaez_jacobo.entity.p2.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CursoRepository extends JpaRepository<Curso, Long> {

    @Query("SELECT c FROM Curso c WHERE c.nombre LIKE %:nombre%")
    List<Curso> buscarPorNombreParcial(@Param("nombre") String nombre);

    //public List<Curso> findByNombreContaining(String Nombre);
}