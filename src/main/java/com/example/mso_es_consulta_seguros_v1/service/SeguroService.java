package com.example.mso_es_consulta_seguros_v1.service;

import java.util.List;
import com.example.mso_es_consulta_seguros_v1.model.Seguro;

public interface SeguroService {
    
    List<Seguro> getAllSeguros();
    Seguro getById(int id);

}
