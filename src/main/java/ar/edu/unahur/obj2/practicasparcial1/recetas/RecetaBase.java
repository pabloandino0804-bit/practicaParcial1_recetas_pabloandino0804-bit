package ar.edu.unahur.obj2.practicasparcial1.recetas;

import ar.edu.unahur.obj2.practicasparcial1.excepciones.NombreVacioException;
import ar.edu.unahur.obj2.practicasparcial1.excepciones.NumeroInvalidoException;

public class RecetaBase implements IReceta {
    private String nombre;
    private String autor;
    private Integer valorNutriBase;
    private Integer aniosTradicion;

    public RecetaBase(String nombre, String autor, Integer valorNutriBase, Integer aniosTradicion) {
        this.nombre = validarNombre(nombre);
        this.autor = validarNombre(autor);
        this.valorNutriBase = validarValor(valorNutriBase);
        this.aniosTradicion = validarAnios(aniosTradicion);
    }

    private String validarNombre(String nombre) {
        if (nombre == "") {
            throw new NombreVacioException("El nombre de la receta o del autor no debe estar vacio");
        }
        return nombre;
    }

    private Integer validarValor(Integer valor) {
        if (valor < 0) {
            throw new NumeroInvalidoException("El valor nutricional base dado es negativo");
        }
        return valor;
    }

    private Integer validarAnios(Integer anios) {
        if (anios < 0) {
            throw new NumeroInvalidoException("La cant. de anios tradicion dado es negativo");
        }
        return anios;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public String getAutor() {
        return autor;
    }

    @Override
    public Integer getValorNutricional() {
        return valorNutriBase;
    }

    @Override
    public Integer getAniosDeTradicion() {
        return aniosTradicion;
    }

    @Override
    public Boolean esTradicional() {
        return aniosTradicion >= 20;
    }
}
