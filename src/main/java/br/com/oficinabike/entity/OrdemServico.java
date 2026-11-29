package br.com.oficinabike.entity;

import br.com.oficinabike.entity.enums.StatusOrdemServico;
import br.com.oficinabike.exception.EstoqueInsuficienteException;
import br.com.oficinabike.exception.RegraNegocioException;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

@Entity
@Table(name = "ordem_servico")
public class OrdemServico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "data_abertura", nullable = false, updatable = false)
    private LocalDateTime dataAbertura = LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS);

    @Column(name = "data_conclusao")
    private LocalDateTime dataConclusao;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatusOrdemServico status = StatusOrdemServico.ABERTA;

    @Column(length = 500)
    private String observacoes;

    @Column(name = "valor_total", nullable = false, precision = 10, scale = 2)
    private BigDecimal valorTotal = BigDecimal.ZERO;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "bicicleta_id", nullable = false)
    private Bicicleta bicicleta;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "mecanico_id", nullable = false)
    private Mecanico mecanico;

    @ManyToMany
    @JoinTable(
            name = "ordem_servico_servico",
            joinColumns = @JoinColumn(name = "ordem_servico_id"),
            inverseJoinColumns = @JoinColumn(name = "servico_id"))
    private Set<Servico> servicos = new LinkedHashSet<>();

    @OneToMany(mappedBy = "ordemServico", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemPeca> itens = new ArrayList<>();

    protected OrdemServico() {
    }

    public OrdemServico(Bicicleta bicicleta, Mecanico mecanico, String observacoes) {
        this.bicicleta = bicicleta;
        this.mecanico = mecanico;
        this.observacoes = observacoes;
    }

    public void alterarAtendimento(Mecanico mecanico, String observacoes) {
        verificarSePodeSerAlterada();
        this.mecanico = mecanico;
        this.observacoes = observacoes;
    }

    public void substituirServicos(Collection<Servico> novosServicos) {
        verificarSePodeSerAlterada();
        servicos.clear();
        servicos.addAll(novosServicos);
        recalcularValorTotal();
    }

    public void substituirPecas(Map<Peca, Integer> quantidadePorPeca) {
        verificarSePodeSerAlterada();
        itens.removeIf(item -> quantidadePorPeca.keySet().stream()
                .noneMatch(peca -> peca.getId().equals(item.getPeca().getId())));
        quantidadePorPeca.forEach((peca, quantidade) -> buscarItem(peca).ifPresentOrElse(
                item -> item.setQuantidade(quantidade),
                () -> itens.add(new ItemPeca(this, peca, quantidade))));
        recalcularValorTotal();
    }

    public void iniciar() {
        if (status != StatusOrdemServico.ABERTA) {
            throw new RegraNegocioException("Só é possível iniciar uma ordem de serviço ABERTA. A ordem de serviço "
                    + id + " está " + status);
        }
        status = StatusOrdemServico.EM_ANDAMENTO;
    }

    public void concluir() {
        verificarSePodeSerAlterada();
        if (servicos.isEmpty() && itens.isEmpty()) {
            throw new RegraNegocioException("A ordem de serviço " + id
                    + " precisa ter pelo menos um serviço ou uma peça para ser concluída");
        }
        List<String> faltas = itens.stream()
                .filter(item -> !item.getPeca().temEstoqueSuficiente(item.getQuantidade()))
                .map(item -> EstoqueInsuficienteException.descreverFalta(
                        item.getPeca().getNome(), item.getPeca().getQuantidadeEstoque(), item.getQuantidade()))
                .toList();
        if (!faltas.isEmpty()) {
            throw new EstoqueInsuficienteException(faltas);
        }
        itens.forEach(item -> item.getPeca().baixarEstoque(item.getQuantidade()));
        status = StatusOrdemServico.CONCLUIDA;
        dataConclusao = LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS);
    }

    public void cancelar() {
        verificarSePodeSerAlterada();
        status = StatusOrdemServico.CANCELADA;
    }

    public void verificarSePodeSerExcluida() {
        if (status == StatusOrdemServico.CONCLUIDA) {
            throw new RegraNegocioException("A ordem de serviço " + id
                    + " está CONCLUIDA e não pode ser excluída, porque faz parte do histórico do cliente");
        }
    }

    private void verificarSePodeSerAlterada() {
        if (!status.permiteAlteracao()) {
            throw new RegraNegocioException("A ordem de serviço " + id + " está " + status
                    + " e não pode mais ser alterada");
        }
    }

    private Optional<ItemPeca> buscarItem(Peca peca) {
        return itens.stream()
                .filter(item -> item.getPeca().getId().equals(peca.getId()))
                .findFirst();
    }

    private void recalcularValorTotal() {
        BigDecimal totalServicos = servicos.stream()
                .map(Servico::getPreco)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal totalPecas = itens.stream()
                .map(ItemPeca::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        valorTotal = totalServicos.add(totalPecas);
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getDataAbertura() {
        return dataAbertura;
    }

    public LocalDateTime getDataConclusao() {
        return dataConclusao;
    }

    public StatusOrdemServico getStatus() {
        return status;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public Bicicleta getBicicleta() {
        return bicicleta;
    }

    public Mecanico getMecanico() {
        return mecanico;
    }

    public Set<Servico> getServicos() {
        return Collections.unmodifiableSet(servicos);
    }

    public List<ItemPeca> getItens() {
        return Collections.unmodifiableList(itens);
    }
}
