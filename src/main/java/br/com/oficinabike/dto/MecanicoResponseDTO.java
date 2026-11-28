package br.com.oficinabike.dto;

import br.com.oficinabike.entity.Mecanico;

public record MecanicoResponseDTO(
        Long id,
        String nome,
        String cpf,
        String telefone,
        String email,
        String especialidade
) {

    public static MecanicoResponseDTO de(Mecanico mecanico) {
        return new MecanicoResponseDTO(
                mecanico.getId(),
                mecanico.getNome(),
                mecanico.getCpf(),
                mecanico.getTelefone(),
                mecanico.getEmail(),
                mecanico.getEspecialidade());
    }
}
