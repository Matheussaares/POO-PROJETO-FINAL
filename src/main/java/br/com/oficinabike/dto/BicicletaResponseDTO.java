package br.com.oficinabike.dto;

import br.com.oficinabike.entity.Bicicleta;
import br.com.oficinabike.entity.enums.TipoCubo;

public record BicicletaResponseDTO(
        Long id,
        String marca,
        String modelo,
        String cor,
        String aro,
        String tamanhoQuadro,
        TipoCubo tipoCubo,
        Long clienteId,
        String nomeCliente
) {

    public static BicicletaResponseDTO de(Bicicleta bicicleta) {
        return new BicicletaResponseDTO(
                bicicleta.getId(),
                bicicleta.getMarca(),
                bicicleta.getModelo(),
                bicicleta.getCor(),
                bicicleta.getAro(),
                bicicleta.getTamanhoQuadro(),
                bicicleta.getTipoCubo(),
                bicicleta.getCliente().getId(),
                bicicleta.getCliente().getNome());
    }
}
