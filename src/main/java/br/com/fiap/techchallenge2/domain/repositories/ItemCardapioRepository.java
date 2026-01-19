package br.com.fiap.techchallenge2.domain.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.fiap.techchallenge2.infrastructure.models.ItemCardapioModel;

public interface ItemCardapioRepository extends JpaRepository<ItemCardapioModel, Integer>{
}
