package com.masterdev.sbkafkaproducer.Controller;

import com.masterdev.sbkafkaproducer.DTO.PagamentoDTO;
import com.masterdev.sbkafkaproducer.Service.PagamentoService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pagamentos")
public class PagamentoController {

    private final PagamentoService service;

    public PagamentoController(PagamentoService service) {
        this.service = service;
    }

    @PostMapping
    public String enviar(@RequestBody PagamentoDTO pagamento) {
        return service.processarPagamento(pagamento);
    }
}
