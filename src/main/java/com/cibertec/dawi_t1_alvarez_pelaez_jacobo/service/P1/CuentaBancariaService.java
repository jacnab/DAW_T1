package com.cibertec.dawi_t1_alvarez_pelaez_jacobo.service.P1;

import com.cibertec.dawi_t1_alvarez_pelaez_jacobo.entity.p1.CuentaBancaria;
import com.cibertec.dawi_t1_alvarez_pelaez_jacobo.repository.p1.CuentaBancariaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CuentaBancariaService {

    @Autowired
    private CuentaBancariaRepository cuentaBancariaRepository;

    // Listar todas las cuentas
    public List<CuentaBancaria> listarTodas() {
        return cuentaBancariaRepository.findAll();
    }

    // Obtener una cuenta por ID
    public Optional<CuentaBancaria> obtenerPorId(Long id) {
        return cuentaBancariaRepository.findById(id);
    }

    // Guardar o actualizar una cuenta
    public CuentaBancaria guardar(CuentaBancaria cuenta) {
        return cuentaBancariaRepository.save(cuenta);
    }

    // Eliminar una cuenta por ID
    public void eliminar(Long id) {
        cuentaBancariaRepository.deleteById(id);
    }
}