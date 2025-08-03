package com.example.mso_es_consulta_seguros_v1.repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;
import com.example.mso_es_consulta_seguros_v1.model.Seguro;

import jakarta.annotation.PostConstruct;

@Repository
public class SerguroRepository {
    
    private List<Seguro> seguros = new ArrayList<Seguro>();

    @PostConstruct
    public void init(){

    seguros.add(new Seguro(1, "VIDA", 
        "Protección económica para tu familia en caso de fallecimiento natural o accidental","Servicio funerario sin costo adicional.", 
        700, 18, 75, Arrays.asList(1, 2)));
        
    seguros.add(new Seguro(2, "INFARTO", 
        "Protección económica de $50,000 por la primera ocurrencia de infarto al miocardio","Envío de ambulancia \n Consultas médicas telefónicas ilimitadas \n No se requiere presentar exámenes médicos", 
        300, 58, 65, Arrays.asList(1, 2)));

    seguros.add(new Seguro(3, "MUJER", 
        "Protección económica de $50,000 por el primer diagnóstico de cáncer de mama o cervicouterino","20 consultas psicológicas a domicilio, que aplican siempre y cuando se haya diagnosticado el cáncer. \n Consultas psicológicas por teléfono ilimitadas.\n No se requiere presentar exámenes médicos.", 
        300, 15, 65, Arrays.asList(1)));

    }
    public List<Seguro> allSeguros(){
        return seguros;
    }

    public Optional<Seguro> getById(int id){
        return seguros.stream().filter(seguro -> seguro.getId() == id).findFirst();
        
    }
}
