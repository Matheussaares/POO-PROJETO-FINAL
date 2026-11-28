package br.com.oficinabike.controller;

import br.com.oficinabike.dto.PecaRequestDTO;
import br.com.oficinabike.dto.PecaResponseDTO;
import br.com.oficinabike.service.PecaService;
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
@RequestMapping("/pecas")
@Tag(name = "Peças", description = "Cadastro e controle de estoque das peças")
public class PecaController {

    private final PecaService pecaService;

    public PecaController(PecaService pecaService) {
        this.pecaService = pecaService;
    }

    @GetMapping
    @Operation(summary = "Lista todas as peças em ordem alfabética")
    public List<PecaResponseDTO> listar() {
        return pecaService.listar();
    }

    @GetMapping("/estoque-baixo")
    @Operation(summary = "Lista as peças com estoque igual ou abaixo do estoque mínimo")
    public List<PecaResponseDTO> listarComEstoqueBaixo() {
        return pecaService.listarComEstoqueBaixo();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca uma peça pelo id")
    public PecaResponseDTO buscarPorId(@PathVariable Long id) {
        return pecaService.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Cadastra uma peça no estoque")
    public PecaResponseDTO cadastrar(@RequestBody @Valid PecaRequestDTO dados) {
        return pecaService.cadastrar(dados);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza os dados e a quantidade em estoque de uma peça")
    public PecaResponseDTO atualizar(@PathVariable Long id, @RequestBody @Valid PecaRequestDTO dados) {
        return pecaService.atualizar(id, dados);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Exclui uma peça")
    public void excluir(@PathVariable Long id) {
        pecaService.excluir(id);
    }
}
