package com.masterdev.sbkafkaproducer.DTO;

public class PagamentoDTO {
    private String id;
    private Double valor;
    private String metodo;

    // getters e setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public Double getValor() { return valor; }
    public void setValor(Double valor) { this.valor = valor; }

    public String getMetodo() { return metodo; }
    public void setMetodo(String metodo) { this.metodo = metodo; }
}
