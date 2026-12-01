package com.dest1.GTA_VI.controller;

import com.dest1.GTA_VI.entities.GTAVI;
import com.dest1.GTA_VI.repositories.GTAVIRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.beans.Transient;
import java.util.List;

@RestController
@RequestMapping("gta")


public class Controller {
    @Autowired
    GTAVIRepository repository;


    @GetMapping
    public List<GTAVI> mostrar(){
        return repository.findAll();
    }

    @PostMapping
    public GTAVI criar(@RequestBody GTAVI gta){
        return repository.save(gta);
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable int id){
        repository.deleteById(id);
        return "Deletado com sucesso!";
    }

    @PutMapping("/{id}")
    @Transactional
    public GTAVI alterar(@PathVariable int id,@RequestBody GTAVI g) {
        GTAVI gta=repository.getReferenceById(id);
        gta.setPersonagem(g.getPersonagem());
        gta.setArma(g.getArma());
        gta.setMissao(g.getMissao());
        gta.setVeiculo(g.getVeiculo());
        return gta;
    }
    }
