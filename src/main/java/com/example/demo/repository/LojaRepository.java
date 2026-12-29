package com.example.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.model.LojaModel;

public interface LojaRepository extends JpaRepository <LojaModel, Long> {
    Optional<LojaModel> findByCnpj(String cnpj);
    boolean existsByCnpj(String cnpj);
    
}
