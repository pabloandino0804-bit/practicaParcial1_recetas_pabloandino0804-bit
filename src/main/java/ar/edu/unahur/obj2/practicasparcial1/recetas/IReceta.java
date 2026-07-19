package ar.edu.unahur.obj2.practicasparcial1.recetas;

public interface IReceta {

    String getNombre();

    String getAutor();

    Integer getValorNutricional();

    Integer getAniosDeTradicion();

    Boolean esTradicional();

}