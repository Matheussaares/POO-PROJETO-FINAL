package br.com.oficinabike.repository;

import br.com.oficinabike.entity.Bicicleta;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface BicicletaRepository extends JpaRepository<Bicicleta, Long> {

    @Query("SELECT b FROM Bicicleta b JOIN FETCH b.cliente ORDER BY b.marca, b.modelo")
    List<Bicicleta> buscarTodasComDono();
}
