package br.com.oficinabike.controller;

import br.com.oficinabike.dto.OrdemServicoAtualizacaoDTO;
import br.com.oficinabike.dto.OrdemServicoRequestDTO;
import br.com.oficinabike.dto.OrdemServicoResponseDTO;
import br.com.oficinabike.dto.OrdemServicoResumoDTO;
import br.com.oficinabike.service.OrdemServicoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ordens-servico")
@Tag(name = "Ordens de Serviço", description = "Atendimentos da oficina: serviços feitos e peças usadas em cada bicicleta")
public class OrdemServicoController {

    private final OrdemServicoService ordemServicoService;

    public OrdemServicoController(OrdemServicoService ordemServicoService) {
        this.ordemServicoService = ordemServicoService;
    }

    @GetMapping
    @Operation(summary = "Lista o resumo de todas as ordens de serviço, das mais novas para as mais antigas")
    public List<OrdemServicoResumoDTO> listar() {
        return ordemServicoService.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Mostra todos os detalhes de uma ordem de serviço, com serviços e peças")
    public OrdemServicoResponseDTO buscarPorId(@PathVariable Long id) {
        return ordemServicoService.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Abre uma ordem de serviço para uma bicicleta")
    public OrdemServicoResponseDTO abrir(@RequestBody @Valid OrdemServicoRequestDTO dados) {
        return ordemServicoService.abrir(dados);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Altera o mecânico, as observações, os serviços e as peças de uma ordem aberta ou em andamento")
    public OrdemServicoResponseDTO atualizar(@PathVariable Long id, @RequestBody @Valid OrdemServicoAtualizacaoDTO dados) {
        return ordemServicoService.atualizar(id, dados);
    }

    @PatchMapping("/{id}/iniciar")
    @Operation(summary = "Coloca uma ordem ABERTA em andamento")
    public OrdemServicoResponseDTO iniciar(@PathVariable Long id) {
        return ordemServicoService.iniciar(id);
    }

    @PatchMapping("/{id}/concluir")
    @Operation(summary = "Conclui a ordem e tira as peças usadas do estoque, se houver estoque suficiente para todas")
    public OrdemServicoResponseDTO concluir(@PathVariable Long id) {
        return ordemServicoService.concluir(id);
    }

    @PatchMapping("/{id}/cancelar")
    @Operation(summary = "Cancela uma ordem aberta ou em andamento")
    public OrdemServicoResponseDTO cancelar(@PathVariable Long id) {
        return ordemServicoService.cancelar(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Exclui uma ordem de serviço que não foi concluída")
    public void excluir(@PathVariable Long id) {
        ordemServicoService.excluir(id);
    }
}
