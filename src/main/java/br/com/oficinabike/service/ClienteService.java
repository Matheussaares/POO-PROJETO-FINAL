package br.com.oficinabike.service;

import br.com.oficinabike.dto.ClienteRequestDTO;
import br.com.oficinabike.dto.ClienteResponseDTO;
import br.com.oficinabike.entity.Cliente;
import br.com.oficinabike.exception.RecursoNaoEncontradoException;
import br.com.oficinabike.exception.RegraNegocioException;
import br.com.oficinabike.repository.ClienteRepository;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Transactional(readOnly = true)
    public List<ClienteResponseDTO> listar() {
        return clienteRepository.findAll(Sort.by("nome")).stream()
                .map(ClienteResponseDTO::de)
                .toList();
    }

    @Transactional(readOnly = true)
    public ClienteResponseDTO buscarPorId(Long id) {
        return ClienteResponseDTO.de(buscarEntidade(id));
    }

    @Transactional
    public ClienteResponseDTO cadastrar(ClienteRequestDTO dados) {
        validarCpfDisponivel(dados.cpf(), null);
        Cliente cliente = clienteRepository.save(dados.paraEntidade());
        return ClienteResponseDTO.de(cliente);
    }

    @Transactional
    public ClienteResponseDTO atualizar(Long id, ClienteRequestDTO dados) {
        Cliente cliente = buscarEntidade(id);
        validarCpfDisponivel(dados.cpf(), id);
        dados.copiarPara(cliente);
        return ClienteResponseDTO.de(cliente);
    }

    @Transactional
    public void excluir(Long id) {
        Cliente cliente = buscarEntidade(id);
        if (cliente.possuiBicicletas()) {
            throw new RegraNegocioException("O cliente com id " + id
                    + " não pode ser excluído porque tem bicicletas cadastradas. Exclua ou transfira as bicicletas antes.");
        }
        clienteRepository.delete(cliente);
    }

    public Cliente buscarEntidade(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("cliente", id));
    }

    private void validarCpfDisponivel(String cpf, Long idDoProprioCliente) {
        boolean cpfEmUso = idDoProprioCliente == null
                ? clienteRepository.existsByCpf(cpf)
                : clienteRepository.existsByCpfAndIdNot(cpf, idDoProprioCliente);
        if (cpfEmUso) {
            throw new RegraNegocioException("Já existe um cliente cadastrado com o CPF " + cpf);
        }
    }
}
