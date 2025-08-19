package com.bank.client.service;

import com.bank.client.model.Cliente;
import com.bank.client.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private ClienteEventPublisher eventPublisher;

    public List<Cliente> findAll() {
        return clienteRepository.findAll();
    }

    public Optional<Cliente> findById(Long id) {
        return clienteRepository.findById(id);
    }

    public Cliente save(Cliente cliente) {
        Cliente saved = clienteRepository.save(cliente);
        eventPublisher.publishClienteCreado(saved); // Notificar al otro microservicio
        return saved;
    }

    public Cliente update(Long id, Cliente clienteDetails) {
        return clienteRepository.findById(id)
                .map(cliente -> {
                    cliente.setClienteId(clienteDetails.getClienteId());
                    cliente.setContrasena(clienteDetails.getContrasena());
                    cliente.setEstado(clienteDetails.isEstado());
                    return clienteRepository.save(cliente);
                })
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    }

    public void delete(Long id) {
        clienteRepository.deleteById(id);
    }
}