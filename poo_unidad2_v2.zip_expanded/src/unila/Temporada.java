package unila;

public class Temporada {
    private int numero;
    private int capitulos;

    public Temporada(int numero, int capitulos) {
        this.numero = numero;
        this.capitulos = capitulos;
    }

    @Override
    public String toString() {
        return "Temporada " + numero + " (" + capitulos + " capítulos)";
    }
}
