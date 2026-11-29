package br.com.oficinabike.dto;

import br.com.oficinabike.entity.Servico;
import java.math.BigDecimal;

public record ServicoResponseDTO(
        Long id,
        String nome,
        String descricao,
        BigDecimal preco
) {

    public static ServicoResponseDTO de(Servico servico) {
        return new ServicoResponseDTO(
                servico.getId(),
                servico.getNome(),
                servico.getDescricao(),
                servico.getPreco());
    }
}
