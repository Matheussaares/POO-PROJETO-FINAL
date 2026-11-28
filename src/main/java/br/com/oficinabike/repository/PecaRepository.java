package br.com.oficinabike.repository;

import br.com.oficinabike.entity.Peca;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface PecaRepository extends JpaRepository<Peca, Long> {

    @Query("SELECT p FROM Peca p WHERE p.quantidadeEstoque <= p.estoqueMinimo ORDER BY p.nome")
    List<Peca> buscarComEstoqueBaixo();
}
