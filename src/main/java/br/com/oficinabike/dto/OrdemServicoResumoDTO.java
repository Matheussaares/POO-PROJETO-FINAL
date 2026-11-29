package br.com.oficinabike.dto;

import br.com.oficinabike.entity.enums.StatusOrdemServico;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "Resumo leve de uma ordem de serviço, sem os dados de peças, serviços e mecânico")
public record OrdemServicoResumoDTO(
        Long id,
        LocalDateTime dataAbertura,
        StatusOrdemServico status,
        BigDecimal valorTotal,
        String marcaBicicleta,
        String modeloBicicleta
) {
}
