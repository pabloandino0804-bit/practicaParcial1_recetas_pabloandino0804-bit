package ar.edu.unahur.obj2.practicasparcial1.clientes.criterios;

import ar.edu.unahur.obj2.practicasparcial1.recetas.IReceta;
import ar.edu.unahur.obj2.practicasparcial1.recetas.ingredientes.SemillasChia;

public class Tradicionales implements ICriterio {

    @Override
    public Boolean leGusta(IReceta receta) {
        return receta.esTradicional();
    }

    @Override
    public IReceta personalizar(IReceta receta) {
        return new SemillasChia(receta);
    }

}
