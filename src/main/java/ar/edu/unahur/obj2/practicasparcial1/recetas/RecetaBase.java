package ar.edu.unahur.obj2.practicasparcial1.recetas;

public class RecetaBase implements IReceta {
    private String nombre;
    private String autor;
    private Integer valorNutriBase;
    private Integer aniosTradicion;

    public RecetaBase(String nombre, String autor, Integer valorNutriBase, Integer aniosTradicion) {
        this.nombre = nombre;
        this.autor = autor;
        this.valorNutriBase = valorNutriBase;
        this.aniosTradicion = aniosTradicion;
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
