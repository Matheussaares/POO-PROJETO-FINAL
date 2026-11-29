package br.com.oficinabike.repository;

import br.com.oficinabike.dto.OrdemServicoResumoDTO;
import br.com.oficinabike.entity.OrdemServico;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface OrdemServicoRepository extends JpaRepository<OrdemServico, Long> {

    boolean existsByBicicletaId(Long bicicletaId);

    boolean existsByMecanicoId(Long mecanicoId);

    boolean existsByServicosId(Long servicoId);

    boolean existsByItensPecaId(Long pecaId);

    @Query("""
            SELECT new br.com.oficinabike.dto.OrdemServicoResumoDTO(
                o.id, o.dataAbertura, o.status, o.valorTotal, b.marca, b.modelo)
            FROM OrdemServico o
            JOIN o.bicicleta b
            ORDER BY o.dataAbertura DESC
            """)
    List<OrdemServicoResumoDTO> buscarResumos();

    @Query("""
            SELECT new br.com.oficinabike.dto.OrdemServicoResumoDTO(
                o.id, o.dataAbertura, o.status, o.valorTotal, b.marca, b.modelo)
            FROM OrdemServico o
            JOIN o.bicicleta b
            WHERE b.cliente.id = :clienteId
            ORDER BY o.dataAbertura DESC
            """)
    List<OrdemServicoResumoDTO> buscarHistoricoDoCliente(@Param("clienteId") Long clienteId);
}
