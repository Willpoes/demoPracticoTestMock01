package com.example.demoPractico03.repository;

import com.example.demoPractico03.models.Banco;
import org.springframework.stereotype.Repository;

import java.util.List;
public interface BancoRepository {
    List<Banco> findAll();
    Banco findById(Long Id);
    void update(Banco banco);
}
