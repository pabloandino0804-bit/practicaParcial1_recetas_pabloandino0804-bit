package ar.edu.unahur.obj2.practicasparcial1.recetas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import ar.edu.unahur.obj2.practicasparcial1.excepciones.NombreVacioException;
import ar.edu.unahur.obj2.practicasparcial1.excepciones.NumeroInvalidoException;

public class RecetaBaseTest {

    @Test
    void testGetAutor() {
        RecetaBase receta = new RecetaBase("receta", "yo", 7745, 21);

        assertEquals(receta.getNombre(), "receta");
    }

    @Test
    void testGetNombre() {
        RecetaBase receta = new RecetaBase("receta", "yo", 7745, 21);

        assertEquals(receta.getAutor(), "yo");
    }

    @Test
    void testGetValorNutricional() {
        RecetaBase receta = new RecetaBase("receta", "yo", 7745, 21);

        assertEquals(receta.getValorNutricional(), 7745);
    }

    @Test
    void testGetAniosDeTradicion() {
        RecetaBase receta = new RecetaBase("receta", "yo", 7745, 21);

        assertEquals(receta.getAniosDeTradicion(), 21);
    }

    @Test
    void unaRecetaEsTradicionalSiTieneAlMenos20AñosDeTradicion() {
        RecetaBase receta = new RecetaBase("receta", "yo", 7745, 21);

        assertTrue(receta.esTradicional());
    }

    @Test
    void siLaRecetaACrearTieneSinNombreONoTieneAutor_LanzaraUnaExcepcion() {
        assertThrows(NombreVacioException.class, () -> new RecetaBase("", "matias", 4423, 44));
        assertThrows(NombreVacioException.class, () -> new RecetaBase("receta", "", 4423, 44));
    }

    @Test
    void siLaRecetaACrearTieneValorInvalido_LanzaraUnaExcepcion() {
        assertThrows(NumeroInvalidoException.class, () -> new RecetaBase("miReceta", "matias", -123, 564));
        assertThrows(NumeroInvalidoException.class, () -> new RecetaBase("miReceta", "matias", 3123, -4));
    }
}
