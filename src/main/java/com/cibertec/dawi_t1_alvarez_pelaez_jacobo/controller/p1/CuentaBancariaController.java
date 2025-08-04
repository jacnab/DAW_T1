package com.cibertec.dawi_t1_alvarez_pelaez_jacobo.controller.p1;

import com.cibertec.dawi_t1_alvarez_pelaez_jacobo.entity.p1.CuentaBancaria;
import com.cibertec.dawi_t1_alvarez_pelaez_jacobo.service.P1.CuentaBancariaService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cuentas")
public class CuentaBancariaController {

    @Autowired
    private CuentaBancariaService service;

    @GetMapping
    public List<CuentaBancaria> listar() {
        return service.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CuentaBancaria> obtener(@PathVariable Long id) {
        return service.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public CuentaBancaria crear(@RequestBody CuentaBancaria cuenta) {
        return service.guardar(cuenta);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}