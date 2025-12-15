package com.cotacao.algodao.algodao_brasil;

public class Algodao {

    private TipoDoAlgodao tipo;
    private Double preco;
    private Estados estado;

    public Algodao(TipoDoAlgodao tipo, Double preco, Estados estado) {
        this.tipo = tipo;
        this.preco = preco;
        this.estado = estado;
    }

    public TipoDoAlgodao getTipo() {
        return tipo;
    }

    public void setTipo(TipoDoAlgodao tipo) {
        this.tipo = tipo;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public Estados getEstado() {
        return estado;
    }

    public void setEstado(Estados estado) {
        this.estado = estado;
    }
}
