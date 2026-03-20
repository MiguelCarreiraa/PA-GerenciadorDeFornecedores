package com.Carreira.PA_GerenciadorDeFornecedores.repositories;

import com.Carreira.PA_GerenciadorDeFornecedores.models.FornecedorModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FornecedorRepository extends JpaRepository<FornecedorModel, Long> {
}
