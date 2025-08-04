package com.cibertec.dawi_t1_alvarez_pelaez_jacobo.repository.p1;


import com.cibertec.dawi_t1_alvarez_pelaez_jacobo.entity.p1.CuentaBancaria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CuentaBancariaRepository extends JpaRepository<CuentaBancaria, Long>{

}
