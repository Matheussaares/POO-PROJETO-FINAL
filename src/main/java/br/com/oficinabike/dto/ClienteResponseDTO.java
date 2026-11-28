package br.com.oficinabike.dto;

import br.com.oficinabike.entity.Cliente;
import java.time.LocalDate;

public record ClienteResponseDTO(
        Long id,
        String nome,
        String cpf,
        String telefone,
        String email,
        LocalDate dataCadastro,
        EnderecoDTO endereco
) {

    public static ClienteResponseDTO de(Cliente cliente) {
        return new ClienteResponseDTO(
                cliente.getId(),
                cliente.getNome(),
                cliente.getCpf(),
                cliente.getTelefone(),
                cliente.getEmail(),
                cliente.getDataCadastro(),
                EnderecoDTO.de(cliente.getEndereco()));
    }
}
