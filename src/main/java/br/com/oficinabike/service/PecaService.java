package br.com.oficinabike.service;

import br.com.oficinabike.dto.PecaRequestDTO;
import br.com.oficinabike.dto.PecaResponseDTO;
import br.com.oficinabike.entity.Peca;
import br.com.oficinabike.exception.RecursoNaoEncontradoException;
import br.com.oficinabike.exception.RegraNegocioException;
import br.com.oficinabike.repository.OrdemServicoRepository;
import br.com.oficinabike.repository.PecaRepository;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PecaService {

    private final PecaRepository pecaRepository;
    private final OrdemServicoRepository ordemServicoRepository;

    public PecaService(PecaRepository pecaRepository, OrdemServicoRepository ordemServicoRepository) {
        this.pecaRepository = pecaRepository;
        this.ordemServicoRepository = ordemServicoRepository;
    }

    @Transactional(readOnly = true)
    public List<PecaResponseDTO> listar() {
        return pecaRepository.findAll(Sort.by("nome")).stream()
                .map(PecaResponseDTO::de)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<PecaResponseDTO> listarComEstoqueBaixo() {
        return pecaRepository.buscarComEstoqueBaixo().stream()
                .map(PecaResponseDTO::de)
                .toList();
    }

    @Transactional(readOnly = true)
    public PecaResponseDTO buscarPorId(Long id) {
        return PecaResponseDTO.de(buscarEntidade(id));
    }

    @Transactional
    public PecaResponseDTO cadastrar(PecaRequestDTO dados) {
        Peca peca = pecaRepository.save(dados.paraEntidade());
        return PecaResponseDTO.de(peca);
    }

    @Transactional
    public PecaResponseDTO atualizar(Long id, PecaRequestDTO dados) {
        Peca peca = buscarEntidade(id);
        dados.copiarPara(peca);
        return PecaResponseDTO.de(peca);
    }

    @Transactional
    public void excluir(Long id) {
        Peca peca = buscarEntidade(id);
        if (ordemServicoRepository.existsByItensPecaId(id)) {
            throw new RegraNegocioException("A peça com id " + id
                    + " não pode ser excluída porque já foi usada em ordens de serviço");
        }
        pecaRepository.delete(peca);
    }

    public Peca buscarEntidade(Long id) {
        return pecaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("peça", id));
    }
}
