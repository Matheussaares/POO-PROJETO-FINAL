package br.com.oficinabike.service;

import br.com.oficinabike.dto.ItemPecaRequestDTO;
import br.com.oficinabike.dto.OrdemServicoAtualizacaoDTO;
import br.com.oficinabike.dto.OrdemServicoRequestDTO;
import br.com.oficinabike.dto.OrdemServicoResponseDTO;
import br.com.oficinabike.dto.OrdemServicoResumoDTO;
import br.com.oficinabike.entity.Bicicleta;
import br.com.oficinabike.entity.Mecanico;
import br.com.oficinabike.entity.OrdemServico;
import br.com.oficinabike.entity.Peca;
import br.com.oficinabike.entity.Servico;
import br.com.oficinabike.exception.RecursoNaoEncontradoException;
import br.com.oficinabike.repository.OrdemServicoRepository;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrdemServicoService {

    private final OrdemServicoRepository ordemServicoRepository;
    private final ClienteService clienteService;
    private final BicicletaService bicicletaService;
    private final MecanicoService mecanicoService;
    private final ServicoService servicoService;
    private final PecaService pecaService;

    public OrdemServicoService(OrdemServicoRepository ordemServicoRepository, ClienteService clienteService,
            BicicletaService bicicletaService, MecanicoService mecanicoService, ServicoService servicoService,
            PecaService pecaService) {
        this.ordemServicoRepository = ordemServicoRepository;
        this.clienteService = clienteService;
        this.bicicletaService = bicicletaService;
        this.mecanicoService = mecanicoService;
        this.servicoService = servicoService;
        this.pecaService = pecaService;
    }

    @Transactional(readOnly = true)
    public List<OrdemServicoResumoDTO> listar() {
        return ordemServicoRepository.buscarResumos();
    }

    @Transactional(readOnly = true)
    public List<OrdemServicoResumoDTO> listarHistoricoDoCliente(Long clienteId) {
        clienteService.buscarEntidade(clienteId);
        return ordemServicoRepository.buscarHistoricoDoCliente(clienteId);
    }

    @Transactional(readOnly = true)
    public OrdemServicoResponseDTO buscarPorId(Long id) {
        return OrdemServicoResponseDTO.de(buscarEntidade(id));
    }

    @Transactional
    public OrdemServicoResponseDTO abrir(OrdemServicoRequestDTO dados) {
        Bicicleta bicicleta = bicicletaService.buscarEntidade(dados.bicicletaId());
        Mecanico mecanico = mecanicoService.buscarEntidade(dados.mecanicoId());
        OrdemServico ordem = new OrdemServico(bicicleta, mecanico, dados.observacoes());
        ordem.substituirServicos(buscarServicos(dados.servicoIds()));
        ordem.substituirPecas(buscarPecas(dados.pecas()));
        return OrdemServicoResponseDTO.de(ordemServicoRepository.save(ordem));
    }

    @Transactional
    public OrdemServicoResponseDTO atualizar(Long id, OrdemServicoAtualizacaoDTO dados) {
        OrdemServico ordem = buscarEntidade(id);
        Mecanico mecanico = mecanicoService.buscarEntidade(dados.mecanicoId());
        ordem.alterarAtendimento(mecanico, dados.observacoes());
        ordem.substituirServicos(buscarServicos(dados.servicoIds()));
        ordem.substituirPecas(buscarPecas(dados.pecas()));
        return OrdemServicoResponseDTO.de(ordem);
    }

    @Transactional
    public OrdemServicoResponseDTO iniciar(Long id) {
        OrdemServico ordem = buscarEntidade(id);
        ordem.iniciar();
        return OrdemServicoResponseDTO.de(ordem);
    }

    @Transactional
    public OrdemServicoResponseDTO concluir(Long id) {
        OrdemServico ordem = buscarEntidade(id);
        ordem.concluir();
        return OrdemServicoResponseDTO.de(ordem);
    }

    @Transactional
    public OrdemServicoResponseDTO cancelar(Long id) {
        OrdemServico ordem = buscarEntidade(id);
        ordem.cancelar();
        return OrdemServicoResponseDTO.de(ordem);
    }

    @Transactional
    public void excluir(Long id) {
        OrdemServico ordem = buscarEntidade(id);
        ordem.verificarSePodeSerExcluida();
        ordemServicoRepository.delete(ordem);
    }

    public OrdemServico buscarEntidade(Long id) {
        return ordemServicoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("ordem de serviço", id));
    }

    private List<Servico> buscarServicos(List<Long> servicoIds) {
        return servicoIds.stream()
                .distinct()
                .map(servicoService::buscarEntidade)
                .toList();
    }

    private Map<Peca, Integer> buscarPecas(List<ItemPecaRequestDTO> pecasSolicitadas) {
        Map<Long, Integer> quantidadePorPecaId = new LinkedHashMap<>();
        pecasSolicitadas.forEach(item -> quantidadePorPecaId.merge(item.pecaId(), item.quantidade(), Integer::sum));
        Map<Peca, Integer> quantidadePorPeca = new LinkedHashMap<>();
        quantidadePorPecaId.forEach((pecaId, quantidade) ->
                quantidadePorPeca.put(pecaService.buscarEntidade(pecaId), quantidade));
        return quantidadePorPeca;
    }
}
