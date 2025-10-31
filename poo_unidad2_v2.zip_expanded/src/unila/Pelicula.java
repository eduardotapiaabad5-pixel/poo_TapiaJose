package unila;
import java.util.ArrayList;
import java.util.List;

public class Pelicula extends ContenidoAudiovisual {
    private String estudio;
    private List<Actor> actores;

    public Pelicula(String titulo, int duracion, String genero, String estudio) {
        super(titulo, duracion, genero);
        this.estudio = estudio;
        this.actores = new ArrayList<>();
    }

    public void agregarActor(Actor actor) {
        actores.add(actor);
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("🎬 Película: " + titulo + " | Género: " + genero +
                " | Duración: " + duracion + " min | Estudio: " + estudio);
        if (!actores.isEmpty()) {
            System.out.println("  Actores: ");
            for (Actor a : actores) System.out.println("   - " + a.getNombre());
        }
    }
}
