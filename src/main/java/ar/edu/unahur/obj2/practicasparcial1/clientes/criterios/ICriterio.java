package ar.edu.unahur.obj2.practicasparcial1.clientes.criterios;

import ar.edu.unahur.obj2.practicasparcial1.recetas.IReceta;

public interface ICriterio {

    Boolean leGusta(IReceta receta);

    IReceta personalizar(IReceta receta);

}