package com.bank.client.service;

import com.bank.client.model.Cliente;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClienteEventPublisher {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void publishClienteCreado(Cliente cliente) {
        rabbitTemplate.convertAndSend(
            "cliente-creado-exchange",
            "cliente.creado",
            cliente
        );
    }
}