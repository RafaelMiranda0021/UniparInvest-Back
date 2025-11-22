package br.unipar.frameworks.invest.repository;

import br.unipar.frameworks.invest.model.Configuracao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ConfiguracaoRepository extends JpaRepository<Configuracao, Long> {
    Optional<Configuracao> findByUsuarioId(Long usuarioId);
}
