package br.com.oficinabike.dto;

import br.com.oficinabike.entity.Servico;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record ServicoRequestDTO(

        @Schema(example = "Revisão Geral")
        @NotBlank(message = "O nome é obrigatório")
        @Size(max = 100, message = "O nome pode ter no máximo 100 caracteres")
        String nome,

        @Schema(example = "Limpeza, lubrificação e regulagem de freios e câmbio")
        @Size(max = 255, message = "A descrição pode ter no máximo 255 caracteres")
        String descricao,

        @Schema(example = "120.00")
        @NotNull(message = "O preço é obrigatório")
        @Positive(message = "O preço deve ser maior que zero")
        @Digits(integer = 8, fraction = 2, message = "O preço pode ter no máximo 2 casas decimais")
        BigDecimal preco
) {

    public Servico paraEntidade() {
        Servico servico = new Servico();
        copiarPara(servico);
        return servico;
    }

    public void copiarPara(Servico servico) {
        servico.setNome(nome);
        servico.setDescricao(descricao);
        servico.setPreco(preco);
    }
}
