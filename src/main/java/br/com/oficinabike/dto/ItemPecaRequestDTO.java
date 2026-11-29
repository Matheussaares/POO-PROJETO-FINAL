package br.com.oficinabike.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ItemPecaRequestDTO(

        @Schema(example = "1")
        @NotNull(message = "O id da peça é obrigatório")
        Long pecaId,

        @Schema(example = "2")
        @NotNull(message = "A quantidade da peça é obrigatória")
        @Positive(message = "A quantidade da peça deve ser maior que zero")
        Integer quantidade
) {
}
