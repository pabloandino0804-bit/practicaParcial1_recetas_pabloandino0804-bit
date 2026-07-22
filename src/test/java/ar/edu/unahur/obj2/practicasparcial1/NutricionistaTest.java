package ar.edu.unahur.obj2.practicasparcial1;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import ar.edu.unahur.obj2.practicasparcial1.clientes.Cliente;
import ar.edu.unahur.obj2.practicasparcial1.clientes.criterios.Tradicionales;
import ar.edu.unahur.obj2.practicasparcial1.excepciones.CriterioNuloException;
import ar.edu.unahur.obj2.practicasparcial1.nutricionista.Nutricionista;
import ar.edu.unahur.obj2.practicasparcial1.recetas.IReceta;
import ar.edu.unahur.obj2.practicasparcial1.recetas.RecetaBase;

public class NutricionistaTest {
    private Nutricionista nutricionista = new Nutricionista("Tobias Dermesto Hernandez");

    @BeforeEach
    void setUp() {
        nutricionista.getRecetasDisponibles().clear();
    }

    @Test
    void dadoUnaReceta_AlRecibirlaLaMismaDebeEstarGuardadaEnRecetasDisponibles() {
        RecetaBase risottoPollo = new RecetaBase("risotto de pollo", "Giovanni Felice Luraschi", 2500, 173);

        nutricionista.agregarReceta(risottoPollo);

        assertTrue(nutricionista.getRecetasDisponibles().contains(risottoPollo));
    }

    @Test
    void SiElNutricionistaIntentaVisitarAUnClienteSinCriterioLanzaraUnaExcepcion() {
        Cliente cliente = new Cliente(1245);
        cliente.setCriterio(null);

        assertThrows(CriterioNuloException.class, () -> nutricionista.visitarCliente(cliente));
    }

    @Test
    void alVisitarUnCLiente_ElNutricionistaDebeGenerarUnBatidoDeEmergencia() {
        Cliente lucas = new Cliente(445987);
        lucas.setCriterio(new Tradicionales());
        RecetaBase risottoPollo = new RecetaBase("mazorca asada", "fernando", 2500, 10);
        nutricionista.agregarReceta(risottoPollo);

        nutricionista.visitarCliente(lucas);

        IReceta recetaObtenida = lucas.getRecetasRecibidas().get(0);

        assertEquals("batido magico", recetaObtenida.getNombre());
        assertEquals(nutricionista.getNombre(), recetaObtenida.getAutor());
        assertEquals(0, recetaObtenida.getAniosDeTradicion());
        assertFalse(recetaObtenida.esTradicional());
    }

}
