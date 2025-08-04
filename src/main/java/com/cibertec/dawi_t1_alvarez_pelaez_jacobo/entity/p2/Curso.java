package com.cibertec.dawi_t1_alvarez_pelaez_jacobo.entity.p2;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "curso")
@Getter
@Setter

public class Curso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long cursoId;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "creditos")
    private int creditos;

}
