package com.example.demoPractico03.repository;

import com.example.demoPractico03.models.Banco;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class BancoRepositoryMemoria implements BancoRepository{
    @Override
    public List<Banco> findAll() {
        return List.of();
    }

    @Override
    public Banco findById(Long Id) {
        return null;
    }

    @Override
    public void update(Banco banco) {

    }
}
