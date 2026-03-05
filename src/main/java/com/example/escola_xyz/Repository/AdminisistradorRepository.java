package com.example.escola_xyz.Repository;

import org.springframework.data.repository.CrudRepository;

import com.example.escola_xyz.model.Administrador;

public interface AdminisistradorRepository extends
CrudRepository<Administrador, String>{
    // Se precisar criar algum método específico de busca no banco eu crio aqui

    Administrador findByCpf(String cpf); // Busca pelo cpf no banco
}
