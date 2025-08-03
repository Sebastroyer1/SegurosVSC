package com.example.mso_es_consulta_seguros_v1.model;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Seguro {

    private int id;
    private String nombre;
    private String descripcion;
    private String beneficios;
    private int costo;
    private int edadMinima;
    private int edadMaxima;
    private List<Integer> idGeneros;
}
