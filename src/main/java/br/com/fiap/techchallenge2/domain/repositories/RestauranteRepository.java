package br.com.fiap.techchallenge2.domain.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.fiap.techchallenge2.infrastructure.models.RestauranteModel;

public interface RestauranteRepository extends JpaRepository<RestauranteModel, Integer> {  
}
