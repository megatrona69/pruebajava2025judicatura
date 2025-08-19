package com.bank.account.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
    public static final String CLIENTE_CREADO_QUEUE = "cliente-creado-queue";
    
    @Bean
    public Queue queue() {
        return new Queue(CLIENTE_CREADO_QUEUE);
    }
}