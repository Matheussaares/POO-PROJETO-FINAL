package br.com.oficinabike.dto;

import br.com.oficinabike.entity.OrdemServico;
import br.com.oficinabike.entity.enums.StatusOrdemServico;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

public record OrdemServicoResponseDTO(
        Long id,
        LocalDateTime dataAbertura,
        LocalDateTime dataConclusao,
        StatusOrdemServico status,
        String observacoes,
        BigDecimal valorTotal,
        Long bicicletaId,
        String marcaBicicleta,
        String modeloBicicleta,
        Long clienteId,
        String nomeCliente,
        Long mecanicoId,
        String nomeMecanico,
        List<ServicoResponseDTO> servicos,
        List<ItemPecaResponseDTO> pecas
) {

    public static OrdemServicoResponseDTO de(OrdemServico ordem) {
        return new OrdemServicoResponseDTO(
                ordem.getId(),
                ordem.getDataAbertura(),
                ordem.getDataConclusao(),
                ordem.getStatus(),
                ordem.getObservacoes(),
                ordem.getValorTotal(),
                ordem.getBicicleta().getId(),
                ordem.getBicicleta().getMarca(),
                ordem.getBicicleta().getModelo(),
                ordem.getBicicleta().getCliente().getId(),
                ordem.getBicicleta().getCliente().getNome(),
                ordem.getMecanico().getId(),
                ordem.getMecanico().getNome(),
                ordem.getServicos().stream()
                        .map(ServicoResponseDTO::de)
                        .sorted(Comparator.comparing(ServicoResponseDTO::nome))
                        .toList(),
                ordem.getItens().stream()
                        .map(ItemPecaResponseDTO::de)
                        .toList());
    }
}
