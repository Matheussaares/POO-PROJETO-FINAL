package br.com.oficinabike.controller;

import br.com.oficinabike.dto.BicicletaResponseDTO;
import br.com.oficinabike.dto.ClienteRequestDTO;
import br.com.oficinabike.dto.ClienteResponseDTO;
import br.com.oficinabike.dto.OrdemServicoResumoDTO;
import br.com.oficinabike.service.BicicletaService;
import br.com.oficinabike.service.ClienteService;
import br.com.oficinabike.service.OrdemServicoService;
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
@RequestMapping("/clientes")
@Tag(name = "Clientes", description = "Cadastro dos clientes da oficina, os donos das bicicletas")
public class ClienteController {

    private final ClienteService clienteService;
    private final BicicletaService bicicletaService;
    private final OrdemServicoService ordemServicoService;

    public ClienteController(ClienteService clienteService, BicicletaService bicicletaService,
            OrdemServicoService ordemServicoService) {
        this.clienteService = clienteService;
        this.bicicletaService = bicicletaService;
        this.ordemServicoService = ordemServicoService;
    }

    @GetMapping
    @Operation(summary = "Lista todos os clientes em ordem alfabética")
    public List<ClienteResponseDTO> listar() {
        return clienteService.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca um cliente pelo id")
    public ClienteResponseDTO buscarPorId(@PathVariable Long id) {
        return clienteService.buscarPorId(id);
    }

    @GetMapping("/{id}/bicicletas")
    @Operation(summary = "Lista as bicicletas de um cliente")
    public List<BicicletaResponseDTO> listarBicicletas(@PathVariable Long id) {
        return bicicletaService.listarPorCliente(id);
    }

    @GetMapping("/{id}/historico")
    @Operation(summary = "Histórico de manutenções do cliente: só data, status, valor total e bicicleta de cada ordem")
    public List<OrdemServicoResumoDTO> listarHistorico(@PathVariable Long id) {
        return ordemServicoService.listarHistoricoDoCliente(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Cadastra um cliente junto com o endereço dele")
    public ClienteResponseDTO cadastrar(@RequestBody @Valid ClienteRequestDTO dados) {
        return clienteService.cadastrar(dados);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza os dados e o endereço de um cliente")
    public ClienteResponseDTO atualizar(@PathVariable Long id, @RequestBody @Valid ClienteRequestDTO dados) {
        return clienteService.atualizar(id, dados);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Exclui um cliente e o endereço dele, se ele não tiver bicicletas cadastradas")
    public void excluir(@PathVariable Long id) {
        clienteService.excluir(id);
    }
}
