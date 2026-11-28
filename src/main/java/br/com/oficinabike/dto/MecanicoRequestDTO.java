package br.com.oficinabike.dto;

import br.com.oficinabike.entity.Mecanico;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.br.CPF;

public record MecanicoRequestDTO(

        @Schema(example = "João Pereira")
        @NotBlank(message = "O nome é obrigatório")
        @Size(max = 100, message = "O nome pode ter no máximo 100 caracteres")
        String nome,

        @Schema(example = "11144477735")
        @NotBlank(message = "O CPF é obrigatório")
        @Pattern(regexp = "\\d{11}", message = "O CPF deve ter 11 números, sem pontos e traço")
        @CPF(message = "O CPF informado não é válido")
        String cpf,

        @Schema(example = "11976543210")
        @NotBlank(message = "O telefone é obrigatório")
        @Pattern(regexp = "\\d{10,11}", message = "O telefone deve ter o DDD e o número, só com números")
        String telefone,

        @Schema(example = "joao.pereira@oficina.com")
        @Email(message = "O e-mail informado não é válido")
        @Size(max = 100, message = "O e-mail pode ter no máximo 100 caracteres")
        String email,

        @Schema(example = "Suspensão")
        @NotBlank(message = "A especialidade é obrigatória")
        @Size(max = 60, message = "A especialidade pode ter no máximo 60 caracteres")
        String especialidade
) {

    public Mecanico paraEntidade() {
        Mecanico mecanico = new Mecanico();
        copiarPara(mecanico);
        return mecanico;
    }

    public void copiarPara(Mecanico mecanico) {
        mecanico.setNome(nome);
        mecanico.setCpf(cpf);
        mecanico.setTelefone(telefone);
        mecanico.setEmail(email);
        mecanico.setEspecialidade(especialidade);
    }
}
