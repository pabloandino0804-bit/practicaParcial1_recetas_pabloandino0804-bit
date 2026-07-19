package ar.edu.unahur.obj2.practicasparcial1.recetas.ingredientes;

import ar.edu.unahur.obj2.practicasparcial1.recetas.IReceta;
import ar.edu.unahur.obj2.practicasparcial1.recetas.IngredienteAgregado;

public class FrutosSecos extends IngredienteAgregado {

    public FrutosSecos(IReceta recetaBase) {
        super(recetaBase);
    }

    @Override
    public Integer getValorNutricional() {
        return recetaBase.getValorNutricional() + 594;
    }
}
