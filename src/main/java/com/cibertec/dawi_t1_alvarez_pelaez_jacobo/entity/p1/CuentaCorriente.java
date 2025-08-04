package com.cibertec.dawi_t1_alvarez_pelaez_jacobo.entity.p1;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


@Entity
@Table(name = "cuentaCorriente")
@Getter
@Setter

public class CuentaCorriente extends CuentaBancaria {

    private double limiteSobregiro;
    private double comisionMensual;


}



