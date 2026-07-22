package ar.edu.unahur.obj2.practicasparcial1.clientes;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ar.edu.unahur.obj2.practicasparcial1.clientes.criterios.AltoValorNutri;
import ar.edu.unahur.obj2.practicasparcial1.clientes.criterios.ComeTutti;
import ar.edu.unahur.obj2.practicasparcial1.clientes.criterios.ICriterio;
import ar.edu.unahur.obj2.practicasparcial1.clientes.criterios.Premium;
import ar.edu.unahur.obj2.practicasparcial1.clientes.criterios.Tradicionales;
import ar.edu.unahur.obj2.practicasparcial1.recetas.IReceta;
import ar.edu.unahur.obj2.practicasparcial1.recetas.RecetaBase;

public class CriteriosTest {
    private Cliente unCliente = new Cliente(5234);

    @BeforeEach
    void setUp() {
        unCliente.setCriterio(new ComeTutti());
    }

    // Tests de Criterios
    @Test
    void dadoUnaClienteComeTutti_LeGustaCualquierReceta() {
        RecetaBase receta = new RecetaBase("Sopa tradicional", "Gato Dumas", 740, 40);

        assertTrue(unCliente.leGustaReceta(receta));
    }

    @Test
    void dadoUnaClienteAltoValorNutri_LeGustaRecetasQueAportaMasNutrientes() {
        ICriterio altoValorNutri = new AltoValorNutri(1250);
        RecetaBase receta = new RecetaBase("receta", "Yo", 4000, 0);
        RecetaBase receta2 = new RecetaBase("receta 2", "yo", 1220, 0);
        unCliente.setCriterio(altoValorNutri);

        assertTrue(unCliente.leGustaReceta(receta));
        assertFalse(unCliente.leGustaReceta(receta2));
    }

    @Test
    void dadoUnaClientePremium_LeGustaRecetasQueSonDeSusAutoresPreferidos() {
        ICriterio premium = new Premium(Arrays.asList("Francis Mallman", "Franchesco Gimenez"));
        RecetaBase receta = new RecetaBase("receta", "Franchesco Gimenez", 1350, 24);
        RecetaBase receta2 = new RecetaBase("receta 2", "yo", 1220, 0);
        unCliente.setCriterio(premium);

        assertTrue(unCliente.leGustaReceta(receta));
        assertFalse(unCliente.leGustaReceta(receta2));
    }

    @Test
    void dadoUnClienteTradicionales_LeGustaRecetasTradicionales() {
        ICriterio recetasTrad = new Tradicionales();
        RecetaBase receta = new RecetaBase("receta", "Franchesco Gimenez", 1350, 24);
        RecetaBase receta2 = new RecetaBase("receta 2", "yo", 1220, 0);
        unCliente.setCriterio(recetasTrad);

        assertTrue(unCliente.leGustaReceta(receta));
        assertFalse(unCliente.leGustaReceta(receta2));
    }

    // Tests de Personalizacion
    @Test
    void dadoUnaClienteComeTutti_alPersonalizarElValorNutriDeLaRecetaPersonalizadaSeraIgualQueLaRecetaBase() {
        RecetaBase receta = new RecetaBase("receta", "Yo", 1350, 0);

        IReceta recetaPersonalizada = unCliente.personalizarReceta(receta);

        assertEquals(recetaPersonalizada.getValorNutricional(), 1350);
    }

    @Test
    void dadoUnaClienteAltoValorNutri_alPersonalizarElValorNutriDelaRecetaPersonalizadaSera2000() {
        ICriterio altoValorNutri = new AltoValorNutri(1250);
        RecetaBase receta = new RecetaBase("receta", "Yo", 1350, 0);
        unCliente.setCriterio(altoValorNutri);

        IReceta recetaPersonalizada = unCliente.personalizarReceta(receta);

        assertEquals(recetaPersonalizada.getValorNutricional(), 2000); // 1350 + 490 + 160 = 2000
    }

    @Test
    void dadoUnaClientePremium_alPersonalizarElValorNutriDelaRecetaPersonalizadaSera1944() {
        ICriterio premium = new Premium(Arrays.asList("Francis Mallman", "Franchesco Gimenez"));
        RecetaBase receta = new RecetaBase("receta", "Yo", 1350, 24);
        unCliente.setCriterio(premium);

        IReceta recetaPersonalizada = unCliente.personalizarReceta(receta);

        assertEquals(recetaPersonalizada.getValorNutricional(), 1944); // 1350 + 594 = 1944
    }

    @Test
    void dadoUnClienteTradicionales_alPersonalizarElValorNutriDelaRecetaPersonalizadaSera1840() {
        ICriterio recetasTrad = new Tradicionales();
        RecetaBase receta = new RecetaBase("receta", "Yo", 1350, 24);
        unCliente.setCriterio(recetasTrad);

        IReceta recetaPersonalizada = unCliente.personalizarReceta(receta);

        assertEquals(recetaPersonalizada.getValorNutricional(), 1840); // 1350 + 490 = 1840
    }
}
