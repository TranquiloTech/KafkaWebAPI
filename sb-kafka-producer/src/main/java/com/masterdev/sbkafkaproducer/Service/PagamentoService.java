package com.masterdev.sbkafkaproducer.Service;

import com.masterdev.sbkafkaproducer.DTO.PagamentoDTO;
import com.masterdev.sbkafkaproducer.Producer.PagamentoProducer;
import org.springframework.stereotype.Service;

@Service
public class PagamentoService {
    private final PagamentoProducer producer;

    public PagamentoService(PagamentoProducer producer) {
        this.producer = producer;
    }

    public String processarPagamento(PagamentoDTO pagamento) {
        try {
            return producer.enviar(pagamento);
        } catch (Exception e) {
            return ">>>> Erro ao enviar pagamento: " + e.getMessage();
        }
    }
}
