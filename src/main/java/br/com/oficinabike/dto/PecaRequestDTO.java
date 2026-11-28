package br.com.oficinabike.dto;

import br.com.oficinabike.entity.Peca;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record PecaRequestDTO(

        @Schema(example = "Corrente 11 velocidades")
        @NotBlank(message = "O nome é obrigatório")
        @Size(max = 100, message = "O nome pode ter no máximo 100 caracteres")
        String nome,

        @Schema(example = "Shimano")
        @Size(max = 60, message = "A marca pode ter no máximo 60 caracteres")
        String marca,

        @Schema(example = "189.90")
        @NotNull(message = "O preço é obrigatório")
        @Positive(message = "O preço deve ser maior que zero")
        @Digits(integer = 8, fraction = 2, message = "O preço pode ter no máximo 2 casas decimais")
        BigDecimal preco,

        @Schema(example = "10")
        @NotNull(message = "A quantidade em estoque é obrigatória")
        @PositiveOrZero(message = "A quantidade em estoque não pode ser negativa")
        Integer quantidadeEstoque,

        @Schema(example = "3")
        @NotNull(message = "O estoque mínimo é obrigatório")
        @PositiveOrZero(message = "O estoque mínimo não pode ser negativo")
        Integer estoqueMinimo
) {

    public Peca paraEntidade() {
        Peca peca = new Peca();
        copiarPara(peca);
        return peca;
    }

    public void copiarPara(Peca peca) {
        peca.setNome(nome);
        peca.setMarca(marca);
        peca.setPreco(preco);
        peca.setQuantidadeEstoque(quantidadeEstoque);
        peca.setEstoqueMinimo(estoqueMinimo);
    }
}
