package unila;

public class Cortometraje extends ContenidoAudiovisual {
    private String festival;

    public Cortometraje(String titulo, int duracion, String genero, String festival) {
        super(titulo, duracion, genero);
        this.festival = festival;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("🎞️ Cortometraje: " + titulo + " | Género: " + genero +
                " | Festival premiado: " + festival);
    }
}
