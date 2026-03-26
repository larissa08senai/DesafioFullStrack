package com.myAppFitness.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.myAppFitness.Entities.ClienteEntity;

public interface ClienteRepository extends JpaRepository<ClienteEntity, Long>{

}
