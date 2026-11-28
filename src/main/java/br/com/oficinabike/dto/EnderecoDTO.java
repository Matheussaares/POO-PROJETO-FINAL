package br.com.oficinabike.dto;

import br.com.oficinabike.entity.Endereco;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record EnderecoDTO(

        @Schema(example = "Rua das Flores")
        @NotBlank(message = "A rua é obrigatória")
        @Size(max = 120, message = "A rua pode ter no máximo 120 caracteres")
        String rua,

        @Schema(example = "123")
        @NotBlank(message = "O número é obrigatório")
        @Size(max = 10, message = "O número pode ter no máximo 10 caracteres")
        String numero,

        @Schema(example = "Apto 12")
        @Size(max = 60, message = "O complemento pode ter no máximo 60 caracteres")
        String complemento,

        @Schema(example = "Centro")
        @NotBlank(message = "O bairro é obrigatório")
        @Size(max = 60, message = "O bairro pode ter no máximo 60 caracteres")
        String bairro,

        @Schema(example = "São Paulo")
        @NotBlank(message = "A cidade é obrigatória")
        @Size(max = 60, message = "A cidade pode ter no máximo 60 caracteres")
        String cidade,

        @Schema(example = "SP")
        @NotBlank(message = "O estado é obrigatório")
        @Pattern(regexp = "[A-Za-z]{2}", message = "O estado deve ter 2 letras, como SP")
        String estado,

        @Schema(example = "01001000")
        @NotBlank(message = "O CEP é obrigatório")
        @Pattern(regexp = "\\d{8}", message = "O CEP deve ter 8 números, sem traço")
        String cep
) {

    public static EnderecoDTO de(Endereco endereco) {
        return new EnderecoDTO(
                endereco.getRua(),
                endereco.getNumero(),
                endereco.getComplemento(),
                endereco.getBairro(),
                endereco.getCidade(),
                endereco.getEstado(),
                endereco.getCep());
    }

    public Endereco paraEntidade() {
        Endereco endereco = new Endereco();
        copiarPara(endereco);
        return endereco;
    }

    public void copiarPara(Endereco endereco) {
        endereco.setRua(rua);
        endereco.setNumero(numero);
        endereco.setComplemento(complemento);
        endereco.setBairro(bairro);
        endereco.setCidade(cidade);
        endereco.setEstado(estado);
        endereco.setCep(cep);
    }
}
