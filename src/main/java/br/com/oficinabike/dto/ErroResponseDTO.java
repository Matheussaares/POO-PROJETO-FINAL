package br.com.oficinabike.dto;

import java.time.LocalDateTime;
import java.util.List;

public record ErroResponseDTO(
        int status,
        String mensagem,
        LocalDateTime dataHora,
        List<CampoInvalido> campos
) {

    public record CampoInvalido(String campo, String mensagem) {
    }

    public static ErroResponseDTO de(int status, String mensagem) {
        return new ErroResponseDTO(status, mensagem, LocalDateTime.now(), List.of());
    }

    public static ErroResponseDTO de(int status, String mensagem, List<CampoInvalido> campos) {
        return new ErroResponseDTO(status, mensagem, LocalDateTime.now(), campos);
    }
}
