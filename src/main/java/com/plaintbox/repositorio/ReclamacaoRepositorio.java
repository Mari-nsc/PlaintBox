package com.plaintbox.repositorio;
import com.plaintbox.Reclamacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReclamacaoRepositorio
        extends JpaRepository<Reclamacao, Long>{
}