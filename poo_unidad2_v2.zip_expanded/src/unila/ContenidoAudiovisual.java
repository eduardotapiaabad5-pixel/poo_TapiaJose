package unila;

public abstract class ContenidoAudiovisual {
    protected String titulo;
    protected int duracion; // minutos
    protected String genero;

    public ContenidoAudiovisual(String titulo, int duracion, String genero) {
        this.titulo = titulo;
        this.duracion = duracion;
        this.genero = genero;
    }

    public abstract void mostrarDetalles();
}
