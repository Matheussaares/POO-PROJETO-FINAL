package br.com.oficinabike.dto;

import br.com.oficinabike.entity.Cliente;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.br.CPF;

public record ClienteRequestDTO(

        @Schema(example = "Maria Souza")
        @NotBlank(message = "O nome é obrigatório")
        @Size(max = 100, message = "O nome pode ter no máximo 100 caracteres")
        String nome,

        @Schema(example = "52998224725")
        @NotBlank(message = "O CPF é obrigatório")
        @Pattern(regexp = "\\d{11}", message = "O CPF deve ter 11 números, sem pontos e traço")
        @CPF(message = "O CPF informado não é válido")
        String cpf,

        @Schema(example = "11987654321")
        @NotBlank(message = "O telefone é obrigatório")
        @Pattern(regexp = "\\d{10,11}", message = "O telefone deve ter o DDD e o número, só com números")
        String telefone,

        @Schema(example = "maria.souza@email.com")
        @Email(message = "O e-mail informado não é válido")
        @Size(max = 100, message = "O e-mail pode ter no máximo 100 caracteres")
        String email,

        @NotNull(message = "O endereço é obrigatório")
        @Valid
        EnderecoDTO endereco
) {

    public Cliente paraEntidade() {
        Cliente cliente = new Cliente();
        copiarPara(cliente);
        return cliente;
    }

    public void copiarPara(Cliente cliente) {
        cliente.setNome(nome);
        cliente.setCpf(cpf);
        cliente.setTelefone(telefone);
        cliente.setEmail(email);
        if (cliente.getEndereco() == null) {
            cliente.setEndereco(endereco.paraEntidade());
        } else {
            endereco.copiarPara(cliente.getEndereco());
        }
    }
}
