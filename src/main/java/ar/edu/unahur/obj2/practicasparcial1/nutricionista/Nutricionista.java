package ar.edu.unahur.obj2.practicasparcial1.nutricionista;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unahur.obj2.practicasparcial1.clientes.Cliente;
import ar.edu.unahur.obj2.practicasparcial1.excepciones.CriterioNuloException;
import ar.edu.unahur.obj2.practicasparcial1.recetas.IReceta;
import ar.edu.unahur.obj2.practicasparcial1.recetas.RecetaBase;

public class Nutricionista {
    private String nombre;
    private List<IReceta> recetasDisponibles = new ArrayList<IReceta>();

    public Nutricionista(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public List<IReceta> getRecetasDisponibles() {
        return recetasDisponibles;
    }

    public void agregarReceta(IReceta unaReceta) {
        this.recetasDisponibles.add(unaReceta);
    }

    public void visitarCliente(Cliente unCliente) {
        if (unCliente.getCriterio() == null) {
            throw new CriterioNuloException("El criterio del cliente esta vacio");
        }

        IReceta recetaAEntregar = recetasDisponibles
                .stream()
                .filter(r -> unCliente.leGustaReceta(r))
                .findFirst()
                .orElse(new RecetaBase("batido magico", nombre, 2000, 0));

        this.recetasDisponibles.remove(recetaAEntregar);

        recetaAEntregar = unCliente.personalizarReceta(recetaAEntregar);

        unCliente.recibirReceta(recetaAEntregar);
    }
}
