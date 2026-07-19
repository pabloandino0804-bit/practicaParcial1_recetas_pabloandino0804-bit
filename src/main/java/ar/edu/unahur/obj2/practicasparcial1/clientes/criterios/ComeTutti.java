package ar.edu.unahur.obj2.practicasparcial1.clientes.criterios;

import ar.edu.unahur.obj2.practicasparcial1.recetas.IReceta;

public class ComeTutti implements ICriterio {

    @Override
    public Boolean leGusta(IReceta receta) {
        return true;
    }

    @Override
    public IReceta personalizar(IReceta receta) {
        return receta;
    }
}
