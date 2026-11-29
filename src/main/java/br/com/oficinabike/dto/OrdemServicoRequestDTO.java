package br.com.oficinabike.dto;

import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;

public record OrdemServicoRequestDTO(

        @Schema(example = "1")
        @NotNull(message = "O id da bicicleta é obrigatório")
        Long bicicletaId,

        @Schema(example = "1")
        @NotNull(message = "O id do mecânico é obrigatório")
        Long mecanicoId,

        @Schema(example = "Barulho no câmbio e freio traseiro fraco")
        @Size(max = 500, message = "As observações podem ter no máximo 500 caracteres")
        String observacoes,

        @ArraySchema(schema = @Schema(example = "1"))
        List<@NotNull(message = "O id do serviço não pode ser vazio") Long> servicoIds,

        List<@NotNull(message = "A peça não pode ser vazia") @Valid ItemPecaRequestDTO> pecas
) {

    public OrdemServicoRequestDTO {
        servicoIds = servicoIds == null ? List.of() : servicoIds;
        pecas = pecas == null ? List.of() : pecas;
    }
}
