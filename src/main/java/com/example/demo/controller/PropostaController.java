package com.example.demo.controller;

import com.example.demo.dto.PropostaDTO;
import com.example.demo.service.PropostaProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/propostas")
public class PropostaController {

    @Autowired
    private PropostaProducer producer;

    @PostMapping
    public ResponseEntity<String> enviarProposta(@RequestBody PropostaDTO proposta) {
        producer.enviarSolicitacao(proposta);

        return ResponseEntity.ok("Proposta enviada para o RabbitMQ com sucesso!");
    }
}
