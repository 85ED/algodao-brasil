package com.cotacao.algodao.algodao_brasil;

public enum TipoDoAlgodao {

    Tipo_31_4("Tipo 31.4"),
    Tipo_41_4("Tipo 41-4");

    private final String descricao;

    TipoDoAlgodao(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
