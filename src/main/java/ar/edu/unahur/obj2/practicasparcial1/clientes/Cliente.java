package ar.edu.unahur.obj2.practicasparcial1.clientes;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unahur.obj2.practicasparcial1.clientes.criterios.ComeTutti;
import ar.edu.unahur.obj2.practicasparcial1.clientes.criterios.ICriterio;
import ar.edu.unahur.obj2.practicasparcial1.excepciones.NumeroInvalidoException;
import ar.edu.unahur.obj2.practicasparcial1.recetas.IReceta;

public class Cliente {
    private Integer dni;
    private ICriterio criterio = new ComeTutti();
    private List<IReceta> recetasRecibidas = new ArrayList<IReceta>();

    public Cliente(Integer nroDNI) {
        this.dni = validarDNI(nroDNI);
    }

    private Integer validarDNI(Integer dni) {
        if (dni < 1000) {
            throw new NumeroInvalidoException("El dni dado es invalido");
        }

        return dni;
    }

    public Integer getDni() {
        return dni;
    }

    public ICriterio getCriterio() {
        return criterio;
    }

    public List<IReceta> getRecetasRecibidas() {
        return recetasRecibidas;
    }

    public void setCriterio(ICriterio criterio) {
        this.criterio = criterio;
    }

    public void recibirReceta(IReceta unaReceta) {
        this.recetasRecibidas.add(unaReceta);
    }

    public Boolean leGustaReceta(IReceta unaReceta) {
        return criterio.leGusta(unaReceta);
    }

    public IReceta personalizarReceta(IReceta unaReceta) {
        return criterio.personalizar(unaReceta);
    }

}
