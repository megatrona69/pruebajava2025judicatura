package com.bank.account.service;

import com.bank.client.model.Cliente;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class ClienteEventConsumer {

    @RabbitListener(queues = "cliente-creado-queue")
    public void receiveClienteCreado(Cliente cliente) {
        System.out.println("Cliente recibido para sincronización: " + cliente.getNombre());
        // Aquí iría la lógica para sincronizar clientes entre microservicios
    }
}