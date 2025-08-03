package com.example.mso_es_consulta_seguros_v1.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.mso_es_consulta_seguros_v1.model.Seguro;
import com.example.mso_es_consulta_seguros_v1.service.SeguroService;

@RestController
@RequestMapping("api/seguros")
public class SeguroController {
    
    @Autowired
    private SeguroService seguroService;

    @GetMapping
    public ResponseEntity<List<Seguro>> getAllSeguros(){
        List<Seguro> seguros = seguroService.getAllSeguros();
        return ResponseEntity.status(200).body(seguros);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id){
       return ResponseEntity.status(200).body(seguroService.getById(id));
    }

}
