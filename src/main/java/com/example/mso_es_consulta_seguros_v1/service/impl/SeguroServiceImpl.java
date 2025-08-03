package com.example.mso_es_consulta_seguros_v1.service.impl;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.mso_es_consulta_seguros_v1.exception.NotFoundException;
import com.example.mso_es_consulta_seguros_v1.model.Seguro;
import com.example.mso_es_consulta_seguros_v1.repository.SerguroRepository;
import com.example.mso_es_consulta_seguros_v1.service.SeguroService;

@Service
public class SeguroServiceImpl implements SeguroService {

    @Autowired
    private SerguroRepository serguroRepository;


    @Override
    public List<Seguro> getAllSeguros() {
        return serguroRepository.allSeguros();
    }

    @Override
    public Seguro getById(int id) {
        Optional<Seguro> seguro = serguroRepository.getById(id);
        if(seguro.isPresent()){
            return seguro.get();
        }else{
             throw new NotFoundException("No se encontro información asociada al identificador ingresado.");
        }
    }
}
