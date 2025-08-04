package com.cibertec.dawi_t1_alvarez_pelaez_jacobo.entity.p1;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = "cuentaBancaria")
@Getter
@Setter
@ToString

public class CuentaBancaria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cuentaBancaria_Id")
    private Long cuentaBancariaId;

    @Column(name = "numeroCuenta")
    private String numeroCuenta;

    @Column(name = "saldo")
    private double saldo;

}
