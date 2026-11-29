package br.com.oficinabike.controller;

import br.com.oficinabike.dto.ServicoRequestDTO;
import br.com.oficinabike.dto.ServicoResponseDTO;
import br.com.oficinabike.service.ServicoService;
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
@RequestMapping("/servicos")
@Tag(name = "Serviços", description = "Catálogo dos serviços de mão de obra oferecidos pela oficina")
public class ServicoController {

    private final ServicoService servicoService;

    public ServicoController(ServicoService servicoService) {
        this.servicoService = servicoService;
    }

    @GetMapping
    @Operation(summary = "Lista todos os serviços em ordem alfabética")
    public List<ServicoResponseDTO> listar() {
        return servicoService.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca um serviço pelo id")
    public ServicoResponseDTO buscarPorId(@PathVariable Long id) {
        return servicoService.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Cadastra um serviço no catálogo")
    public ServicoResponseDTO cadastrar(@RequestBody @Valid ServicoRequestDTO dados) {
        return servicoService.cadastrar(dados);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza um serviço do catálogo")
    public ServicoResponseDTO atualizar(@PathVariable Long id, @RequestBody @Valid ServicoRequestDTO dados) {
        return servicoService.atualizar(id, dados);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Exclui um serviço do catálogo")
    public void excluir(@PathVariable Long id) {
        servicoService.excluir(id);
    }
}
