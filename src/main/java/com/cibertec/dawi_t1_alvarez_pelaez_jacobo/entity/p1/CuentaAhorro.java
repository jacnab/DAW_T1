package com.cibertec.dawi_t1_alvarez_pelaez_jacobo.entity.p1;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "cuentaAhorro")
@Getter
@Setter

public class CuentaAhorro extends CuentaBancaria {

    private double tasaInteres;
    private double retirosPermitidos;

}
