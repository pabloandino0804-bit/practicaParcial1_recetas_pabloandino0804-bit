package ar.edu.unahur.obj2.practicasparcial1.clientes.criterios;

import ar.edu.unahur.obj2.practicasparcial1.recetas.IReceta;
import ar.edu.unahur.obj2.practicasparcial1.recetas.ingredientes.RodajasPalta;
import ar.edu.unahur.obj2.practicasparcial1.recetas.ingredientes.SemillasChia;

public class AltoValorNutri implements ICriterio {
    private Integer minCalorias;

    public AltoValorNutri(Integer minCalorias) {
        this.minCalorias = minCalorias;
    }

    @Override
    public Boolean leGusta(IReceta receta) {
        return receta.getValorNutricional() >= minCalorias;
    }

    @Override
    public IReceta personalizar(IReceta receta) {
        return new SemillasChia(new RodajasPalta(receta));
    }

}
