package ar.edu.unahur.obj2.practicasparcial1.recetas.ingredientes;

import ar.edu.unahur.obj2.practicasparcial1.recetas.IReceta;
import ar.edu.unahur.obj2.practicasparcial1.recetas.IngredienteAgregado;

public class SemillasChia extends IngredienteAgregado {

    public SemillasChia(IReceta recetaBase) {
        super(recetaBase);
    }

    @Override
    public Integer getValorNutricional() {
        return recetaBase.getValorNutricional() + 490;
    }
}
