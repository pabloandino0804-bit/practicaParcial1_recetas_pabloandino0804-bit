package ar.edu.unahur.obj2.practicasparcial1.recetas;

import ar.edu.unahur.obj2.practicasparcial1.excepciones.RecetaNulaException;

public abstract class IngredienteAgregado implements IReceta {
    protected final IReceta recetaBase;

    public IngredienteAgregado(IReceta recetaBase) {
        if (recetaBase == null) {
            throw new RecetaNulaException("La receta no debe ser vacia");
        }
        this.recetaBase = recetaBase;
    }

    @Override
    public String getNombre() {
        return recetaBase.getNombre();
    }

    @Override
    public String getAutor() {
        return recetaBase.getAutor();
    }

    @Override
    public Integer getAniosDeTradicion() {
        return recetaBase.getAniosDeTradicion();
    }

    @Override
    public Boolean esTradicional() {
        return recetaBase.esTradicional();
    }
}
