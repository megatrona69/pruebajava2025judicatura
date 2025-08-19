package com.bank.account.controller;

import com.bank.account.exception.SaldoNoDisponibleException;
import com.bank.account.model.Movimiento;
import com.bank.account.service.MovimientoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/movimientos")
public class MovimientoController {
    
    @Autowired
    private MovimientoService movimientoService;
    
    @PostMapping
    public ResponseEntity<?> createMovimiento(@RequestBody Movimiento movimiento) {
        try {
            return ResponseEntity.ok(movimientoService.registrarMovimiento(movimiento));
        } catch (SaldoNoDisponibleException e) {
            return ResponseEntity.badRequest().body("Saldo no disponible");
        }
    }
    
    @GetMapping("/reporte")
    public ResponseEntity<?> generarReporte(
            @RequestParam String clienteId,
            @RequestParam String fechaInicio,
            @RequestParam String fechaFin) {
        return ResponseEntity.ok(movimientoService.generarReporte(clienteId, fechaInicio, fechaFin));
    }
}