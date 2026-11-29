package br.com.oficinabike.service;

import br.com.oficinabike.dto.ServicoRequestDTO;
import br.com.oficinabike.dto.ServicoResponseDTO;
import br.com.oficinabike.entity.Servico;
import br.com.oficinabike.exception.RecursoNaoEncontradoException;
import br.com.oficinabike.exception.RegraNegocioException;
import br.com.oficinabike.repository.OrdemServicoRepository;
import br.com.oficinabike.repository.ServicoRepository;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ServicoService {

    private final ServicoRepository servicoRepository;
    private final OrdemServicoRepository ordemServicoRepository;

    public ServicoService(ServicoRepository servicoRepository, OrdemServicoRepository ordemServicoRepository) {
        this.servicoRepository = servicoRepository;
        this.ordemServicoRepository = ordemServicoRepository;
    }

    @Transactional(readOnly = true)
    public List<ServicoResponseDTO> listar() {
        return servicoRepository.findAll(Sort.by("nome")).stream()
                .map(ServicoResponseDTO::de)
                .toList();
    }

    @Transactional(readOnly = true)
    public ServicoResponseDTO buscarPorId(Long id) {
        return ServicoResponseDTO.de(buscarEntidade(id));
    }

    @Transactional
    public ServicoResponseDTO cadastrar(ServicoRequestDTO dados) {
        validarNomeDisponivel(dados.nome(), null);
        Servico servico = servicoRepository.save(dados.paraEntidade());
        return ServicoResponseDTO.de(servico);
    }

    @Transactional
    public ServicoResponseDTO atualizar(Long id, ServicoRequestDTO dados) {
        Servico servico = buscarEntidade(id);
        validarNomeDisponivel(dados.nome(), id);
        dados.copiarPara(servico);
        return ServicoResponseDTO.de(servico);
    }

    @Transactional
    public void excluir(Long id) {
        Servico servico = buscarEntidade(id);
        if (ordemServicoRepository.existsByServicosId(id)) {
            throw new RegraNegocioException("O serviço com id " + id
                    + " não pode ser excluído porque já foi usado em ordens de serviço");
        }
        servicoRepository.delete(servico);
    }

    public Servico buscarEntidade(Long id) {
        return servicoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("serviço", id));
    }

    private void validarNomeDisponivel(String nome, Long idDoProprioServico) {
        boolean nomeEmUso = idDoProprioServico == null
                ? servicoRepository.existsByNomeIgnoreCase(nome)
                : servicoRepository.existsByNomeIgnoreCaseAndIdNot(nome, idDoProprioServico);
        if (nomeEmUso) {
            throw new RegraNegocioException("Já existe um serviço cadastrado com o nome " + nome);
        }
    }
}
