package br.com.oficinabike.service;

import br.com.oficinabike.dto.MecanicoRequestDTO;
import br.com.oficinabike.dto.MecanicoResponseDTO;
import br.com.oficinabike.entity.Mecanico;
import br.com.oficinabike.exception.RecursoNaoEncontradoException;
import br.com.oficinabike.exception.RegraNegocioException;
import br.com.oficinabike.repository.MecanicoRepository;
import br.com.oficinabike.repository.OrdemServicoRepository;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MecanicoService {

    private final MecanicoRepository mecanicoRepository;
    private final OrdemServicoRepository ordemServicoRepository;

    public MecanicoService(MecanicoRepository mecanicoRepository, OrdemServicoRepository ordemServicoRepository) {
        this.mecanicoRepository = mecanicoRepository;
        this.ordemServicoRepository = ordemServicoRepository;
    }

    @Transactional(readOnly = true)
    public List<MecanicoResponseDTO> listar() {
        return mecanicoRepository.findAll(Sort.by("nome")).stream()
                .map(MecanicoResponseDTO::de)
                .toList();
    }

    @Transactional(readOnly = true)
    public MecanicoResponseDTO buscarPorId(Long id) {
        return MecanicoResponseDTO.de(buscarEntidade(id));
    }

    @Transactional
    public MecanicoResponseDTO cadastrar(MecanicoRequestDTO dados) {
        validarCpfDisponivel(dados.cpf(), null);
        Mecanico mecanico = mecanicoRepository.save(dados.paraEntidade());
        return MecanicoResponseDTO.de(mecanico);
    }

    @Transactional
    public MecanicoResponseDTO atualizar(Long id, MecanicoRequestDTO dados) {
        Mecanico mecanico = buscarEntidade(id);
        validarCpfDisponivel(dados.cpf(), id);
        dados.copiarPara(mecanico);
        return MecanicoResponseDTO.de(mecanico);
    }

    @Transactional
    public void excluir(Long id) {
        Mecanico mecanico = buscarEntidade(id);
        if (ordemServicoRepository.existsByMecanicoId(id)) {
            throw new RegraNegocioException("O mecânico com id " + id
                    + " não pode ser excluído porque tem ordens de serviço registradas");
        }
        mecanicoRepository.delete(mecanico);
    }

    public Mecanico buscarEntidade(Long id) {
        return mecanicoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("mecânico", id));
    }

    private void validarCpfDisponivel(String cpf, Long idDoProprioMecanico) {
        boolean cpfEmUso = idDoProprioMecanico == null
                ? mecanicoRepository.existsByCpf(cpf)
                : mecanicoRepository.existsByCpfAndIdNot(cpf, idDoProprioMecanico);
        if (cpfEmUso) {
            throw new RegraNegocioException("Já existe um mecânico cadastrado com o CPF " + cpf);
        }
    }
}
