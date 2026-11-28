package br.com.oficinabike.controller;

import br.com.oficinabike.dto.MecanicoRequestDTO;
import br.com.oficinabike.dto.MecanicoResponseDTO;
import br.com.oficinabike.service.MecanicoService;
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
@RequestMapping("/mecanicos")
@Tag(name = "Mecânicos", description = "Cadastro dos mecânicos, os funcionários que fazem os consertos")
public class MecanicoController {

    private final MecanicoService mecanicoService;

    public MecanicoController(MecanicoService mecanicoService) {
        this.mecanicoService = mecanicoService;
    }

    @GetMapping
    @Operation(summary = "Lista todos os mecânicos em ordem alfabética")
    public List<MecanicoResponseDTO> listar() {
        return mecanicoService.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca um mecânico pelo id")
    public MecanicoResponseDTO buscarPorId(@PathVariable Long id) {
        return mecanicoService.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Cadastra um mecânico")
    public MecanicoResponseDTO cadastrar(@RequestBody @Valid MecanicoRequestDTO dados) {
        return mecanicoService.cadastrar(dados);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza os dados de um mecânico")
    public MecanicoResponseDTO atualizar(@PathVariable Long id, @RequestBody @Valid MecanicoRequestDTO dados) {
        return mecanicoService.atualizar(id, dados);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Exclui um mecânico")
    public void excluir(@PathVariable Long id) {
        mecanicoService.excluir(id);
    }
}
