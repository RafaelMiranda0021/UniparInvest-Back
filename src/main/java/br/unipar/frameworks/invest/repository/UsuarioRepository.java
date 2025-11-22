package br.unipar.frameworks.invest.repository;

import br.unipar.frameworks.invest.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}