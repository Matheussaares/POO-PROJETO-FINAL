package br.com.oficinabike.service;

import br.com.oficinabike.dto.BicicletaRequestDTO;
import br.com.oficinabike.dto.BicicletaResponseDTO;
import br.com.oficinabike.entity.Bicicleta;
import br.com.oficinabike.entity.Cliente;
import br.com.oficinabike.exception.RecursoNaoEncontradoException;
import br.com.oficinabike.exception.RegraNegocioException;
import br.com.oficinabike.repository.BicicletaRepository;
import br.com.oficinabike.repository.OrdemServicoRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BicicletaService {

    private final BicicletaRepository bicicletaRepository;
    private final OrdemServicoRepository ordemServicoRepository;
    private final ClienteService clienteService;

    public BicicletaService(BicicletaRepository bicicletaRepository, OrdemServicoRepository ordemServicoRepository,
            ClienteService clienteService) {
        this.bicicletaRepository = bicicletaRepository;
        this.ordemServicoRepository = ordemServicoRepository;
        this.clienteService = clienteService;
    }

    @Transactional(readOnly = true)
    public List<BicicletaResponseDTO> listar() {
        return bicicletaRepository.buscarTodasComDono().stream()
                .map(BicicletaResponseDTO::de)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<BicicletaResponseDTO> listarPorCliente(Long clienteId) {
        Cliente cliente = clienteService.buscarEntidade(clienteId);
        return cliente.getBicicletas().stream()
                .map(BicicletaResponseDTO::de)
                .toList();
    }

    @Transactional(readOnly = true)
    public BicicletaResponseDTO buscarPorId(Long id) {
        return BicicletaResponseDTO.de(buscarEntidade(id));
    }

    @Transactional
    public BicicletaResponseDTO cadastrar(BicicletaRequestDTO dados) {
        Cliente dono = clienteService.buscarEntidade(dados.clienteId());
        Bicicleta bicicleta = bicicletaRepository.save(dados.paraEntidade(dono));
        return BicicletaResponseDTO.de(bicicleta);
    }

    @Transactional
    public BicicletaResponseDTO atualizar(Long id, BicicletaRequestDTO dados) {
        Bicicleta bicicleta = buscarEntidade(id);
        Cliente dono = clienteService.buscarEntidade(dados.clienteId());
        dados.copiarPara(bicicleta, dono);
        return BicicletaResponseDTO.de(bicicleta);
    }

    @Transactional
    public void excluir(Long id) {
        Bicicleta bicicleta = buscarEntidade(id);
        if (ordemServicoRepository.existsByBicicletaId(id)) {
            throw new RegraNegocioException("A bicicleta com id " + id
                    + " não pode ser excluída porque tem ordens de serviço registradas");
        }
        bicicletaRepository.delete(bicicleta);
    }

    public Bicicleta buscarEntidade(Long id) {
        return bicicletaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("bicicleta", id));
    }
}
