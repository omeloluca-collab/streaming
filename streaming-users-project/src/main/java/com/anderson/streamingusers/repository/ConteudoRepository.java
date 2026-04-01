package com.anderson.streamingusers.repository;

import com.anderson.streamingusers.entity.Conteudo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConteudoRepository extends JpaRepository<Conteudo, Long> {
}
