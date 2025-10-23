package com.masterdev.sbkafkaconsumer.Controller;

import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.messaging.handler.annotation.MessageMapping;

@Controller
public class WebSocketController {

    // Acessar o painel no navegador: http://localhost:8082
    @MessageMapping("/hello")
    @SendTo("/topic/messages")
    public String sendMessage(String message) {
        return message;
    }
}
