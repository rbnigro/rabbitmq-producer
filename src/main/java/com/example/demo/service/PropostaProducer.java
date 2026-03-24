package com.example.demo.service;

import com.example.demo.dto.PropostaDTO;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class PropostaProducer {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Value("${bdmg.exchange.name}")
    private String exchange;

    public void enviarSolicitacao(PropostaDTO proposta) {
        String routingKey = "proposta.solicitada.key";
        rabbitTemplate.convertAndSend(exchange, routingKey, proposta);
        System.out.println("Proposta enviada para análise: " + proposta.getProtocolo());
    }

}
