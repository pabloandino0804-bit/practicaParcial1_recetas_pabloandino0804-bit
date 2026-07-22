package ar.edu.unahur.obj2.practicasparcial1.clientes;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ar.edu.unahur.obj2.practicasparcial1.clientes.criterios.AltoValorNutri;
import ar.edu.unahur.obj2.practicasparcial1.clientes.criterios.ComeTutti;
import ar.edu.unahur.obj2.practicasparcial1.clientes.criterios.ICriterio;
import ar.edu.unahur.obj2.practicasparcial1.clientes.criterios.Tradicionales;
import ar.edu.unahur.obj2.practicasparcial1.excepciones.NumeroInvalidoException;
import ar.edu.unahur.obj2.practicasparcial1.recetas.IReceta;
import ar.edu.unahur.obj2.practicasparcial1.recetas.RecetaBase;

public class ClienteTest {
    private Cliente unCliente = new Cliente(5234);

    @BeforeEach
    void setUp() {
        unCliente.setCriterio(new ComeTutti());
    }

    @Test
    void queElCriterioDadoDelClienteAlCambiarSeGuardeCorrectamente() {
        ICriterio criterio = new Tradicionales();

        unCliente.setCriterio(criterio);

        assertEquals(criterio, unCliente.getCriterio());
    }

    @Test
    void queElDNIDelClienteAlCrearseSeaIgual() {
        assertEquals(unCliente.getDni(), 5234);
    }

    @Test
    void testGetRecetasRecibidas() {
        RecetaBase receta = new RecetaBase("receta", "Yo", 1350, 24);

        unCliente.recibirReceta(receta);

        assertTrue(unCliente.getRecetasRecibidas().contains(receta));
    }

    @Test
    void alPersonalizarUnaRecetaSuNombreDebeQuedarIgualPeroSuValorNutricionalAumentara() {
        ICriterio criterio = new AltoValorNutri(1250);
        RecetaBase receta = new RecetaBase("receta", "Yo", 1350, 24);
        unCliente.setCriterio(criterio);

        IReceta recetaNueva = unCliente.personalizarReceta(receta);

        assertEquals(recetaNueva.getNombre(), receta.getNombre());
        assertTrue(recetaNueva.getValorNutricional() > receta.getValorNutricional());
    }

    @Test
    void siLaCuentaQueSeQuiereCrearTieneUnDniMenorA1000_lanzaraUnaExcepcion() {
        assertThrows(NumeroInvalidoException.class, () -> new Cliente(20));
    }

}
