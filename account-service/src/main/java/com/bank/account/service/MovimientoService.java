package com.bank.account.service;

import com.bank.account.exception.SaldoNoDisponibleException;
import com.bank.account.model.Cuenta;
import com.bank.account.model.Movimiento;
import com.bank.account.repository.CuentaRepository;
import com.bank.account.repository.MovimientoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class MovimientoService {

    @Autowired
    private MovimientoRepository movimientoRepository;

    @Autowired
    private CuentaRepository cuentaRepository;

    @Transactional
    public Movimiento registrarMovimiento(Movimiento movimiento) throws SaldoNoDisponibleException {
        Cuenta cuenta = movimiento.getCuenta();
        BigDecimal nuevoSaldo = cuenta.getSaldoInicial().add(movimiento.getValor());
        
        if (nuevoSaldo.compareTo(BigDecimal.ZERO) < 0) {
            throw new SaldoNoDisponibleException("Saldo no disponible para esta transacción");
        }
        
        movimiento.setFecha(LocalDate.now());
        movimiento.setSaldo(nuevoSaldo);
        cuenta.setSaldoInicial(nuevoSaldo);
        
        cuentaRepository.save(cuenta);
        return movimientoRepository.save(movimiento);
    }

    public List<Movimiento> generarReporte(String clienteId, String fechaInicio, String fechaFin) {
        LocalDate inicio = LocalDate.parse(fechaInicio);
        LocalDate fin = LocalDate.parse(fechaFin);
        
        return movimientoRepository.findByCuentaClienteIdAndFechaBetween(clienteId, inicio, fin);
    }
}