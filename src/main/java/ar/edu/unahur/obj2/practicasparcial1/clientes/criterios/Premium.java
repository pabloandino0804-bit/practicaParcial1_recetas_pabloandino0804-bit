package ar.edu.unahur.obj2.practicasparcial1.clientes.criterios;

import java.util.List;

import ar.edu.unahur.obj2.practicasparcial1.recetas.IReceta;
import ar.edu.unahur.obj2.practicasparcial1.recetas.ingredientes.FrutosSecos;

public class Premium implements ICriterio {
    private List<String> autoresPreferidos;

    public Premium(List<String> autores) {
        this.autoresPreferidos = autores;
    }

    @Override
    public Boolean leGusta(IReceta receta) {
        return autoresPreferidos.contains(receta.getAutor());
    }

    @Override
    public IReceta personalizar(IReceta receta) {
        return new FrutosSecos(receta);
    }

}
