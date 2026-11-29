package br.com.oficinabike.dto;

import br.com.oficinabike.entity.ItemPeca;
import java.math.BigDecimal;

public record ItemPecaResponseDTO(
        Long pecaId,
        String nomePeca,
        Integer quantidade,
        BigDecimal precoUnitario,
        BigDecimal subtotal
) {

    public static ItemPecaResponseDTO de(ItemPeca item) {
        return new ItemPecaResponseDTO(
                item.getPeca().getId(),
                item.getPeca().getNome(),
                item.getQuantidade(),
                item.getPrecoUnitario(),
                item.getSubtotal());
    }
}
