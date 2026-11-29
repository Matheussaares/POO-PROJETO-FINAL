package br.com.oficinabike.dto;

import br.com.oficinabike.entity.Bicicleta;
import br.com.oficinabike.entity.Cliente;
import br.com.oficinabike.entity.enums.TipoCubo;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record BicicletaRequestDTO(

        @Schema(example = "Caloi")
        @NotBlank(message = "A marca é obrigatória")
        @Size(max = 60, message = "A marca pode ter no máximo 60 caracteres")
        String marca,

        @Schema(example = "Explorer Sport")
        @NotBlank(message = "O modelo é obrigatório")
        @Size(max = 80, message = "O modelo pode ter no máximo 80 caracteres")
        String modelo,

        @Schema(example = "Preta")
        @Size(max = 30, message = "A cor pode ter no máximo 30 caracteres")
        String cor,

        @Schema(example = "29")
        @NotBlank(message = "O aro é obrigatório")
        @Size(max = 10, message = "O aro pode ter no máximo 10 caracteres")
        String aro,

        @Schema(example = "M")
        @NotBlank(message = "O tamanho do quadro é obrigatório")
        @Size(max = 10, message = "O tamanho do quadro pode ter no máximo 10 caracteres")
        String tamanhoQuadro,

        @Schema(example = "K7")
        @NotNull(message = "O tipo de cubo é obrigatório: K7 ou CATRACA")
        TipoCubo tipoCubo,

        @Schema(example = "1")
        @NotNull(message = "O id do cliente dono da bicicleta é obrigatório")
        Long clienteId
) {

    public Bicicleta paraEntidade(Cliente dono) {
        Bicicleta bicicleta = new Bicicleta();
        copiarPara(bicicleta, dono);
        return bicicleta;
    }

    public void copiarPara(Bicicleta bicicleta, Cliente dono) {
        bicicleta.setMarca(marca);
        bicicleta.setModelo(modelo);
        bicicleta.setCor(cor);
        bicicleta.setAro(aro);
        bicicleta.setTamanhoQuadro(tamanhoQuadro);
        bicicleta.setTipoCubo(tipoCubo);
        bicicleta.setCliente(dono);
    }
}
