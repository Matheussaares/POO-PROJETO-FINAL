package br.com.oficinabike.dto;

import br.com.oficinabike.entity.Peca;
import java.math.BigDecimal;

public record PecaResponseDTO(
        Long id,
        String nome,
        String marca,
        BigDecimal preco,
        Integer quantidadeEstoque,
        Integer estoqueMinimo,
        boolean estoqueBaixo
) {

    public static PecaResponseDTO de(Peca peca) {
        return new PecaResponseDTO(
                peca.getId(),
                peca.getNome(),
                peca.getMarca(),
                peca.getPreco(),
                peca.getQuantidadeEstoque(),
                peca.getEstoqueMinimo(),
                peca.isEstoqueBaixo());
    }
}
