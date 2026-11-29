package br.com.oficinabike.entity.enums;

public enum StatusOrdemServico {
    ABERTA,
    EM_ANDAMENTO,
    CONCLUIDA,
    CANCELADA;

    public boolean permiteAlteracao() {
        return this == ABERTA || this == EM_ANDAMENTO;
    }
}
