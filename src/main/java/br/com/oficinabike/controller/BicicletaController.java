package br.com.oficinabike.controller;

import br.com.oficinabike.dto.BicicletaRequestDTO;
import br.com.oficinabike.dto.BicicletaResponseDTO;
import br.com.oficinabike.service.BicicletaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/bicicletas")
@Tag(name = "Bicicletas", description = "Cadastro das bicicletas, cada uma ligada ao cliente dono dela")
public class BicicletaController {

    private final BicicletaService bicicletaService;

    public BicicletaController(BicicletaService bicicletaService) {
        this.bicicletaService = bicicletaService;
    }

    @GetMapping
    @Operation(summary = "Lista todas as bicicletas com o nome do dono")
    public List<BicicletaResponseDTO> listar() {
        return bicicletaService.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca uma bicicleta pelo id")
    public BicicletaResponseDTO buscarPorId(@PathVariable Long id) {
        return bicicletaService.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Cadastra uma bicicleta para um cliente")
    public BicicletaResponseDTO cadastrar(@RequestBody @Valid BicicletaRequestDTO dados) {
        return bicicletaService.cadastrar(dados);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza os dados de uma bicicleta, inclusive o dono")
    public BicicletaResponseDTO atualizar(@PathVariable Long id, @RequestBody @Valid BicicletaRequestDTO dados) {
        return bicicletaService.atualizar(id, dados);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Exclui uma bicicleta")
    public void excluir(@PathVariable Long id) {
        bicicletaService.excluir(id);
    }
}
