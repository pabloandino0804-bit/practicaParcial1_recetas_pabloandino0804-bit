package ar.edu.unahur.obj2.practicasparcial1.recetas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import ar.edu.unahur.obj2.practicasparcial1.excepciones.RecetaNulaException;
import ar.edu.unahur.obj2.practicasparcial1.recetas.ingredientes.FrutosSecos;
import ar.edu.unahur.obj2.practicasparcial1.recetas.ingredientes.RodajasPalta;
import ar.edu.unahur.obj2.practicasparcial1.recetas.ingredientes.SemillasChia;

public class IngredienteAgregadoTest {
    private RecetaBase receta = new RecetaBase("Receta espetacular", "Andino pablo", 916, 0);

    @Test
    void SiLaRecetaBaseEsNulaAlAgregarUnIngredienteAdicional() {
        assertThrows(RecetaNulaException.class, () -> new SemillasChia(null));
    }

    @Test
    void testGetAniosDeTradicion() {
        IReceta ingredienteAniadido = new SemillasChia(receta);

        assertEquals(ingredienteAniadido.getValorNutricional(), 1406); // 916 + 490 = 1406
    }

    @Test
    void testGetAutor() {
        IReceta ingredienteAniadido = new RodajasPalta(receta);

        assertEquals(ingredienteAniadido.getValorNutricional(), 1076); // 916 + 160 = 1076
    }

    @Test
    void testGetNombre() {
        IReceta ingredienteAniadido = new FrutosSecos(receta);

        assertEquals(ingredienteAniadido.getValorNutricional(), 1510); // 916 + 594 = 1510
    }
}
